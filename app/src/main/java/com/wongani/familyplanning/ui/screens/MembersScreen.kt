package com.wongani.familyplanning.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.HowToReg
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wongani.familyplanning.data.model.FamilyMember
import com.wongani.familyplanning.ui.components.ConfirmationDialog
import com.wongani.familyplanning.ui.components.ImageSourcePickerDialog
import com.wongani.familyplanning.ui.components.ProfileAvatar
import com.wongani.familyplanning.ui.components.createCameraFileUri
import com.wongani.familyplanning.ui.components.saveUriToInternalStorage
import com.wongani.familyplanning.ui.theme.PrimaryGreen
import com.wongani.familyplanning.ui.theme.SecondaryContainer
import com.wongani.familyplanning.ui.viewmodel.FamilyViewModel
import java.io.File

@Composable
fun MembersScreen(
    viewModel: FamilyViewModel,
    onOpenPendingApprovals: () -> Unit = {}
) {
    val members by viewModel.allMembers.collectAsState()
    val pendingMembers by viewModel.pendingMembers.collectAsState()
    val currentUser by viewModel.currentUser.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }
    var memberToEdit by remember { mutableStateOf<FamilyMember?>(null) }
    var memberToDelete by remember { mutableStateOf<FamilyMember?>(null) }

    Scaffold(
        floatingActionButton = {
            if (currentUser?.isAdmin == true) {
                FloatingActionButton(
                    onClick = { showAddDialog = true },
                    containerColor = PrimaryGreen,
                    contentColor = Color.White
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(imageVector = Icons.Default.Add, contentDescription = "Add Member")
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Add Member", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 80.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = "Family Members & Profiles (${members.size})",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Members can update their profile details and photo.",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(4.dp))
            }

            // Admin Pending Approvals Banner
            if (currentUser?.isAdmin == true && pendingMembers.isNotEmpty()) {
                item {
                    ElevatedCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(onClick = onOpenPendingApprovals),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.elevatedCardColors(containerColor = Color(0xFFFEF3C7))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.HowToReg,
                                contentDescription = "Pending Sign-ups",
                                tint = Color(0xFFD97706),
                                modifier = Modifier.size(28.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Pending Account Requests (${pendingMembers.size})",
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF92400E)
                                )
                                Text(
                                    text = "Tap to review and approve sign-ups",
                                    fontSize = 12.sp,
                                    color = Color(0xFFB45309)
                                )
                            }
                            Button(
                                onClick = onOpenPendingApprovals,
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD97706)),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text("Review", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            items(members, key = { it.id }) { member ->
                MemberCard(
                    member = member,
                    isCurrentUser = member.id == currentUser?.id,
                    isAdminViewer = currentUser?.isAdmin == true,
                    onEditProfile = { memberToEdit = member },
                    onDelete = { memberToDelete = member }
                )
            }
        }
    }

    if (showAddDialog) {
        AddMemberDialog(
            onDismiss = { showAddDialog = false },
            onMemberAdded = { name, relation, role, phone, photoUri ->
                viewModel.addFamilyMember(name, relation, role, phone, photoUri)
            }
        )
    }

    memberToEdit?.let { member ->
        EditProfileDialog(
            member = member,
            onDismiss = { memberToEdit = null },
            onProfileUpdated = { updatedMember ->
                viewModel.updateMemberProfile(updatedMember)
                memberToEdit = null
            }
        )
    }

    memberToDelete?.let { member ->
        ConfirmationDialog(
            title = "Remove Family Member?",
            message = "Are you sure you want to remove ${member.name} from the family list?",
            onConfirm = {
                viewModel.deleteMember(member)
                memberToDelete = null
            },
            onDismiss = { memberToDelete = null }
        )
    }
}

@Composable
private fun MemberCard(
    member: FamilyMember,
    isCurrentUser: Boolean,
    isAdminViewer: Boolean,
    onEditProfile: () -> Unit,
    onDelete: () -> Unit
) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = if (isCurrentUser) SecondaryContainer.copy(alpha = 0.35f) else MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Member Profile Photo
                ProfileAvatar(
                    photoUri = member.photoUri,
                    name = member.name,
                    size = 48.dp,
                    fallbackColor = if (member.isAdmin) PrimaryGreen else Color.Gray
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = member.name,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        if (isCurrentUser) {
                            Text(
                                text = " (You)",
                                color = PrimaryGreen,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Text(
                        text = "${member.relation} • ${if (member.isAdmin) "Administrator" else "Family Member"}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )

                    if (member.phone.isNotBlank()) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(top = 2.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Phone,
                                contentDescription = "Phone",
                                tint = Color.Gray,
                                modifier = Modifier.size(12.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = member.phone,
                                fontSize = 11.sp,
                                color = Color.Gray
                            )
                        }
                    }
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                // Edit Profile button for current user or Admin
                if (isCurrentUser || isAdminViewer) {
                    IconButton(
                        onClick = onEditProfile,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "Edit Profile",
                            tint = PrimaryGreen,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                if (isAdminViewer && !isCurrentUser) {
                    IconButton(
                        onClick = onDelete,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Remove member",
                            tint = Color.Gray,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun EditProfileDialog(
    member: FamilyMember,
    onDismiss: () -> Unit,
    onProfileUpdated: (FamilyMember) -> Unit
) {
    val context = LocalContext.current
    var name by remember { mutableStateOf(member.name) }
    var phone by remember { mutableStateOf(member.phone) }
    var photoUriString by remember { mutableStateOf(member.photoUri) }
    var nameError by remember { mutableStateOf(false) }

    var showImageSourcePicker by remember { mutableStateOf(false) }
    var tempCameraFilePair by remember { mutableStateOf<Pair<Uri, File>?>(null) }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) {
            tempCameraFilePair?.let { (_, file) ->
                photoUriString = file.absolutePath
            }
        }
    }

    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            val savedPath = saveUriToInternalStorage(context, it, "profile_${member.id}")
            if (savedPath != null) {
                photoUriString = savedPath
            }
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Update Profile", style = MaterialTheme.typography.titleLarge) },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Photo Picker Section
                Box(
                    modifier = Modifier
                        .size(90.dp)
                        .clip(CircleShape)
                        .clickable { showImageSourcePicker = true },
                    contentAlignment = Alignment.Center
                ) {
                    ProfileAvatar(
                        photoUri = photoUriString,
                        name = name,
                        size = 90.dp,
                        fallbackColor = PrimaryGreen
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(CircleShape),
                        contentAlignment = Alignment.BottomCenter
                    ) {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            color = Color.Black.copy(alpha = 0.5f)
                        ) {
                            Box(
                                modifier = Modifier.fillMaxWidth(),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AddAPhoto,
                                    contentDescription = "Change photo",
                                    tint = Color.White,
                                    modifier = Modifier
                                        .padding(vertical = 4.dp)
                                        .size(18.dp)
                                )
                            }
                        }
                    }
                }

                OutlinedButton(
                    onClick = { showImageSourcePicker = true },
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Icon(imageVector = Icons.Default.AddAPhoto, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(if (photoUriString != null) "Change Photo (Camera/Gallery)" else "Upload Photo (Camera/Gallery)")
                }

                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                        if (it.isNotBlank()) nameError = false
                    },
                    label = { Text("Full Name *") },
                    isError = nameError,
                    supportingText = { if (nameError) Text("Name is required") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                OutlinedTextField(
                    value = phone,
                    onValueChange = { phone = it },
                    label = { Text("Phone / WhatsApp") },
                    placeholder = { Text("+265 999 123 456") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (name.isBlank()) {
                        nameError = true
                    } else {
                        onProfileUpdated(
                            member.copy(
                                name = name.trim(),
                                phone = phone.trim(),
                                photoUri = photoUriString
                            )
                        )
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen)
            ) {
                Text("Save Changes")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AddMemberDialog(
    onDismiss: () -> Unit,
    onMemberAdded: (name: String, relation: String, role: String, phone: String, photoUri: String?) -> Unit
) {
    val context = LocalContext.current
    var name by remember { mutableStateOf("") }
    var relation by remember { mutableStateOf("Child") }
    var role by remember { mutableStateOf(FamilyMember.ROLE_MEMBER) }
    var phone by remember { mutableStateOf("") }
    var photoUriString by remember { mutableStateOf<String?>(null) }
    var roleExpanded by remember { mutableStateOf(false) }
    var relationExpanded by remember { mutableStateOf(false) }
    var nameError by remember { mutableStateOf(false) }

    var showImageSourcePicker by remember { mutableStateOf(false) }
    var tempCameraFilePair by remember { mutableStateOf<Pair<Uri, File>?>(null) }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) {
            tempCameraFilePair?.let { (_, file) ->
                photoUriString = file.absolutePath
            }
        }
    }

    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            val savedPath = saveUriToInternalStorage(context, it, "new_member")
            if (savedPath != null) {
                photoUriString = savedPath
            }
        }
    }

    val relations = listOf("Father", "Mother", "Son", "Daughter", "Grandparent", "Aunt", "Uncle", "Sibling", "Other")

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Family Member", style = MaterialTheme.typography.titleLarge) },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Profile Photo Upload Option
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .clip(CircleShape)
                        .clickable { showImageSourcePicker = true },
                    contentAlignment = Alignment.Center
                ) {
                    ProfileAvatar(
                        photoUri = photoUriString,
                        name = if (name.isNotBlank()) name else "New",
                        size = 72.dp,
                        fallbackColor = PrimaryGreen
                    )
                }

                TextButton(onClick = { showImageSourcePicker = true }) {
                    Icon(imageVector = Icons.Default.AddAPhoto, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(if (photoUriString != null) "Photo Selected" else "Upload Photo (Camera/Gallery)")
                }

                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                        if (it.isNotBlank()) nameError = false
                    },
                    label = { Text("Full Name *") },
                    placeholder = { Text("e.g., Wongani Malivenji") },
                    isError = nameError,
                    supportingText = { if (nameError) Text("Name is required") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                // Relation dropdown
                ExposedDropdownMenuBox(
                    expanded = relationExpanded,
                    onExpandedChange = { relationExpanded = it }
                ) {
                    OutlinedTextField(
                        value = relation,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Relationship in Family") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = relationExpanded) },
                        modifier = Modifier.menuAnchor().fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = relationExpanded,
                        onDismissRequest = { relationExpanded = false }
                    ) {
                        relations.forEach { r ->
                            DropdownMenuItem(
                                text = { Text(r) },
                                onClick = {
                                    relation = r
                                    relationExpanded = false
                                }
                            )
                        }
                    }
                }

                // Role dropdown
                ExposedDropdownMenuBox(
                    expanded = roleExpanded,
                    onExpandedChange = { roleExpanded = it }
                ) {
                    OutlinedTextField(
                        value = if (role == FamilyMember.ROLE_ADMIN) "Family Administrator" else "Family Member",
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Account Role") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = roleExpanded) },
                        modifier = Modifier.menuAnchor().fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = roleExpanded,
                        onDismissRequest = { roleExpanded = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Family Member (View & Update Tasks)") },
                            onClick = {
                                role = FamilyMember.ROLE_MEMBER
                                roleExpanded = false
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Family Administrator (Full Access)") },
                            onClick = {
                                role = FamilyMember.ROLE_ADMIN
                                roleExpanded = false
                            }
                        )
                    }
                }

                OutlinedTextField(
                    value = phone,
                    onValueChange = { phone = it },
                    label = { Text("Contact Phone / WhatsApp") },
                    placeholder = { Text("+265 999 123 456") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (name.isBlank()) {
                        nameError = true
                    } else {
                        onMemberAdded(name, relation, role, phone, photoUriString)
                        onDismiss()
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen)
            ) {
                Text("Add Member")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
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
