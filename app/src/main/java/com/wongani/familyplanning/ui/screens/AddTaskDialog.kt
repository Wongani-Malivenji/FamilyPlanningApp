package com.wongani.familyplanning.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.wongani.familyplanning.data.model.FamilyMember
import com.wongani.familyplanning.ui.theme.PrimaryGreen
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTaskDialog(
    members: List<FamilyMember>,
    onDismiss: () -> Unit,
    onTaskAdded: (title: String, description: String, assignedMemberId: Long, assignedMemberName: String, deadline: String, targetItemsRaw: String) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var targetsInput by remember { mutableStateOf("") } // Targets separated by newlines
    var selectedMember by remember { mutableStateOf(members.firstOrNull()) }
    var memberDropdownExpanded by remember { mutableStateOf(false) }

    val defaultDeadline = remember {
        val calendar = Calendar.getInstance()
        calendar.add(Calendar.DAY_OF_MONTH, 14)
        SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(calendar.time)
    }
    var deadline by remember { mutableStateOf(defaultDeadline) }
    var titleError by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Add Task to Plan",
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = title,
                    onValueChange = {
                        title = it
                        if (it.isNotBlank()) titleError = false
                    },
                    label = { Text("Task Title *") },
                    placeholder = { Text("e.g., Procure cement bags") },
                    isError = titleError,
                    supportingText = {
                        if (titleError) Text("Task title is required")
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                // Assign to Family Member Dropdown
                ExposedDropdownMenuBox(
                    expanded = memberDropdownExpanded,
                    onExpandedChange = { memberDropdownExpanded = it }
                ) {
                    OutlinedTextField(
                        value = selectedMember?.let { "${it.name} (${it.relation})" } ?: "Select Member",
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Assign Responsibility To") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = memberDropdownExpanded) },
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = memberDropdownExpanded,
                        onDismissRequest = { memberDropdownExpanded = false }
                    ) {
                        members.forEach { member ->
                            DropdownMenuItem(
                                text = { Text("${member.name} (${member.relation} - ${member.role})") },
                                onClick = {
                                    selectedMember = member
                                    memberDropdownExpanded = false
                                }
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = deadline,
                    onValueChange = { deadline = it },
                    label = { Text("Deadline (YYYY-MM-DD)") },
                    placeholder = { Text("2026-10-30") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                // Target Checklist Items (newline separated)
                OutlinedTextField(
                    value = targetsInput,
                    onValueChange = { targetsInput = it },
                    label = { Text("Target Checklist Items (One per line)") },
                    placeholder = { Text("Source 120 cement bags\nArrange truck transport\nDeliver to Area 43 site") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 2,
                    maxLines = 4
                )

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Task Instructions / Details") },
                    placeholder = { Text("Any specific guidelines for this task...") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 2,
                    maxLines = 3
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (title.isBlank()) {
                        titleError = true
                    } else {
                        val member = selectedMember
                        val memberId = member?.id ?: 0L
                        val memberName = member?.name ?: "Unassigned"
                        val targetsFormatted = targetsInput.lines()
                            .map { it.trim() }
                            .filter { it.isNotEmpty() }
                            .joinToString("||")

                        onTaskAdded(title, description, memberId, memberName, deadline, targetsFormatted)
                        onDismiss()
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen)
            ) {
                Text("Add Task")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
