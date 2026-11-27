package com.wongani.familyplanning.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wongani.familyplanning.data.model.PlanTask
import com.wongani.familyplanning.ui.components.ImageSourcePickerDialog
import com.wongani.familyplanning.ui.components.StatusBadge
import com.wongani.familyplanning.ui.components.createCameraFileUri
import com.wongani.familyplanning.ui.components.rememberBitmapFromPath
import com.wongani.familyplanning.ui.components.saveUriToInternalStorage
import com.wongani.familyplanning.ui.theme.PrimaryGreen
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UpdateProgressDialog(
    task: PlanTask,
    onDismiss: () -> Unit,
    onProgressUpdated: (status: String, completedTargets: List<String>, customWorkDone: String, photoUri: String?, notes: String) -> Unit
) {
    val context = LocalContext.current
    var selectedStatus by remember { mutableStateOf(task.status) }
    var progressPhotoUri by remember { mutableStateOf(task.progressPhotoUri) }
    var notes by remember { mutableStateOf(task.progressNotes) }
    var customWorkDone by remember { mutableStateOf(task.customWorkDone) }
    var completedTargets by remember { mutableStateOf(task.completedTargetList.toSet()) }

    var statusDropdownExpanded by remember { mutableStateOf(false) }
    var showImageSourcePicker by remember { mutableStateOf(false) }
    var tempCameraFilePair by remember { mutableStateOf<Pair<Uri, File>?>(null) }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) {
            tempCameraFilePair?.let { (_, file) ->
                progressPhotoUri = file.absolutePath
            }
        }
    }

    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            val savedPath = saveUriToInternalStorage(context, it, "task_${task.id}_progress")
            if (savedPath != null) {
                progressPhotoUri = savedPath
            }
        }
    }

    val photoBitmap = rememberBitmapFromPath(progressPhotoUri)

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Column {
                Text(
                    text = "Update Task Progress",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.bodyMedium,
                    color = PrimaryGreen
                )
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Task Status Dropdown
                ExposedDropdownMenuBox(
                    expanded = statusDropdownExpanded,
                    onExpandedChange = { statusDropdownExpanded = it }
                ) {
                    OutlinedTextField(
                        value = when (selectedStatus) {
                            PlanTask.STATUS_PENDING -> "Pending"
                            PlanTask.STATUS_IN_PROGRESS -> "In Progress"
                            PlanTask.STATUS_COMPLETED -> "Completed"
                            else -> selectedStatus
                        },
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Task Status") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = statusDropdownExpanded) },
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = statusDropdownExpanded,
                        onDismissRequest = { statusDropdownExpanded = false }
                    ) {
                        PlanTask.ALL_STATUSES.forEach { status ->
                            DropdownMenuItem(
                                text = {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        StatusBadge(status = status)
                                    }
                                },
                                trailingIcon = {
                                    if (status == selectedStatus) {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = "Selected",
                                            tint = PrimaryGreen
                                        )
                                    }
                                },
                                onClick = {
                                    selectedStatus = status
                                    statusDropdownExpanded = false
                                }
                            )
                        }
                    }
                }

                // Checklist Targets Section
                if (task.targetList.isNotEmpty()) {
                    Text(
                        text = "Task Targets / Checklist:",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryGreen
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
                            .padding(8.dp)
                    ) {
                        task.targetList.forEach { targetItem ->
                            val isChecked = targetItem in completedTargets
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        completedTargets = if (isChecked) {
                                            completedTargets - targetItem
                                        } else {
                                            completedTargets + targetItem
                                        }
                                    }
                                    .padding(vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Checkbox(
                                    checked = isChecked,
                                    onCheckedChange = { checked ->
                                        completedTargets = if (checked == true) {
                                            completedTargets + targetItem
                                        } else {
                                            completedTargets - targetItem
                                        }
                                    },
                                    colors = CheckboxDefaults.colors(checkedColor = PrimaryGreen)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = targetItem,
                                    fontSize = 13.sp,
                                    fontWeight = if (isChecked) FontWeight.SemiBold else FontWeight.Normal
                                )
                            }
                        }
                    }
                }

                // Custom Additional Work Done Section
                Text(
                    text = "Additional Custom Work Done (Below Targets):",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryGreen
                )

                OutlinedTextField(
                    value = customWorkDone,
                    onValueChange = { customWorkDone = it },
                    label = { Text("Write any custom work done here") },
                    placeholder = { Text("e.g. Cleared site debris, procured extra sand...") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 2,
                    maxLines = 3
                )

                // Progress Photo Upload Section
                Text(
                    text = "Progress Photo / Evidence:",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryGreen
                )

                if (photoBitmap != null) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color.LightGray)
                            .clickable { showImageSourcePicker = true },
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            bitmap = photoBitmap,
                            contentDescription = "Progress Photo",
                            modifier = Modifier.fillMaxWidth(),
                            contentScale = ContentScale.Crop
                        )
                    }
                }

                OutlinedButton(
                    onClick = { showImageSourcePicker = true },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.AddAPhoto,
                        contentDescription = "Upload photo",
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(if (progressPhotoUri != null) "Change Photo (Camera/Gallery)" else "Upload Photo (Camera/Gallery)")
                }

                // Progress Notes
                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("General Report / Comments") },
                    placeholder = { Text("Any general guidelines or notes...") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 2,
                    maxLines = 3
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onProgressUpdated(
                        selectedStatus,
                        completedTargets.toList(),
                        customWorkDone,
                        progressPhotoUri,
                        notes
                    )
                    onDismiss()
                },
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen)
            ) {
                Text("Save Progress & Notify Admin")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )

    if (showImageSourcePicker) {
        ImageSourcePickerDialog(
            onDismiss = { showImageSourcePicker = false },
            onTakeCameraPhoto = {
                val filePair = createCameraFileUri(context)
                if (filePair != null) {
                    tempCameraFilePair = filePair
                    cameraLauncher.launch(filePair.first)
                }
            },
            onPickGalleryPhoto = {
                galleryLauncher.launch("image/*")
            }
        )
    }
}
