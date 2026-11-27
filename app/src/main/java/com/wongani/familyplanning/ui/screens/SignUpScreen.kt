package com.wongani.familyplanning.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wongani.familyplanning.data.model.FamilyMember
import com.wongani.familyplanning.ui.components.ImageSourcePickerDialog
import com.wongani.familyplanning.ui.components.ProfileAvatar
import com.wongani.familyplanning.ui.components.createCameraFileUri
import com.wongani.familyplanning.ui.components.saveUriToInternalStorage
import com.wongani.familyplanning.ui.theme.PrimaryGreen
import com.wongani.familyplanning.ui.viewmodel.FamilyViewModel
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignUpScreen(
    viewModel: FamilyViewModel,
    onNavigateToLogin: () -> Unit
) {
    val context = LocalContext.current
    var name by remember { mutableStateOf("") }
    var relation by remember { mutableStateOf("Child") }
    var role by remember { mutableStateOf(FamilyMember.ROLE_MEMBER) }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var photoUriString by remember { mutableStateOf<String?>(null) }

    var passwordVisible by remember { mutableStateOf(false) }
    var relationExpanded by remember { mutableStateOf(false) }
    var roleExpanded by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var showSuccessDialog by remember { mutableStateOf(false) }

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
            val savedPath = saveUriToInternalStorage(context, it, "signup_member")
            if (savedPath != null) {
                photoUriString = savedPath
            }
        }
    }

    val relations = listOf("Father", "Mother", "Son", "Daughter", "Grandparent", "Aunt", "Uncle", "Sibling", "Other")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onNavigateToLogin) {
                    Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back", tint = PrimaryGreen)
                }
                Text(
                    text = "Create Family Account",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryGreen
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Card
            ElevatedCard(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.elevatedCardElevation(defaultElevation = 3.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Member Registration",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Sign up as Administrator or Family Member. Account requires Admin approval before login.",
                        fontSize = 12.sp,
                        color = Color.Gray
                    )

                    // Profile Photo Option
                    Box(
                        modifier = Modifier
                            .size(76.dp)
                            .clip(CircleShape)
                            .clickable { showImageSourcePicker = true },
                        contentAlignment = Alignment.Center
                    ) {
                        ProfileAvatar(
                            photoUri = photoUriString,
                            name = if (name.isNotBlank()) name else "New",
                            size = 76.dp,
                            fallbackColor = PrimaryGreen
                        )
                    }

                    TextButton(onClick = { showImageSourcePicker = true }) {
                        Icon(imageVector = Icons.Default.AddAPhoto, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(if (photoUriString != null) "Photo Added (Camera/Gallery)" else "Upload Photo (Camera/Gallery)")
                    }

                    // Full Name
                    OutlinedTextField(
                        value = name,
                        onValueChange = {
                            name = it
                            errorMessage = null
                        },
                        label = { Text("Full Name *") },
                        placeholder = { Text("e.g., Wongani Malivenji") },
                        leadingIcon = { Icon(Icons.Default.Person, contentDescription = "Name", tint = PrimaryGreen) },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    // Relation Dropdown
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
                            modifier = Modifier
                                .menuAnchor()
                                .fillMaxWidth()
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

                    // Account Role Dropdown
                    ExposedDropdownMenuBox(
                        expanded = roleExpanded,
                        onExpandedChange = { roleExpanded = it }
                    ) {
                        OutlinedTextField(
                            value = if (role == FamilyMember.ROLE_ADMIN) "Family Administrator (Full Access)" else "Family Member (View & Tasks)",
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Account Role *") },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = roleExpanded) },
                            modifier = Modifier
                                .menuAnchor()
                                .fillMaxWidth()
                        )
                        ExposedDropdownMenu(
                            expanded = roleExpanded,
                            onDismissRequest = { roleExpanded = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text("Family Member (View plans & update assigned tasks)") },
                                onClick = {
                                    role = FamilyMember.ROLE_MEMBER
                                    roleExpanded = false
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("Family Administrator (Create & manage family plans)") },
                                onClick = {
                                    role = FamilyMember.ROLE_ADMIN
                                    roleExpanded = false
                                }
                            )
                        }
                    }

                    // Phone
                    OutlinedTextField(
                        value = phone,
                        onValueChange = { phone = it },
                        label = { Text("Phone / WhatsApp") },
                        placeholder = { Text("+265 999 123 456") },
                        leadingIcon = { Icon(Icons.Default.Phone, contentDescription = "Phone", tint = PrimaryGreen) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    // Password
                    OutlinedTextField(
                        value = password,
                        onValueChange = {
                            password = it
                            errorMessage = null
                        },
                        label = { Text("Password *") },
                        leadingIcon = { Icon(Icons.Default.Lock, contentDescription = "Password", tint = PrimaryGreen) },
                        trailingIcon = {
                            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                Icon(
                                    imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                    contentDescription = "Toggle password"
                                )
                            }
                        },
                        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    // Confirm Password
                    OutlinedTextField(
                        value = confirmPassword,
                        onValueChange = {
                            confirmPassword = it
                            errorMessage = null
                        },
                        label = { Text("Confirm Password *") },
                        leadingIcon = { Icon(Icons.Default.Lock, contentDescription = "Confirm", tint = PrimaryGreen) },
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    errorMessage?.let { error ->
                        Text(
                            text = error,
                            color = Color(0xFFDC2626),
                            fontSize = 12.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = {
                            when {
                                name.isBlank() -> errorMessage = "Please enter your full name."
                                password.length < 4 -> errorMessage = "Password must be at least 4 characters."
                                password != confirmPassword -> errorMessage = "Passwords do not match."
                                else -> {
                                    viewModel.signUp(
                                        name = name,
                                        relation = relation,
                                        role = role,
                                        phone = phone,
                                        password = password,
                                        photoUri = photoUriString,
                                        onSubmitted = {
                                            showSuccessDialog = true
                                        }
                                    )
                                }
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "Submit Sign-Up Request",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Already have an account?", color = Color.Gray, fontSize = 14.sp)
                TextButton(onClick = onNavigateToLogin) {
                    Text(text = "Sign In", color = PrimaryGreen, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
            }
        }
    }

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

    if (showSuccessDialog) {
        AlertDialog(
            onDismissRequest = {
                showSuccessDialog = false
                onNavigateToLogin()
            },
            title = { Text("Registration Submitted! ⏳") },
            text = {
                Text(
                    text = "Your account registration request has been submitted successfully.\n\nAn Administrator must approve your account before you can log in.",
                    fontSize = 14.sp
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showSuccessDialog = false
                        onNavigateToLogin()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen)
                ) {
                    Text("Return to Sign In")
                }
            }
        )
    }
}
