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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.CheckBoxOutlineBlank
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.RateReview
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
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
import com.wongani.familyplanning.ui.components.CategoryBadge
import com.wongani.familyplanning.ui.components.ConfirmationDialog
import com.wongani.familyplanning.ui.components.ImagePreviewDialog
import com.wongani.familyplanning.ui.components.ProgressBarCard
import com.wongani.familyplanning.ui.components.StatusBadge
import com.wongani.familyplanning.ui.components.rememberBitmapFromPath
import com.wongani.familyplanning.ui.theme.PrimaryGreen
import com.wongani.familyplanning.ui.theme.SecondaryContainer
import com.wongani.familyplanning.ui.theme.TextPrimary
import com.wongani.familyplanning.ui.viewmodel.FamilyViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlanDetailScreen(
    planId: Long,
    viewModel: FamilyViewModel,
    onNavigateBack: () -> Unit
) {
    val allPlans by viewModel.allPlansWithTasks.collectAsState()
    val planWithTasks = allPlans.firstOrNull { it.plan.id == planId }

    val currentUser by viewModel.currentUser.collectAsState()
    val allMembers by viewModel.allMembers.collectAsState()

    var showAddTaskDialog by remember { mutableStateOf(false) }
    var showDeleteConfirmDialog by remember { mutableStateOf(false) }
    var taskToDelete by remember { mutableStateOf<PlanTask?>(null) }
    var taskToUpdateProgress by remember { mutableStateOf<PlanTask?>(null) }
    var taskToRemind by remember { mutableStateOf<PlanTask?>(null) }
    var taskToValue by remember { mutableStateOf<PlanTask?>(null) }
    var previewPhotoPath by remember { mutableStateOf<String?>(null) }

    if (planWithTasks == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Plan not found", style = MaterialTheme.typography.bodyLarge)
        }
        return
    }

    val plan = planWithTasks.plan

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Plan Details", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                actions = {
                    if (currentUser?.isAdmin == true) {
                        IconButton(onClick = { showDeleteConfirmDialog = true }) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete Plan", tint = Color.White)
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = PrimaryGreen,
                    titleContentColor = Color.White
                )
            )
        },
        floatingActionButton = {
            if (currentUser?.isAdmin == true) {
                FloatingActionButton(
                    onClick = { showAddTaskDialog = true },
                    containerColor = PrimaryGreen,
                    contentColor = Color.White
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Add Task")
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Add Task", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Plan Header Card
            item {
                ElevatedCard(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            CategoryBadge(category = plan.category)
                            StatusBadge(status = planWithTasks.effectiveStatus)
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = plan.title,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold
                        )

                        if (plan.description.isNotBlank()) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = plan.description,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Target Date
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.CalendarToday,
                                contentDescription = "Target Date",
                                tint = PrimaryGreen,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Target Completion Date: ${plan.targetDate}",
                                fontWeight = FontWeight.SemiBold,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Progress Section
                        ProgressBarCard(
                            progressPercent = planWithTasks.progressPercent,
                            completedTasks = planWithTasks.completedTasks,
                            totalTasks = planWithTasks.totalTasks
                        )
                    }
                }
            }

            // Tasks Section Title
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Tasks & Responsibilities (${planWithTasks.tasks.size})",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Assigned members update progress",
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }
            }

            // Tasks List
            if (planWithTasks.tasks.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = SecondaryContainer.copy(alpha = 0.4f))
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "No tasks added to this plan yet.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextPrimary
                            )
                            if (currentUser?.isAdmin == true) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "Tap '+ Add Task' below to assign responsibilities.",
                                    fontSize = 13.sp,
                                    color = PrimaryGreen,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }
            } else {
                items(planWithTasks.tasks, key = { it.id }) { task ->
                    TaskItemCard(
                        task = task,
                        canEdit = currentUser?.isAdmin == true || currentUser?.id == task.assignedMemberId,
                        isAdmin = currentUser?.isAdmin == true,
                        onUpdateProgress = { taskToUpdateProgress = task },
                        onPhotoClick = { photoUri -> previewPhotoPath = photoUri },
                        onRemindTaker = { taskToRemind = task },
                        onValueWork = { taskToValue = task },
                        onDeleteTask = { taskToDelete = task }
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(72.dp))
            }
        }
    }

    // Add Task Dialog (Admin only)
    if (showAddTaskDialog) {
        AddTaskDialog(
            members = allMembers,
            onDismiss = { showAddTaskDialog = false },
            onTaskAdded = { title, desc, memberId, memberName, deadline, targetsRaw ->
                viewModel.addTask(plan.id, title, desc, memberId, memberName, deadline, targetsRaw)
            }
        )
    }

    // Update Task Progress Dialog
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

    // Task Reminder Dialog
    taskToRemind?.let { task ->
        TaskReminderDialog(
            task = task,
            onDismiss = { taskToRemind = null },
            onSendReminder = { message ->
                viewModel.sendTaskReminder(task, message)
                taskToRemind = null
            }
        )
    }

    // Admin Valuation Dialog
    taskToValue?.let { task ->
        AdminValuationDialog(
            task = task,
            onDismiss = { taskToValue = null },
            onValuationSubmitted = { percentage ->
                viewModel.valueTaskPercentage(task, percentage)
                taskToValue = null
            }
        )
    }

    // Image Fullscreen Preview Dialog
    previewPhotoPath?.let { path ->
        ImagePreviewDialog(
            photoPath = path,
            title = "Task Progress Evidence",
            onDismiss = { previewPhotoPath = null }
        )
    }

    // Delete Plan Confirmation
    if (showDeleteConfirmDialog) {
        ConfirmationDialog(
            title = "Delete Family Plan?",
            message = "Are you sure you want to delete \"${plan.title}\"? All associated tasks will also be removed.",
            onConfirm = {
                viewModel.deletePlan(plan)
                onNavigateBack()
            },
            onDismiss = { showDeleteConfirmDialog = false }
        )
    }

    // Delete Task Confirmation
    taskToDelete?.let { task ->
        ConfirmationDialog(
            title = "Delete Task?",
            message = "Are you sure you want to remove \"${task.title}\"?",
            onConfirm = {
                viewModel.deleteTask(task)
                taskToDelete = null
            },
            onDismiss = { taskToDelete = null }
        )
    }
}

@Composable
fun TaskItemCard(
    task: PlanTask,
    canEdit: Boolean,
    isAdmin: Boolean,
    onUpdateProgress: () -> Unit,
    onPhotoClick: (String) -> Unit,
    onRemindTaker: () -> Unit,
    onValueWork: () -> Unit,
    onDeleteTask: () -> Unit
) {
    val photoBitmap = rememberBitmapFromPath(task.progressPhotoUri)

    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            // Needs Admin Review Banner
            if (task.needsAdminReview) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(6.dp))
                        .background(Color(0xFFFEF3C7))
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "🔔 Task updated by member — Pending Admin Valuation",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFD97706)
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
            }

            // Reminder Banner if present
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

                // Delete button for Admin only
                if (isAdmin) {
                    IconButton(
                        onClick = onDeleteTask,
                        modifier = Modifier.size(28.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Delete task",
                            tint = Color.Gray,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Checklist Targets Display
            if (task.targetList.isNotEmpty()) {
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
                Spacer(modifier = Modifier.height(8.dp))
            }

            // Custom Work Done Section (written below task)
            if (task.customWorkDone.isNotBlank()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFF0FDF4))
                        .padding(8.dp)
                ) {
                    Text(text = "✏️ Additional Work Done (Unlisted):", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = PrimaryGreen)
                    Text(text = task.customWorkDone, fontSize = 12.sp, color = Color(0xFF166534))
                }
                Spacer(modifier = Modifier.height(8.dp))
            }

            // Assigned Member and Deadline info
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Assigned to",
                        tint = PrimaryGreen,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = task.assignedMemberName,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = PrimaryGreen
                    )
                }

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
                            text = "Due: ${task.deadline}",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                    }
                }
            }

            // Display Progress Photo evidence if available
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
                            .size(50.dp)
                            .clip(RoundedCornerShape(6.dp)),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "📸 Progress Photo Uploaded",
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
                                text = "Tap to view full image",
                                fontSize = 10.sp,
                                color = Color.Gray
                            )
                        }
                    }
                }
            } else if (task.progressNotes.isNotBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Note: ${task.progressNotes}",
                    fontSize = 12.sp,
                    color = Color.DarkGray,
                    fontWeight = FontWeight.Normal
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Task Status & Actions Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    StatusBadge(status = task.status)
                    if (task.adminValuedPercentage != null) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "(${task.adminValuedPercentage}% Valued)",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryGreen
                        )
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Admin Remind Button
                    if (isAdmin) {
                        IconButton(
                            onClick = onRemindTaker,
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.NotificationsActive,
                                contentDescription = "Remind",
                                tint = Color(0xFF2563EB),
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        // Admin Value Work Button
                        IconButton(
                            onClick = onValueWork,
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.RateReview,
                                contentDescription = "Value Work",
                                tint = PrimaryGreen,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    if (canEdit) {
                        Spacer(modifier = Modifier.width(4.dp))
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
    }
}
