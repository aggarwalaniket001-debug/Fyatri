package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.EmergencyLog
import com.example.data.model.ForeignerProfile
import com.example.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    profile: ForeignerProfile?,
    emergencyLogs: List<EmergencyLog>,
    onUpdateLocation: (Double, Double, String) -> Unit,
    onTriggerSOS: (String, Double, Double, String) -> Unit,
    onLogout: () -> Unit
) {
    var selectedTab by remember { mutableStateOf(0) } // 0: Digital Card, 1: Location Check-in, 2: Safety Help

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column(modifier = Modifier.padding(start = 4.dp)) {
                        Text(
                            "Fyatri Portal",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 0.5.sp,
                                color = SaffronPrimary
                            )
                        )
                        Text(
                            "GOVT. OF INDIA",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = Color(0xFF49454F),
                                letterSpacing = 1.2.sp,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = onLogout,
                        modifier = Modifier
                            .padding(end = 8.dp)
                            .size(38.dp)
                            .background(Color(0xFFE8DEF8), RoundedCornerShape(19.dp))
                    ) {
                        Icon(
                            Icons.Filled.Logout,
                            contentDescription = "Logout",
                            tint = SaffronPrimary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = LightBackground
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color(0xFFF7F2FA),
                modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)
            ) {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = { Icon(Icons.Filled.Badge, contentDescription = "Digital Card") },
                    label = { Text("Entry Card", fontSize = 11.sp, fontWeight = FontWeight.SemiBold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = SaffronPrimary,
                        selectedTextColor = SaffronPrimary,
                        unselectedIconColor = Color(0xFF49454F),
                        unselectedTextColor = Color(0xFF49454F),
                        indicatorColor = Color(0xFFE8DEF8)
                    ),
                    modifier = Modifier.testTag("nav_tab_card")
                )

                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    icon = { Icon(Icons.Filled.AddLocation, contentDescription = "Location Reporting") },
                    label = { Text("Report Stay", fontSize = 11.sp, fontWeight = FontWeight.SemiBold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = SaffronPrimary,
                        selectedTextColor = SaffronPrimary,
                        unselectedIconColor = Color(0xFF49454F),
                        unselectedTextColor = Color(0xFF49454F),
                        indicatorColor = Color(0xFFE8DEF8)
                    ),
                    modifier = Modifier.testTag("nav_tab_report")
                )

                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    icon = { Icon(Icons.Filled.LocalPolice, contentDescription = "Safety Help") },
                    label = { Text("Police & Help", fontSize = 11.sp, fontWeight = FontWeight.SemiBold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = SaffronPrimary,
                        selectedTextColor = SaffronPrimary,
                        unselectedIconColor = Color(0xFF49454F),
                        unselectedTextColor = Color(0xFF49454F),
                        indicatorColor = Color(0xFFE8DEF8)
                    ),
                    modifier = Modifier.testTag("nav_tab_help")
                )
            }
        },
        containerColor = LightBackground
    ) { innerPadding ->
        if (profile == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = SaffronPrimary)
            }
        } else {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                AnimatedContent(
                    targetState = selectedTab,
                    transitionSpec = {
                        slideInHorizontally { width -> if (targetState > initialState) width else -width } + fadeIn() togetherWith
                                slideOutHorizontally { width -> if (targetState > initialState) -width else width } + fadeOut()
                    },
                    label = "tab_transition"
                ) { targetTab ->
                    when (targetTab) {
                        0 -> DigitalCardTab(profile)
                        1 -> LocationCheckInTab(profile, emergencyLogs, onUpdateLocation)
                        2 -> SafetyHelpTab(profile, emergencyLogs, onTriggerSOS)
                    }
                }
            }
        }
    }
}

@Composable
fun DigitalCardTab(profile: ForeignerProfile) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Text(
                text = "Official Foreigner Pre-Entry Permit",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = NavyAccent
                ),
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                text = "Show this QR clearance card to Indian Bureau of Immigration upon arrival.",
                style = MaterialTheme.typography.bodySmall.copy(color = Color.Gray),
                modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp)
            )
        }

        item {
            // The Verified Registration Identity Card (styled with high-end lavender and deep purple borders)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.5.dp, SaffronPrimary, RoundedCornerShape(24.dp)),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF3E7F3)),
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    // Ashoka Chakra watermark background on the card (recolored in soft purple)
                    Canvas(modifier = Modifier.matchParentSize()) {
                        val center = Offset(size.width * 0.82f, size.height * 0.5f)
                        val radius = size.height * 0.35f
                        // Outer rim
                        drawCircle(
                            color = SaffronPrimary.copy(alpha = 0.05f),
                            radius = radius,
                            center = center,
                            style = androidx.compose.ui.graphics.drawscope.Stroke(width = 3f)
                        )
                        // Inner wheel lines
                        for (i in 0 until 12) {
                            val angle = (i * 15) * Math.PI / 180.0
                            val dx = (radius * Math.cos(angle)).toFloat()
                            val dy = (radius * Math.sin(angle)).toFloat()
                            drawLine(
                                color = SaffronPrimary.copy(alpha = 0.04f),
                                start = Offset(center.x - dx, center.y - dy),
                                end = Offset(center.x + dx, center.y + dy),
                                strokeWidth = 2f
                            )
                        }
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp)
                    ) {
                        // Card Header
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier
                                            .size(8.dp)
                                            .background(SaffronPrimary, RoundedCornerShape(4.dp))
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        "GOVERNMENT OF INDIA",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = SaffronPrimary,
                                            fontWeight = FontWeight.Bold,
                                            letterSpacing = 1.2.sp
                                        )
                                    )
                                }
                                Text(
                                    "FYATRI DIGITAL ENTRY CLEARANCE SYSTEM",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = Color(0xFF49454F),
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                )
                            }

                            // Minimal official Indian tricolor signifier
                            Row(modifier = Modifier.height(8.dp).width(20.dp)) {
                                Box(modifier = Modifier.weight(1f).fillMaxHeight().background(Color(0xFFFF9933)))
                                Box(modifier = Modifier.weight(1f).fillMaxHeight().background(Color.White))
                                Box(modifier = Modifier.weight(1f).fillMaxHeight().background(Color(0xFF138808)))
                            }
                        }

                        Divider(
                            modifier = Modifier.padding(vertical = 12.dp),
                            color = Color(0xFFCAC4D0)
                        )

                        // Traveler Name
                        Text(
                            text = "NAME OF TRAVELER",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = Color(0xFF49454F),
                                fontWeight = FontWeight.Bold
                            )
                        )
                        Text(
                            text = profile.name.uppercase(),
                            style = MaterialTheme.typography.titleMedium.copy(
                                color = NavyAccent,
                                fontWeight = FontWeight.Black,
                                letterSpacing = 0.5.sp
                            )
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.weight(1.5f)) {
                                Text(
                                    text = "PASSPORT NUMBER",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = Color(0xFF49454F),
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                                Text(
                                    text = profile.passportNumber,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        color = NavyAccent,
                                        fontWeight = FontWeight.Bold,
                                        fontFamily = FontFamily.Monospace
                                    )
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "NATIONALITY",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = Color(0xFF49454F),
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                                Text(
                                    text = profile.nationality.uppercase(),
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        color = NavyAccent,
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.weight(1.5f)) {
                                Text(
                                    text = "REGISTRATION PROFILE",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = Color(0xFF49454F),
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = when (profile.profileType) {
                                            "STUDENT" -> Icons.Filled.School
                                            "TOURIST" -> Icons.Filled.TravelExplore
                                            else -> Icons.Filled.Business
                                        },
                                        contentDescription = null,
                                        tint = SaffronPrimary,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = when (profile.profileType) {
                                            "STUDENT" -> "FOREIGN STUDENT"
                                            "TOURIST" -> "INDIAN TOURIST"
                                            else -> "OFFICIAL VISITOR"
                                        },
                                        style = MaterialTheme.typography.bodyMedium.copy(
                                            color = NavyAccent,
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "ARRIVAL DATE",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = Color(0xFF49454F),
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                                Text(
                                    text = profile.arrivalDate,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        color = NavyAccent,
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Custom Mock QR code and status badge (placed in high contrast white container)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color.White, RoundedCornerShape(16.dp))
                                .border(1.dp, Color(0xFFCAC4D0), RoundedCornerShape(16.dp))
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        Icons.Filled.VerifiedUser,
                                        contentDescription = "Cleared",
                                        tint = ForestGreen,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "VERIFIED ENTRY",
                                        style = MaterialTheme.typography.bodyMedium.copy(
                                            color = ForestGreen,
                                            fontWeight = FontWeight.ExtraBold,
                                            letterSpacing = 0.5.sp
                                        )
                                    )
                                }
                                Text(
                                    "MHA ENTRY-CLEARED STATUS",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = Color(0xFF49454F),
                                        fontSize = 8.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                            }

                            MockQRCodeWidget(code = profile.qrCodeId)
                        }
                    }
                }
            }
        }

        // Expanded Profile Details card based on Category
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, Color(0xFFCAC4D0)),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Registration Parameters",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = NavyAccent
                        )
                    )

                    Divider(color = Color(0xFFCAC4D0).copy(alpha = 0.5f))

                    when (profile.profileType) {
                        "STUDENT" -> {
                            MetadataRow(label = "Host University", value = profile.academicInstitution)
                            MetadataRow(label = "Course of Study", value = profile.studentCourse)
                            MetadataRow(label = "Local Guardian Desk", value = profile.localGuardian)
                        }
                        "TOURIST" -> {
                            MetadataRow(label = "Hostel / Accommodation", value = profile.hotelHostelName)
                            MetadataRow(label = "Active Days Stay", value = "${profile.touristDuration} Days")
                            MetadataRow(label = "Locations Planned", value = profile.plannedLocations)
                        }
                        "VISITOR" -> {
                            MetadataRow(label = "Purpose Declared", value = profile.visitPurpose)
                            MetadataRow(label = "Host Entity / Sponsor", value = profile.hostOrgName)
                            MetadataRow(label = "Host Support Phone", value = profile.hostContactPhone)
                        }
                    }

                    MetadataRow(label = "Primary Entry Point", value = profile.locationName)
                }
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, Color(0xFFCAC4D0))
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Filled.Security,
                        contentDescription = "Security Status",
                        tint = ForestGreen,
                        modifier = Modifier.size(36.dp)
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            text = "Country Safeguard Active",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = NavyAccent
                            )
                        )
                        Text(
                            text = "Your pre-entry verification is registered with local police hubs. Utilize the Help tab to discover active police stations nearby.",
                            style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF49454F))
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun LocationCheckInTab(
    profile: ForeignerProfile,
    emergencyLogs: List<EmergencyLog>,
    onUpdateLocation: (Double, Double, String) -> Unit
) {
    var locationNameInput by remember { mutableStateOf("") }
    var latInput by remember { mutableStateOf("28.6139") }
    var lngInput by remember { mutableStateOf("77.2090") }
    var selectedCheckpointOption by remember { mutableStateOf("") }

    val touristHotspots = listOf(
        "Indira Gandhi Int'l Airport (DEL)",
        "Chhatrapati Shivaji Airport (BOM)",
        "Taj Mahal Precinct, Agra (UP)",
        "Delhi University North Campus",
        "Calangute Police Hub, Goa",
        "Tech Park, Bengaluru",
        "IIT Madras Campus"
    )

    val checkInLogs = remember(emergencyLogs) {
        emergencyLogs.filter { it.type == "LOCATION_UPDATE" }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Secure Stay Details & Check-In",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = NavyAccent
                )
            )
            Text(
                text = "Keep the security administration updated by submitting your active coordinates during travel.",
                style = MaterialTheme.typography.bodySmall.copy(color = Color.Gray)
            )
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, Color(0xFFCAC4D0)),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        "File Check-in Report",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = NavyAccent
                        )
                    )

                    Text("Quick Select Landmark Checkpoint:", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold))

                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        touristHotspots.chunked(2).forEach { pair ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                pair.forEach { spot ->
                                    val isSelected = selectedCheckpointOption == spot
                                    InputChip(
                                        selected = isSelected,
                                        onClick = {
                                            selectedCheckpointOption = spot
                                            locationNameInput = spot
                                            when (spot) {
                                                "Indira Gandhi Int'l Airport (DEL)" -> { latInput = "28.5562"; lngInput = "77.1000" }
                                                "Chhatrapati Shivaji Airport (BOM)" -> { latInput = "19.0896"; lngInput = "72.8656" }
                                                "Taj Mahal Precinct, Agra (UP)" -> { latInput = "27.1751"; lngInput = "78.0421" }
                                                "Delhi University North Campus" -> { latInput = "28.6908"; lngInput = "77.2066" }
                                                "Calangute Police Hub, Goa" -> { latInput = "15.5439"; lngInput = "73.7547" }
                                                "Tech Park, Bengaluru" -> { latInput = "12.9716"; lngInput = "77.5946" }
                                                "IIT Madras Campus" -> { latInput = "12.9915"; lngInput = "80.2425" }
                                            }
                                        },
                                        label = { Text(spot, fontSize = 10.sp, maxLines = 1) },
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        }
                    }

                    Divider(color = Color(0xFFCAC4D0), modifier = Modifier.padding(vertical = 8.dp))

                    OutlinedTextField(
                        value = locationNameInput,
                        onValueChange = { locationNameInput = it },
                        label = { Text("Or Type Custom Accommodation / Local Spot") },
                        modifier = Modifier.fillMaxWidth().testTag("custom_location_input"),
                        leadingIcon = { Icon(Icons.Filled.Place, contentDescription = null, tint = SaffronPrimary) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = NavyAccent,
                            unfocusedTextColor = NavyAccent,
                            focusedBorderColor = SaffronPrimary,
                            unfocusedBorderColor = Color(0xFFCAC4D0),
                            cursorColor = SaffronPrimary
                        ),
                        shape = RoundedCornerShape(12.dp)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = latInput,
                            onValueChange = { latInput = it },
                            label = { Text("Latitude") },
                            modifier = Modifier.weight(1f).testTag("custom_latitude_input"),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = NavyAccent,
                                unfocusedTextColor = NavyAccent,
                                focusedBorderColor = SaffronPrimary,
                                unfocusedBorderColor = Color(0xFFCAC4D0)
                            ),
                            shape = RoundedCornerShape(12.dp)
                        )
                        OutlinedTextField(
                            value = lngInput,
                            onValueChange = { lngInput = it },
                            label = { Text("Longitude") },
                            modifier = Modifier.weight(1f).testTag("custom_longitude_input"),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = NavyAccent,
                                unfocusedTextColor = NavyAccent,
                                focusedBorderColor = SaffronPrimary,
                                unfocusedBorderColor = Color(0xFFCAC4D0)
                            ),
                            shape = RoundedCornerShape(12.dp)
                        )
                    }

                    Button(
                        onClick = {
                            if (locationNameInput.trim().isNotEmpty()) {
                                val latVal = latInput.toDoubleOrNull() ?: 28.6139
                                val lngVal = lngInput.toDoubleOrNull() ?: 77.209
                                onUpdateLocation(latVal, lngVal, locationNameInput.trim())
                                locationNameInput = ""
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = NavyAccent, contentColor = Color.White),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .padding(top = 4.dp)
                            .testTag("submit_checkin_button"),
                        shape = RoundedCornerShape(100.dp)
                    ) {
                        Icon(Icons.Filled.MyLocation, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Broadcast Secure Check-In", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        item {
            Text(
                "Check-in / Safety Location History",
                style = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = NavyAccent
                )
            )
        }

        if (checkInLogs.isEmpty()) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(Icons.Filled.DoneAll, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(36.dp))
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            "No check-ins filed yet. Your pre-arrival airport clearance is active.",
                            style = MaterialTheme.typography.bodySmall.copy(color = Color.LightGray),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        } else {
            items(checkInLogs) { log ->
                CheckInLogCard(log)
            }
        }
    }
}

@Composable
fun SafetyHelpTab(
    profile: ForeignerProfile,
    emergencyLogs: List<EmergencyLog>,
    onTriggerSOS: (String, Double, Double, String) -> Unit
) {
    var sosReasonInput by remember { mutableStateOf("") }
    var isEmergencyTriggered by remember { mutableStateOf(false) }

    val coreHelplines = listOf(
        HelplineItem("National Police Helpline", "112", "Emergency dispatch for all states", Icons.Filled.LocalPolice),
        HelplineItem("Foreigner Multilingual Support", "1363", "24/7 tourism safety desk in 12 languages", Icons.Filled.Language),
        HelplineItem("Ambulance Service", "102", "Emergency medical response team", Icons.Filled.MedicalServices),
        HelplineItem("Women Distress Response Desk", "1091", "Exclusive safety helpline", Icons.Filled.SupportAgent)
    )

    val statesTouristPolice = listOf(
        HelplineItem("Delhi Tourist Police Cell", "+91-11-42750311", "Delhi Capital Region Desk", Icons.Filled.Phone),
        HelplineItem("Goa Tourist Police Command", "+91-832-2425712", "Calangute & Coastal Desk", Icons.Filled.Phone),
        HelplineItem("Agra Tourist Hub Counter", "+91-562-2239121", "Taj Ganj Police Station", Icons.Filled.Phone),
        HelplineItem("Jaipur Tourist Assistance", "+91-141-2244462", "Rajasthan Tourism Desk", Icons.Filled.Phone)
    )

    val activeSOSLogs = remember(emergencyLogs) {
        emergencyLogs.filter { it.type == "SOS" }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Emergency Police & Help Center",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = NavyAccent
                )
            )
            Text(
                text = "Quickly trigger SOS safety broadcasts or locate active tourist security dispatchers.",
                style = MaterialTheme.typography.bodySmall.copy(color = Color.Gray)
            )
        }

        // Active Emergency SOS Form
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = if (isEmergencyTriggered) EmergencyBg else Color.White
                ),
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(
                    width = 1.5.dp,
                    color = if (isEmergencyTriggered) EmergencyRed else Color(0xFFCAC4D0)
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = if (isEmergencyTriggered) "SOS DISTRESS ACTIVE!" else "Distress SOS Silent Alarm",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = if (isEmergencyTriggered) EmergencyRed else NavyAccent
                            )
                        )
                        Icon(
                            imageVector = Icons.Filled.CrisisAlert,
                            contentDescription = null,
                            tint = if (isEmergencyTriggered) EmergencyRed else Color.Gray,
                            modifier = Modifier.size(24.dp)
                        )
                    }

                    if (isEmergencyTriggered) {
                        Text(
                            text = "A direct warning has been issued with your passport ID ${profile.passportNumber} and coordinates (${profile.currentLatitude}, ${profile.currentLongitude}). Police authorities have been alerted.",
                            style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF1D1B1E), fontWeight = FontWeight.SemiBold)
                        )
                        Button(
                            onClick = { isEmergencyTriggered = false },
                            colors = ButtonDefaults.buttonColors(containerColor = ForestGreen, contentColor = Color.White),
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(100.dp)
                        ) {
                            Text("Mark Safe / Reset Alarm", fontWeight = FontWeight.Bold)
                        }
                    } else {
                        OutlinedTextField(
                            value = sosReasonInput,
                            onValueChange = { sosReasonInput = it },
                            label = { Text("Brief Emergency Cause") },
                            placeholder = { Text("e.g. Physical threat, medical emergency, accident") },
                            modifier = Modifier.fillMaxWidth().testTag("sos_reason_text"),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = NavyAccent,
                                unfocusedTextColor = NavyAccent,
                                focusedBorderColor = EmergencyRed,
                                cursorColor = EmergencyRed,
                                unfocusedBorderColor = Color(0xFFCAC4D0)
                            ),
                            shape = RoundedCornerShape(12.dp)
                        )

                        Button(
                            onClick = {
                                if (sosReasonInput.trim().isNotEmpty()) {
                                    onTriggerSOS(
                                        sosReasonInput.trim(),
                                        profile.currentLatitude,
                                        profile.currentLongitude,
                                        profile.locationName
                                    )
                                    isEmergencyTriggered = true
                                    sosReasonInput = ""
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = EmergencyRed, contentColor = Color.White),
                            modifier = Modifier.fillMaxWidth().height(48.dp).testTag("sos_submit_button"),
                            shape = RoundedCornerShape(100.dp)
                        ) {
                            Icon(Icons.Filled.Security, contentDescription = null, tint = Color.White)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Trigger SOS Police Dispatch", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // Active Emergency SOS History
        if (activeSOSLogs.isNotEmpty()) {
            item {
                Text(
                    text = "Active Distress Incident Logs",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = Color.Red)
                )
            }
            items(activeSOSLogs) { log ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEBEE))
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Warning, contentDescription = null, tint = Color.Red)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                "SOS Reported: ${log.description}",
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, color = Color.Red)
                            )
                        }
                        Text(
                            "Logged near: ${log.locationName} (${log.latitude}, ${log.longitude})",
                            style = MaterialTheme.typography.labelSmall.copy(color = Color.DarkGray)
                        )
                    }
                }
            }
        }

        // 1. National Helplines Section
        item {
            Text(
                "National Emergency Helplines (24/7)",
                style = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = NavyAccent
                )
            )
        }

        items(coreHelplines) { item ->
            HelplineCard(item)
        }

        // 2. States Tourist Police desks
        item {
            Text(
                "Tourist Police Hubs (Agra, Goa, Delhi...)",
                style = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = NavyAccent
                )
            )
        }

        items(statesTouristPolice) { item ->
            HelplineCard(item)
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = SaffronLight),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, SaffronPrimary.copy(alpha = 0.3f))
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        "🔒 Safety Clause for India Visitor",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold, color = NavyAccent)
                    )
                    Text(
                        "Under the Foreigners Act, keeping location records secure safeguards our guests and local sovereignty. All transmission coordinates are encrypted & shared exclusively with corresponding Tourist Police counters.",
                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp, color = Color(0xFF49454F))
                    )
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun HelplineCard(item: HelplineItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, Color(0xFFCAC4D0)),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(Color(0xFFE8DEF8), RoundedCornerShape(22.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(item.icon, contentDescription = null, tint = SaffronPrimary, modifier = Modifier.size(20.dp))
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = item.name,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = NavyAccent
                        )
                    )
                    Text(
                        text = item.description,
                        style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF49454F), fontSize = 11.sp)
                    )
                }
            }

            Text(
                text = item.number,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Black,
                    color = SaffronPrimary,
                    letterSpacing = 0.5.sp
                )
            )
        }
    }
}

data class HelplineItem(
    val name: String,
    val number: String,
    val description: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

@Composable
fun MockQRCodeWidget(code: String) {
    Box(
        modifier = Modifier
            .size(52.dp)
            .background(Color.White, RoundedCornerShape(4.dp))
            .padding(4.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            for (r in 0 until 5) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    for (c in 0 until 5) {
                        val isCorner = (r < 2 && c < 2) || (r < 2 && c > 2) || (r > 2 && c < 2)
                        val dotEnabled = isCorner || ((r + c + code.length) % 2 == 0)
                        Box(
                            modifier = Modifier
                                .size(7.dp)
                                .background(
                                    if (dotEnabled) Color.Black else Color.Transparent,
                                    RoundedCornerShape(1.dp)
                                )
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MetadataRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall.copy(color = Color.Gray, fontWeight = FontWeight.Medium)
        )
        Text(
            text = value.ifEmpty { "Not Prescribed" },
            style = MaterialTheme.typography.bodySmall.copy(color = NavyAccent, fontWeight = FontWeight.Bold),
            textAlign = TextAlign.End
        )
    }
}

@Composable
fun CheckInLogCard(log: EmergencyLog) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, Color(0xFFCAC4D0)),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(GreenLight, RoundedCornerShape(22.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Filled.Verified, contentDescription = null, tint = ForestGreen)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = log.locationName,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = NavyAccent
                    )
                )
                Text(
                    text = "Coordinates: ${log.latitude}, ${log.longitude}",
                    style = MaterialTheme.typography.labelSmall.copy(color = Color(0xFF49454F))
                )
                Text(
                    text = SimpleDateFormat("MMM dd, yyyy • HH:mm", Locale.getDefault()).format(Date(log.timestamp)),
                    style = MaterialTheme.typography.labelSmall.copy(color = Color(0xFF49454F), fontSize = 9.sp)
                )
            }
        }
    }
}
