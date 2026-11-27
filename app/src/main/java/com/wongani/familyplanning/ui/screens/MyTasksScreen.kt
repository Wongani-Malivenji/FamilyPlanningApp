package com.wongani.familyplanning.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AssignmentTurnedIn
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.CheckBoxOutlineBlank
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wongani.familyplanning.data.model.PlanTask
import com.wongani.familyplanning.ui.components.ImagePreviewDialog
import com.wongani.familyplanning.ui.components.StatusBadge
import com.wongani.familyplanning.ui.components.rememberBitmapFromPath
import com.wongani.familyplanning.ui.theme.PrimaryGreen
import com.wongani.familyplanning.ui.theme.StatusCompletedColor
import com.wongani.familyplanning.ui.theme.StatusPendingColor
import com.wongani.familyplanning.ui.viewmodel.FamilyViewModel

@Composable
fun MyTasksScreen(
    viewModel: FamilyViewModel,
    onNavigateToPlan: (Long) -> Unit
) {
    val currentUser by viewModel.currentUser.collectAsState()
    val tasks by viewModel.tasksForCurrentUser.collectAsState()

    var taskToUpdateProgress by remember { mutableStateOf<PlanTask?>(null) }
    var previewPhotoPath by remember { mutableStateOf<String?>(null) }

    val pendingCount = tasks.count { it.status == PlanTask.STATUS_PENDING }
    val inProgressCount = tasks.count { it.status == PlanTask.STATUS_IN_PROGRESS }
    val completedCount = tasks.count { it.status == PlanTask.STATUS_COMPLETED }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Member Header Summary Card
        ElevatedCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = androidx.compose.material3.CardDefaults.elevatedCardColors(containerColor = PrimaryGreen)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = "My Assigned Responsibilities",
                    color = Color.White,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Logged in as: ${currentUser?.name ?: "Family Member"} (${currentUser?.relation ?: "Member"})",
                    color = Color.White.copy(alpha = 0.85f),
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    CountPill(label = "Pending", count = pendingCount, color = StatusPendingColor)
                    CountPill(label = "In Progress", count = inProgressCount, color = Color.White)
                    CountPill(label = "Completed", count = completedCount, color = StatusCompletedColor)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Tap 'Update Work' to check targets, write custom work, or upload photos",
            style = MaterialTheme.typography.labelSmall,
            color = Color.Gray,
            modifier = Modifier.padding(horizontal = 4.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        if (tasks.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Default.AssignmentTurnedIn,
                        contentDescription = "No tasks",
                        tint = Color.Gray.copy(alpha = 0.5f),
                        modifier = Modifier.size(64.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "No tasks currently assigned to you.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.Gray
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 80.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(tasks, key = { it.id }) { task ->
                    MyTaskCard(
                        task = task,
                        onUpdateProgress = { taskToUpdateProgress = task },
                        onPhotoClick = { photoPath -> previewPhotoPath = photoPath },
                        onViewPlan = { onNavigateToPlan(task.planId) }
                    )
                }
            }
        }
    }

    // Update Progress Dialog
    taskToUpdateProgress?.let { task ->
        UpdateProgressDialog(
            task = task,
            onDismiss = { taskToUpdateProgress = null },
            onProgressUpdated = { status, completedTargets, customWorkDone, photoUri, notes ->
                viewModel.updateTaskProgressAndWork(
                    task = task,
                    newStatus = status,
                    completedTargets = completedTargets,
                    customWorkDone = customWorkDone,
                    photoUri = photoUri,
                    notes = notes
                )
                taskToUpdateProgress = null
            }
        )
    }

    // Preview Photo Dialog
    previewPhotoPath?.let { path ->
        ImagePreviewDialog(
            photoPath = path,
            title = "Task Progress Evidence",
            onDismiss = { previewPhotoPath = null }
        )
    }
}

@Composable
private fun CountPill(label: String, count: Int, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "$count",
            color = color,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp
        )
        Text(
            text = label,
            color = Color.White.copy(alpha = 0.8f),
            fontSize = 11.sp
        )
    }
}

@Composable
private fun MyTaskCard(
    task: PlanTask,
    onUpdateProgress: () -> Unit,
    onPhotoClick: (String) -> Unit,
    onViewPlan: () -> Unit
) {
    val photoBitmap = rememberBitmapFromPath(task.progressPhotoUri)

    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = androidx.compose.material3.CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            // Admin Reminder Banner
            if (!task.lastReminderMessage.isNullOrEmpty()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(6.dp))
                        .background(Color(0xFFEFF6FF))
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.NotificationsActive,
                        contentDescription = "Reminder",
                        tint = Color(0xFF2563EB),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Admin Reminder: ${task.lastReminderMessage}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF1E40AF)
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = task.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )

                    if (task.description.isNotBlank()) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = task.description,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        )
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    StatusBadge(status = task.status)
                    if (task.adminValuedPercentage != null) {
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "(${task.adminValuedPercentage}%)",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryGreen
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            if (task.deadline.isNotBlank()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.CalendarToday,
                        contentDescription = "Deadline",
                        tint = Color.Gray,
                        modifier = Modifier.size(13.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Deadline: ${task.deadline}",
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }
            }

            // Checklist Targets Display
            if (task.targetList.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
                        .padding(8.dp)
                ) {
                    Text(text = "Target Checklist:", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = PrimaryGreen)
                    task.targetList.forEach { targetItem ->
                        val isChecked = targetItem in task.completedTargetList
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(top = 2.dp)
                        ) {
                            Icon(
                                imageVector = if (isChecked) Icons.Default.CheckBox else Icons.Default.CheckBoxOutlineBlank,
                                contentDescription = null,
                                tint = if (isChecked) PrimaryGreen else Color.Gray,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = targetItem,
                                fontSize = 12.sp,
                                textDecoration = if (isChecked) TextDecoration.LineThrough else TextDecoration.None,
                                color = if (isChecked) Color.Gray else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            // Custom Work Done
            if (task.customWorkDone.isNotBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFF0FDF4))
                        .padding(8.dp)
                ) {
                    Text(text = "✏️ Additional Work Done:", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = PrimaryGreen)
                    Text(text = task.customWorkDone, fontSize = 12.sp, color = Color(0xFF166534))
                }
            }

            // Display Progress Photo evidence if uploaded
            if (photoBitmap != null && task.progressPhotoUri != null) {
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                        .clickable { onPhotoClick(task.progressPhotoUri) }
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        bitmap = photoBitmap,
                        contentDescription = "Progress photo",
                        modifier = Modifier
                            .size(46.dp)
                            .clip(RoundedCornerShape(6.dp)),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "📸 Photo Evidence Uploaded",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryGreen
                        )
                        if (task.progressNotes.isNotBlank()) {
                            Text(
                                text = task.progressNotes,
                                fontSize = 11.sp,
                                color = Color.Gray,
                                maxLines = 1
                            )
                        } else {
                            Text(
                                text = "Tap to preview",
                                fontSize = 10.sp,
                                color = Color.Gray
                            )
                        }
                    }
                }
            } else if (task.progressNotes.isNotBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Report: ${task.progressNotes}",
                    fontSize = 12.sp,
                    color = Color.DarkGray
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "View Plan Details",
                    fontSize = 12.sp,
                    color = PrimaryGreen,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.clickable(onClick = onViewPlan)
                )

                OutlinedButton(
                    onClick = onUpdateProgress,
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(34.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Update Progress",
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Update Work",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}
