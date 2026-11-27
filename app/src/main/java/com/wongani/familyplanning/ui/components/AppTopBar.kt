package com.wongani.familyplanning.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.HowToReg
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wongani.familyplanning.data.model.FamilyMember
import com.wongani.familyplanning.ui.theme.PrimaryGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(
    currentUser: FamilyMember?,
    allMembers: List<FamilyMember>,
    pendingCount: Int = 0,
    onSelectUser: (FamilyMember) -> Unit,
    onOpenPendingApprovals: () -> Unit = {},
    onStartGroupCall: () -> Unit = {},
    onOpenGroupChat: () -> Unit = {},
    onNavigateToSignUp: () -> Unit = {},
    onLogout: () -> Unit = {},
    title: String = "Family Planner"
) {
    var dropdownExpanded by remember { mutableStateOf(false) }

    TopAppBar(
        title = {
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = "Malivenji Family",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.85f)
                )
            }
        },
        navigationIcon = {
            IconButton(onClick = onNavigateToSignUp) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back to Sign Up",
                    tint = Color.White
                )
            }
        },
        actions = {
            // Group Chat Button
            IconButton(onClick = onOpenGroupChat) {
                Icon(
                    imageVector = Icons.Default.Forum,
                    contentDescription = "Family Group Chat",
                    tint = Color.White
                )
            }

            // Group Emergency Call Button
            IconButton(onClick = onStartGroupCall) {
                Icon(
                    imageVector = Icons.Default.Call,
                    contentDescription = "Emergency Group Call",
                    tint = Color.White
                )
            }

            // Admin Pending Approvals Badge
            if (currentUser?.isAdmin == true && pendingCount > 0) {
                IconButton(onClick = onOpenPendingApprovals) {
                    BadgedBox(
                        badge = {
                            Badge(containerColor = Color(0xFFEF4444), contentColor = Color.White) {
                                Text("$pendingCount")
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.HowToReg,
                            contentDescription = "Pending Sign-ups",
                            tint = Color.White
                        )
                    }
                }
            }

            currentUser?.let { user ->
                Box {
                    Row(
                        modifier = Modifier
                            .padding(end = 8.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(Color.White.copy(alpha = 0.2f))
                            .clickable { dropdownExpanded = true }
                            .padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ProfileAvatar(
                            photoUri = user.photoUri,
                            name = user.name,
                            size = 20.dp,
                            fallbackColor = Color.White.copy(alpha = 0.3f)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "${user.name.split(" ").first()} (${if (user.isAdmin) "Admin" else "Member"})",
                            color = Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Icon(
                            imageVector = Icons.Default.ArrowDropDown,
                            contentDescription = "Switch user",
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    DropdownMenu(
                        expanded = dropdownExpanded,
                        onDismissRequest = { dropdownExpanded = false }
                    ) {
                        Text(
                            text = "Switch Active User Role:",
                            style = MaterialTheme.typography.labelSmall,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            color = MaterialTheme.colorScheme.primary
                        )
                        allMembers.forEach { member ->
                            DropdownMenuItem(
                                text = {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        ProfileAvatar(
                                            photoUri = member.photoUri,
                                            name = member.name,
                                            size = 22.dp
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = "${member.name} (${member.relation})",
                                            fontWeight = if (member.id == user.id) FontWeight.Bold else FontWeight.Normal
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = if (member.isAdmin) "[Admin]" else "[Member]",
                                            fontSize = 11.sp,
                                            color = if (member.isAdmin) PrimaryGreen else Color.Gray
                                        )
                                    }
                                },
                                trailingIcon = {
                                    if (member.id == user.id) {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = "Selected",
                                            tint = PrimaryGreen
                                        )
                                    }
                                },
                                onClick = {
                                    onSelectUser(member)
                                    dropdownExpanded = false
                                }
                            )
                        }
                        HorizontalDivider()
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = "Log Out",
                                    color = Color(0xFFDC2626),
                                    fontWeight = FontWeight.SemiBold
                                )
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.ExitToApp,
                                    contentDescription = "Log Out",
                                    tint = Color(0xFFDC2626),
                                    modifier = Modifier.size(18.dp)
                                )
                            },
                            onClick = {
                                dropdownExpanded = false
                                onLogout()
                            }
                        )
                    }
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = PrimaryGreen,
            titleContentColor = Color.White,
            actionIconContentColor = Color.White
        )
    )
}
