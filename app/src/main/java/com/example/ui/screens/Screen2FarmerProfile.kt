package com.example.ui.screens

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.WaterDrop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.AppScreen
import com.example.ui.components.CornerPalmFronds
import com.example.ui.components.CornerRibbonAccent
import com.example.ui.theme.*

/**
 * SCREEN 2: Agricultural Profile (الملف الزراعي - بيانات المزرعة والمحاصيل)
 * 100% Exact match of the user's provided specification and reference screen:
 * - Farmer: أحمد محمد, FM-12487, Reg: 12 مارس 2023, Location: الجفرة
 * - Total Palms: 150 نخلة (132 منتج، 18 حديث)
 * - Land Area: 5 هكتار (4.2 مزروعة، 0.8 بور)
 * - 8 Cultivated Date Varieties:
 *     الدقلة 45، الصعيدي 32، الحمراوي 24، المجهول 18، الخضراي 13، التاغيات 10، البستيان 5، الآبل 3
 * - Season & Irrigation details: Harvest status, drip irrigation (92%), last harvest date
 * - Action button: تعديل البيانات
 * - Quick shortcuts to financial ledger, smart calculator, weather alerts
 */
@Composable
fun Screen2FarmerProfile(
    onNavigate: (AppScreen) -> Unit,
    onBack: () -> Unit,
    onOpenAllScreensGrid: () -> Unit
) {
    val context = LocalContext.current
    var showEditDialog by remember { mutableStateOf(false) }

    // State for farm data
    var farmerName by remember { mutableStateOf("أحمد محمد") }
    var farmerIdNumber by remember { mutableStateOf("FM-12487") }
    var farmLocation by remember { mutableStateOf("الجفرة") }
    var totalPalms by remember { mutableIntStateOf(150) }
    var productivePalms by remember { mutableIntStateOf(132) }
    var youngPalms by remember { mutableIntStateOf(18) }
    var totalAreaHectare by remember { mutableDoubleStateOf(5.0) }
    var cultivatedAreaHectare by remember { mutableDoubleStateOf(4.2) }
    var fallowAreaHectare by remember { mutableDoubleStateOf(0.8) }

    val varietiesList = remember {
        listOf(
            "الدقلة" to 45,
            "الصعيدي" to 32,
            "الحمراوي" to 24,
            "المجهول" to 18,
            "الخضراي" to 13,
            "التاغيات" to 10,
            "البستيان" to 5,
            "الآبل" to 3
        )
    }

    Scaffold(
        containerColor = OasisBackground
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(OasisBackground)
        ) {
            // Corner palm frond watermarks
            CornerPalmFronds(
                modifier = Modifier
                    .size(230.dp)
                    .align(Alignment.TopStart),
                isTopLeft = true
            )
            CornerPalmFronds(
                modifier = Modifier
                    .size(230.dp)
                    .align(Alignment.BottomEnd),
                isTopLeft = false
            )

            // Top Bar with Navigation Controls
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.85f))
                        .testTag("farmer_profile_back_btn")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "رجوع",
                        tint = OasisPrimary,
                        modifier = Modifier.size(22.dp)
                    )
                }

                IconButton(
                    onClick = onOpenAllScreensGrid,
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.85f))
                        .testTag("farmer_profile_grid_btn")
                ) {
                    Icon(
                        imageVector = Icons.Default.GridView,
                        contentDescription = "استعراض الشاشات",
                        tint = OasisPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            // Scrollable Content
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .statusBarsPadding()
                    .navigationBarsPadding()
                    .padding(horizontal = 18.dp, vertical = 6.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(10.dp))

                // Official Waha Logo
                Image(
                    painter = painterResource(id = R.drawable.waha_logo),
                    contentDescription = "شعار باسقة",
                    modifier = Modifier
                        .height(40.dp)
                        .aspectRatio(1f / 1.2f, matchHeightConstraintsFirst = true)
                        .testTag("profile_palm_tree_logo"),
                    contentScale = androidx.compose.ui.layout.ContentScale.Fit
                )

                Spacer(modifier = Modifier.height(6.dp))

                // Title: الملف الزراعي - بيانات المزرعة والمحاصيل
                Text(
                    text = "الملف الزراعي - بيانات المزرعة والمحاصيل",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = OasisPrimary,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(16.dp))

                // FARMER PROFILE CARD (المزارع: أحمد محمد)
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(elevation = 3.dp, shape = RoundedCornerShape(22.dp))
                        .clip(RoundedCornerShape(22.dp))
                        .testTag("farmer_identity_card"),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFE8E0D2))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        // Farmer Avatar (Left side in LTR, or visual left)
                        Box(
                            modifier = Modifier
                                .size(88.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFEDE5D8)),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.img_farmer_avatar),
                                contentDescription = "صورة المزارع",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(CircleShape)
                            )
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        // Farmer Details (RTL aligned)
                        Column(
                            modifier = Modifier.weight(1f),
                            horizontalAlignment = Alignment.End
                        ) {
                            Text(
                                text = "المزارع: $farmerName",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = OasisPrimary,
                                textAlign = TextAlign.End
                            )
                            Spacer(modifier = Modifier.height(3.dp))

                            Text(
                                text = "رقم المزارع: $farmerIdNumber",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color(0xFF4A4A4A),
                                textAlign = TextAlign.End
                            )
                            Spacer(modifier = Modifier.height(3.dp))

                            Text(
                                text = "تاريخ التسجيل: 12 مارس 2023",
                                fontSize = 13.sp,
                                color = Color(0xFF7A756D),
                                textAlign = TextAlign.End
                            )
                            Spacer(modifier = Modifier.height(5.dp))

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.End
                            ) {
                                Text(
                                    text = "موقع المزرعة: $farmLocation",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = OasisPrimary
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(
                                    imageVector = Icons.Default.LocationOn,
                                    contentDescription = null,
                                    tint = OasisPrimary,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // STATS CARDS: إجمالي النخيل & مساحة الأرض
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        // LEFT CARD: إجمالي النخيل
                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .shadow(elevation = 2.5.dp, shape = RoundedCornerShape(20.dp))
                                .clip(RoundedCornerShape(20.dp))
                                .testTag("card_total_palms"),
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            border = BorderStroke(1.dp, Color(0xFFE8E0D2))
                        ) {
                            Box(modifier = Modifier.fillMaxWidth()) {
                                CornerRibbonAccent(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .align(Alignment.TopStart),
                                    color = OasisPrimary
                                )

                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 12.dp, vertical = 14.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    // Palm tree icon
                                    Image(
                                        painter = painterResource(id = R.drawable.waha_logo),
                                        contentDescription = null,
                                        modifier = Modifier.size(34.dp),
                                        contentScale = androidx.compose.ui.layout.ContentScale.Fit
                                    )

                                    Spacer(modifier = Modifier.height(6.dp))

                                    Text(
                                        text = "إجمالي النخيل:",
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = OasisPrimary,
                                        textAlign = TextAlign.Center
                                    )

                                    Text(
                                        text = "$totalPalms نخلة",
                                        fontSize = 21.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = OasisPrimary,
                                        textAlign = TextAlign.Center
                                    )

                                    Spacer(modifier = Modifier.height(4.dp))

                                    Text(
                                        text = "نخيل منتج: $productivePalms نخلة",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = Color(0xFF555555),
                                        textAlign = TextAlign.Center
                                    )

                                    Text(
                                        text = "نخيل حديث: $youngPalms نخلة",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = Color(0xFF555555),
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }

                        // RIGHT CARD: مساحة الأرض
                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .shadow(elevation = 2.5.dp, shape = RoundedCornerShape(20.dp))
                                .clip(RoundedCornerShape(20.dp))
                                .testTag("card_land_area"),
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            border = BorderStroke(1.dp, Color(0xFFE8E0D2))
                        ) {
                            Box(modifier = Modifier.fillMaxWidth()) {
                                CornerRibbonAccent(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .align(Alignment.TopStart),
                                    color = OasisPrimary
                                )

                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 12.dp, vertical = 14.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    // Land / Agricultural field icon
                                    Icon(
                                        painter = painterResource(id = R.drawable.ic_farm_land),
                                        contentDescription = null,
                                        tint = OasisPrimary,
                                        modifier = Modifier.size(34.dp)
                                    )

                                    Spacer(modifier = Modifier.height(6.dp))

                                    Text(
                                        text = "مساحة الأرض:",
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = OasisPrimary,
                                        textAlign = TextAlign.Center
                                    )

                                    Text(
                                        text = "${totalAreaHectare.toInt()} هكتار",
                                        fontSize = 21.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = OasisPrimary,
                                        textAlign = TextAlign.Center
                                    )

                                    Spacer(modifier = Modifier.height(4.dp))

                                    Text(
                                        text = "أرض مزروعة: $cultivatedAreaHectare هكتار",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = Color(0xFF555555),
                                        textAlign = TextAlign.Center
                                    )

                                    Text(
                                        text = "أرض بور: $fallowAreaHectare هكتار",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = Color(0xFF555555),
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // SECTION: أصناف التمور المزروعة
                Text(
                    text = "أصناف التمور المزروعة",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = OasisPrimary,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = "8 أصناف • الكمية موضحة بالعدد",
                    fontSize = 13.5.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF6B665E),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(10.dp))

                // 8 Cultivated Date Varieties List Card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(elevation = 2.5.dp, shape = RoundedCornerShape(20.dp))
                        .clip(RoundedCornerShape(20.dp))
                        .testTag("card_date_varieties_list"),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFE8E0D2))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 6.dp)
                    ) {
                        varietiesList.forEachIndexed { index, pair ->
                            val (varietyName, count) = pair
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                // Count (Left side)
                                Text(
                                    text = "$count نخلة",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = OasisPrimary
                                )

                                // Variety Name with Palm Icon (Right side)
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.End
                                ) {
                                    Text(
                                        text = varietyName,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = Color(0xFF222222)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Image(
                                        painter = painterResource(id = R.drawable.waha_logo),
                                        contentDescription = null,
                                        modifier = Modifier.size(20.dp),
                                        contentScale = androidx.compose.ui.layout.ContentScale.Fit
                                    )
                                }
                            }

                            if (index < varietiesList.size - 1) {
                                HorizontalDivider(
                                    color = Color(0xFFF0EBE3),
                                    thickness = 1.dp
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // SECTION: بيانات الموسم والري
                Text(
                    text = "بيانات الموسم والري",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = OasisPrimary,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(10.dp))

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(elevation = 2.5.dp, shape = RoundedCornerShape(20.dp))
                        .clip(RoundedCornerShape(20.dp))
                        .testTag("card_season_irrigation"),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFE8E0D2))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Row 1: Harvest season status & date pill badge
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            // Dark green date pill badge
                            Surface(
                                color = OasisPrimary,
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = "سبتمبر - أكتوبر 2024",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }

                            // Right: Checkmark & status
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.End
                            ) {
                                Text(
                                    text = "موسم الحصاد: على وشك",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF222222)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(
                                    imageVector = Icons.Outlined.CheckCircle,
                                    contentDescription = null,
                                    tint = OasisPrimary,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }

                        HorizontalDivider(
                            color = Color(0xFFF0EBE3),
                            thickness = 1.dp
                        )

                        // Row 2: Irrigation system & efficiency
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.End
                        ) {
                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = "نظام الري: بالتنقيط",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF222222)
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "كفاءة الري: 92% • يعمل بكفاءة جيدة",
                                    fontSize = 13.sp,
                                    color = Color(0xFF666666)
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(
                                imageVector = Icons.Outlined.WaterDrop,
                                contentDescription = null,
                                tint = OasisPrimary,
                                modifier = Modifier.size(22.dp)
                            )
                        }

                        HorizontalDivider(
                            color = Color(0xFFF0EBE3),
                            thickness = 1.dp
                        )

                        // Row 3: Last harvest date
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.End
                        ) {
                            Text(
                                text = "آخر حصاد: 15 أكتوبر 2024",
                                fontSize = 14.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF333333)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(
                                imageVector = Icons.Outlined.CalendarMonth,
                                contentDescription = null,
                                tint = OasisPrimary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // ACTION BUTTON: تعديل البيانات
                Button(
                    onClick = { showEditDialog = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .shadow(elevation = 2.dp, shape = RoundedCornerShape(16.dp))
                        .testTag("btn_edit_farm_data"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = OasisPrimary)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Edit,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "تعديل البيانات",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // QUICK SHORTCUTS ROW: الوصول للخدمات الزراعية الأخرى
                Text(
                    text = "أدوات وخدمات المزارع",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = OasisPrimary,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // السجل المالي
                    FarmerQuickNavChip(
                        title = "السجل المالي",
                        icon = R.drawable.ic_farmer_ledger,
                        modifier = Modifier.weight(1f),
                        onClick = { onNavigate(AppScreen.FARMER_FINANCIALS) }
                    )

                    // الحاسبة الذكية
                    FarmerQuickNavChip(
                        title = "الحاسبة الذكية",
                        icon = R.drawable.ic_farmer_calculator,
                        modifier = Modifier.weight(1f),
                        onClick = { onNavigate(AppScreen.SMART_CALCULATOR) }
                    )

                    // تنبيهات الطقس
                    FarmerQuickNavChip(
                        title = "تنبيهات الطقس",
                        icon = R.drawable.ic_farmer_weather_bell,
                        modifier = Modifier.weight(1f),
                        onClick = { onNavigate(AppScreen.WEATHER_ALERTS) }
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }

    // Interactive Edit Data Dialog
    if (showEditDialog) {
        var tempName by remember { mutableStateOf(farmerName) }
        var tempLocation by remember { mutableStateOf(farmLocation) }
        var tempTotalPalms by remember { mutableStateOf(totalPalms.toString()) }
        var tempProductivePalms by remember { mutableStateOf(productivePalms.toString()) }

        AlertDialog(
            onDismissRequest = { showEditDialog = false },
            title = {
                Text(
                    text = "تعديل بيانات الملف الزراعي",
                    fontWeight = FontWeight.Bold,
                    color = OasisPrimary,
                    fontSize = 19.sp,
                    textAlign = TextAlign.End,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedTextField(
                        value = tempName,
                        onValueChange = { tempName = it },
                        label = { Text("اسم المزارع") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = tempLocation,
                        onValueChange = { tempLocation = it },
                        label = { Text("موقع المزرعة") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = tempProductivePalms,
                            onValueChange = { tempProductivePalms = it },
                            label = { Text("النخيل المنتج") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )

                        OutlinedTextField(
                            value = tempTotalPalms,
                            onValueChange = { tempTotalPalms = it },
                            label = { Text("إجمالي النخيل") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        farmerName = tempName
                        farmLocation = tempLocation
                        tempTotalPalms.toIntOrNull()?.let { totalPalms = it }
                        tempProductivePalms.toIntOrNull()?.let { productivePalms = it }
                        youngPalms = (totalPalms - productivePalms).coerceAtLeast(0)
                        showEditDialog = false
                        Toast.makeText(context, "تم حفظ بيانات المزرعة بنجاح", Toast.LENGTH_SHORT).show()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = OasisPrimary)
                ) {
                    Text("حفظ التعديلات", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditDialog = false }) {
                    Text("إلغاء", color = OasisPrimary)
                }
            }
        )
    }
}

@Composable
private fun FarmerQuickNavChip(
    title: String,
    icon: Int,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFE4DDD0))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp, horizontal = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = icon),
                contentDescription = title,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = title,
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Bold,
                color = OasisPrimary,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun FarmerSubNavRow(
    currentScreen: AppScreen,
    onNavigate: (AppScreen) -> Unit,
    modifier: Modifier = Modifier
) {

    val items = listOf(
        AppScreen.FARMER_PROFILE to "الملف الزراعي",
        AppScreen.FARMER_FINANCIALS to "السجل المالي",
        AppScreen.SMART_CALCULATOR to "الحاسبة الذكية",
        AppScreen.WEATHER_ALERTS to "تنبيهات الطقس"
    )

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        items.forEach { (screen, label) ->
            val isSelected = currentScreen == screen
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { if (!isSelected) onNavigate(screen) },
                shape = RoundedCornerShape(12.dp),
                color = if (isSelected) OasisPrimary else Color.White,
                border = BorderStroke(1.dp, if (isSelected) OasisPrimary else Color(0xFFDCD4C7))
            ) {
                Text(
                    text = label,
                    fontSize = 11.sp,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                    color = if (isSelected) Color.White else OasisPrimary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(vertical = 8.dp, horizontal = 2.dp),
                    maxLines = 1
                )
            }
        }
    }
}

