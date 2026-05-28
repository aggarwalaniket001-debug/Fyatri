package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.ForeignerProfile
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistrationFormScreen(
    passportNumber: String,
    onRegisterSubmit: (ForeignerProfile) -> Unit,
    onBack: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var nationality by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var arrivalDate by remember { mutableStateOf("") }
    var selectedProfileType by remember { mutableStateOf("TOURIST") } // "STUDENT", "TOURIST", "VISITOR"

    // Education-specific
    var academicInstitution by remember { mutableStateOf("") }
    var studentCourse by remember { mutableStateOf("") }
    var localGuardian by remember { mutableStateOf("") }

    // Tourist-specific
    var hotelHostelName by remember { mutableStateOf("") }
    var touristDuration by remember { mutableStateOf("") }
    var plannedLocations by remember { mutableStateOf("") }

    // Visitor-specific
    var visitPurpose by remember { mutableStateOf("") }
    var hostOrgName by remember { mutableStateOf("") }
    var hostContactPhone by remember { mutableStateOf("") }

    var errorMessage by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Fyatri Registration Form",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = NavyAccent
                )
            )
        },
        containerColor = LightBackground
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Ministry header badge
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = SaffronLight),
                border = BorderStroke(1.dp, SaffronPrimary.copy(alpha = 0.5f))
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Filled.Info,
                        contentDescription = "Registration Info",
                        tint = NavyAccent,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "Registering Passport: $passportNumber. Fill out the pre-arrival declaration. Accurate location details secure your safe journey in India.",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = NavyAccent,
                            fontWeight = FontWeight.Medium
                        )
                    )
                }
            }

            // Step Title: Profile Category Selector
            Text(
                text = "Select Registration Profile",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = NavyAccent
                )
            )

            // Dynamic Tab-like radio selector for the 3 Categories (Ways)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ProfileTypeButton(
                    type = "STUDENT",
                    title = "Education",
                    icon = Icons.Filled.School,
                    selected = selectedProfileType == "STUDENT",
                    onClick = { selectedProfileType = "STUDENT" },
                    modifier = Modifier.weight(1f)
                )

                ProfileTypeButton(
                    type = "TOURIST",
                    title = "Tourist",
                    icon = Icons.Filled.TravelExplore,
                    selected = selectedProfileType == "TOURIST",
                    onClick = { selectedProfileType = "TOURIST" },
                    modifier = Modifier.weight(1f)
                )

                ProfileTypeButton(
                    type = "VISITOR",
                    title = "Visitor",
                    icon = Icons.Filled.Business,
                    selected = selectedProfileType == "VISITOR",
                    onClick = { selectedProfileType = "VISITOR" },
                    modifier = Modifier.weight(1f)
                )
            }

            // Text Inputs Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        "1. Basic Information",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = NavyAccent
                        )
                    )

                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Full Name (as in Passport)") },
                        leadingIcon = { Icon(Icons.Filled.Person, contentDescription = null) },
                        modifier = Modifier.fillMaxWidth().testTag("form_name_field"),
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = nationality,
                        onValueChange = { nationality = it },
                        label = { Text("Nationality") },
                        leadingIcon = { Icon(Icons.Filled.Public, contentDescription = null) },
                        modifier = Modifier.fillMaxWidth().testTag("form_nationality_field"),
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Email Address") },
                        leadingIcon = { Icon(Icons.Filled.Email, contentDescription = null) },
                        modifier = Modifier.fillMaxWidth().testTag("form_email_field"),
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = phone,
                        onValueChange = { phone = it },
                        label = { Text("Active Mobile Number") },
                        leadingIcon = { Icon(Icons.Filled.Phone, contentDescription = null) },
                        modifier = Modifier.fillMaxWidth().testTag("form_phone_field"),
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = arrivalDate,
                        onValueChange = { arrivalDate = it },
                        label = { Text("Intended Arrival Date (YYYY-MM-DD)") },
                        leadingIcon = { Icon(Icons.Filled.DateRange, contentDescription = null) },
                        placeholder = { Text("e.g. 2026-06-15") },
                        modifier = Modifier.fillMaxWidth().testTag("form_arrival_date_field"),
                        singleLine = true
                    )
                }
            }

            // Conditional specific profiles card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = when (selectedProfileType) {
                            "STUDENT" -> "2. Academic Institution Details"
                            "TOURIST" -> "2. Tourism & Accommodation"
                            else -> "2. Visitor & Referencer Specifics"
                        },
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = NavyAccent
                        )
                    )

                    when (selectedProfileType) {
                        "STUDENT" -> {
                            OutlinedTextField(
                                value = academicInstitution,
                                onValueChange = { academicInstitution = it },
                                label = { Text("Indian University Name") },
                                leadingIcon = { Icon(Icons.Filled.School, contentDescription = null) },
                                modifier = Modifier.fillMaxWidth().testTag("form_student_univ_field")
                            )

                            OutlinedTextField(
                                value = studentCourse,
                                onValueChange = { studentCourse = it },
                                label = { Text("Course of Study") },
                                leadingIcon = { Icon(Icons.Filled.Book, contentDescription = null) },
                                modifier = Modifier.fillMaxWidth().testTag("form_student_course_field")
                            )

                            OutlinedTextField(
                                value = localGuardian,
                                onValueChange = { localGuardian = it },
                                label = { Text("Local Guardian Name & Phone") },
                                leadingIcon = { Icon(Icons.Filled.ContactPhone, contentDescription = null) },
                                modifier = Modifier.fillMaxWidth().testTag("form_student_guardian_field")
                            )
                        }
                        "TOURIST" -> {
                            OutlinedTextField(
                                value = hotelHostelName,
                                onValueChange = { hotelHostelName = it },
                                label = { Text("Accommodation Address / Hotel") },
                                leadingIcon = { Icon(Icons.Filled.Hotel, contentDescription = null) },
                                modifier = Modifier.fillMaxWidth().testTag("form_tourist_hotel_field")
                            )

                            OutlinedTextField(
                                value = touristDuration,
                                onValueChange = { touristDuration = it },
                                label = { Text("Length of Stay (days)") },
                                leadingIcon = { Icon(Icons.Filled.Timer, contentDescription = null) },
                                modifier = Modifier.fillMaxWidth().testTag("form_tourist_duration_field")
                            )

                            OutlinedTextField(
                                value = plannedLocations,
                                onValueChange = { plannedLocations = it },
                                label = { Text("Intended Location / City") },
                                leadingIcon = { Icon(Icons.Filled.Map, contentDescription = null) },
                                placeholder = { Text("e.g. New Delhi, Agra, Mumbai") },
                                modifier = Modifier.fillMaxWidth().testTag("form_tourist_places_field")
                            )
                        }
                        "VISITOR" -> {
                            OutlinedTextField(
                                value = visitPurpose,
                                onValueChange = { visitPurpose = it },
                                label = { Text("Purpose of Visit (e.g. Business, Relatives)") },
                                leadingIcon = { Icon(Icons.Filled.Assignment, contentDescription = null) },
                                modifier = Modifier.fillMaxWidth().testTag("form_visitor_purpose_field")
                            )

                            OutlinedTextField(
                                value = hostOrgName,
                                onValueChange = { hostOrgName = it },
                                label = { Text("Host Individual / Org Name") },
                                leadingIcon = { Icon(Icons.Filled.BusinessCenter, contentDescription = null) },
                                modifier = Modifier.fillMaxWidth().testTag("form_visitor_host_field")
                            )

                            OutlinedTextField(
                                value = hostContactPhone,
                                onValueChange = { hostContactPhone = it },
                                label = { Text("Host Contact Phone Number") },
                                leadingIcon = { Icon(Icons.Filled.Phone, contentDescription = null) },
                                modifier = Modifier.fillMaxWidth().testTag("form_visitor_phone_field")
                            )
                        }
                    }
                }
            }

            if (errorMessage != null) {
                Text(
                    text = errorMessage!!,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Button(
                onClick = {
                    if (name.trim().isEmpty() || nationality.trim().isEmpty() || email.trim().isEmpty() || phone.trim().isEmpty()) {
                        errorMessage = "Please fill out all basic information fields."
                    } else {
                        val newProfile = ForeignerProfile(
                            passportNumber = passportNumber,
                            name = name,
                            nationality = nationality,
                            email = email,
                            phone = phone,
                            arrivalDate = arrivalDate.ifEmpty { "2026-06-01" },
                            profileType = selectedProfileType,
                            academicInstitution = academicInstitution,
                            studentCourse = studentCourse,
                            localGuardian = localGuardian,
                            hotelHostelName = hotelHostelName,
                            touristDuration = touristDuration,
                            plannedLocations = plannedLocations,
                            visitPurpose = visitPurpose,
                            hostOrgName = hostOrgName,
                            hostContactPhone = hostContactPhone,
                            qrCodeId = "FYATRI-$passportNumber-${System.currentTimeMillis() % 100000}"
                        )
                        onRegisterSubmit(newProfile)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("form_register_button"),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ForestGreen,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(100.dp)
            ) {
                Icon(Icons.Filled.HowToReg, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Complete & Generate Entry Clearance", fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun ProfileTypeButton(
    type: String,
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier
            .height(95.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (selected) Color(0xFFE8DEF8) else Color.White
        ),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(
            width = if (selected) 2.dp else 1.dp,
            color = if (selected) SaffronPrimary else Color(0xFFCAC4D0)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (selected) 2.dp else 1.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (selected) SaffronPrimary else Color(0xFF49454F),
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = if (selected) SaffronPrimary else Color(0xFF1D1B1E),
                    fontSize = 11.sp
                ),
                textAlign = TextAlign.Center
            )
        }
    }
}
