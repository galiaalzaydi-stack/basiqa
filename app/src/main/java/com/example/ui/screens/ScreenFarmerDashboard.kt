package com.example.ui.screens

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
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
import com.example.ui.theme.*

/**
 * FARMER DASHBOARD: واجهة المزارع الرئيسية
 * The central portal for the farmer, providing clear access to all 4 farmer tools:
 * 1. الملف الزراعي (بيانات المزرعة، 150 نخلة، أصناف التمور)
 * 2. السجل المالي (الإيرادات والمصروفات وصافي الأرباح)
 * 3. الحاسبة الذكية (تقدير تكاليف الإنتاج والري)
 * 4. تنبيهات الطقس (الأرصاد الزراعية لواحات الجفرة)
 */
@Composable
fun ScreenFarmerDashboard(
    onNavigate: (AppScreen) -> Unit,
    onBack: () -> Unit,
    onOpenAllScreensGrid: () -> Unit
) {
    val context = LocalContext.current

    Scaffold(
        containerColor = OasisBackground,
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Back Button (Returns to Role Selection)
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.9f))
                        .testTag("farmer_dash_back_btn")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "العودة لاختيار الدور",
                        tint = OasisPrimary,
                        modifier = Modifier.size(22.dp)
                    )
                }

                // Centered Screen Title: واجهة المزارع with Waha logo
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.waha_logo),
                        contentDescription = "شعار باسقة",
                        modifier = Modifier
                            .height(36.dp)
                            .aspectRatio(1f / 1.2f, matchHeightConstraintsFirst = true),
                        contentScale = androidx.compose.ui.layout.ContentScale.Fit
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "واجهة المزارع",
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        color = OasisPrimary
                    )
                }

                // All Screens Grid
                IconButton(
                    onClick = onOpenAllScreensGrid,
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.9f))
                        .testTag("farmer_dash_grid_btn")
                ) {
                    Icon(
                        imageVector = Icons.Default.GridView,
                        contentDescription = "استعراض الشاشات",
                        tint = OasisPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(OasisBackground)
        ) {
            // Corner Palm Fronds Watermarks
            CornerPalmFronds(
                modifier = Modifier
                    .size(220.dp)
                    .align(Alignment.TopStart),
                isTopLeft = true
            )
            CornerPalmFronds(
                modifier = Modifier
                    .size(220.dp)
                    .align(Alignment.BottomEnd),
                isTopLeft = false
            )

            // Scrollable Content
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // 1. Farmer Identity & Farm Summary Card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(2.dp, RoundedCornerShape(20.dp))
                        .clip(RoundedCornerShape(20.dp))
                        .testTag("farmer_info_card"),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.2.dp, OasisPrimary)
                ) {
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Farmer Avatar Photo
                            Box(
                                modifier = Modifier
                                    .size(64.dp)
                                    .clip(CircleShape)
                                    .border(2.dp, OasisPrimary, CircleShape)
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.img_farmer_avatar),
                                    contentDescription = "صورة المزارع",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }

                            Spacer(modifier = Modifier.width(14.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = "المزارع أحمد محمد",
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = OasisPrimary
                                    )

                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = Color(0xFFE2EDE2)
                                    ) {
                                        Text(
                                            text = "FM-12487",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = OasisPrimary,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(3.dp))

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.LocationOn,
                                        contentDescription = null,
                                        tint = OasisPrimary,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "واحة الجفرة (هون) • مزارع النخيل",
                                        fontSize = 12.5.sp,
                                        color = OasisTextSecondary
                                    )
                                }

                                Spacer(modifier = Modifier.height(4.dp))

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = Color(0xFFEBF4EA)
                                    ) {
                                        Text(
                                            text = "🌴 موسم الجني 2024: قيد النشاط",
                                            fontSize = 11.5.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = OasisPrimary,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // 2. Quick At-a-Glance Highlights (4 stats)
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        QuickStatCard(
                            label = "إجمالي النخيل",
                            value = "150 نخلة",
                            subText = "132 منتجة",
                            icon = Icons.Default.Park,
                            modifier = Modifier.weight(1f)
                        )
                        QuickStatCard(
                            label = "مساحة المزرعة",
                            value = "5.0 هكتار",
                            subText = "4.2 مزروعة",
                            icon = Icons.Default.Landscape,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        QuickStatCard(
                            label = "صافي الأرباح",
                            value = "+24,500 د.ل",
                            subText = "موسم 2024",
                            icon = Icons.Default.TrendingUp,
                            modifier = Modifier.weight(1f),
                            valueColor = Color(0xFF1E6F3D)
                        )
                        QuickStatCard(
                            label = "طقس الجفرة",
                            value = "32°C",
                            subText = "مشمس ومستقر",
                            icon = Icons.Default.WbSunny,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // Section Header: خدمات وأقسام المزارع
                Text(
                    text = "أقسام وخدمات المزارع",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = OasisPrimary,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Right
                )

                Spacer(modifier = Modifier.height(10.dp))

                // 3. The 4 Core Farmer Portal Cards
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Card 1: الملف الزراعي
                    FarmerServiceCard(
                        title = "الملف الزراعي",
                        subtitle = "بيانات المزرعة والمحاصيل",
                        description = "متابعة تعداد 150 نخلة، توزيع الأصناف الـ 8 (الدقلة، الصعيدي، المجهول...)، ونظام الري بالتنقيط.",
                        icon = Icons.Default.Agriculture,
                        badgeText = "شاشة 2",
                        testTag = "farmer_menu_profile",
                        onClick = { onNavigate(AppScreen.FARMER_PROFILE) }
                    )

                    // Card 2: السجل المالي
                    FarmerServiceCard(
                        title = "السجل المالي",
                        subtitle = "الإيرادات والمصروفات والأرباح",
                        description = "سجل مبيعات التمور (+32,800 د.ل)، مصروفات الأسمدة والعمالة والري، وحساب صافي الأرباح.",
                        icon = Icons.Default.AccountBalanceWallet,
                        badgeText = "شاشة 3",
                        testTag = "farmer_menu_financials",
                        onClick = { onNavigate(AppScreen.FARMER_FINANCIALS) }
                    )

                    // Card 3: الحاسبة الذكية
                    FarmerServiceCard(
                        title = "الحاسبة الذكية",
                        subtitle = "تقدير التكاليف وهوامش الأرباح",
                        description = "حساب تكاليف الري، التسميد، العمالة، والتعبئة بالهكتار، وتوقع العوائد الإجمالية للمحصول.",
                        icon = Icons.Default.Calculate,
                        badgeText = "شاشة 4",
                        testTag = "farmer_menu_calculator",
                        onClick = { onNavigate(AppScreen.SMART_CALCULATOR) }
                    )

                    // Card 4: تنبيهات الطقس
                    FarmerServiceCard(
                        title = "تنبيهات الطقس والمناخ",
                        subtitle = "الأرصاد الزراعية لواحات الجفرة",
                        description = "درجات الحرارة، سرعة الرياح، نسبة الرطوبة، تنبيهات موجات الحر، وإرشادات الري الميدانية.",
                        icon = Icons.Default.WbSunny,
                        badgeText = "شاشة 5",
                        testTag = "farmer_menu_weather",
                        onClick = { onNavigate(AppScreen.WEATHER_ALERTS) }
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Bottom Banner: زر زيارة سوق المستهلك
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { onNavigate(AppScreen.CONSUMER_MARKET) },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF1ECE3)),
                    border = BorderStroke(1.dp, Color(0xFFD3C8B7))
                ) {
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.ShoppingCart,
                                    contentDescription = null,
                                    tint = OasisPrimary,
                                    modifier = Modifier.size(24.dp)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text(
                                        text = "استعراض سوق المستهلك",
                                        fontSize = 14.5.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = OasisPrimary
                                    )
                                    Text(
                                        text = "شاهد كيف تظهر تمور الجفرة للمشترين والمستهلكين",
                                        fontSize = 11.5.sp,
                                        color = OasisTextSecondary
                                    )
                                }
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                tint = OasisPrimary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))
            }
        }
    }
}

/**
 * Quick Metric Stat Card
 */
@Composable
private fun QuickStatCard(
    label: String,
    value: String,
    subText: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    valueColor: Color = OasisPrimary
) {
    Card(
        modifier = modifier
            .shadow(1.dp, RoundedCornerShape(14.dp)),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFE2D8C7))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = label,
                    fontSize = 11.5.sp,
                    color = OasisTextSecondary,
                    fontWeight = FontWeight.Medium
                )
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = OasisPrimary.copy(alpha = 0.7f),
                    modifier = Modifier.size(16.dp)
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = valueColor
            )
            Text(
                text = subText,
                fontSize = 10.5.sp,
                color = OasisTextSecondary
            )
        }
    }
}

/**
 * Service portal card for the 4 main farmer screens
 */
@Composable
private fun FarmerServiceCard(
    title: String,
    subtitle: String,
    description: String,
    icon: ImageVector,
    badgeText: String,
    testTag: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(1.5.dp, RoundedCornerShape(18.dp))
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.2.dp, OasisPrimary)
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Icon in circle
                Surface(
                    modifier = Modifier.size(50.dp),
                    shape = CircleShape,
                    color = Color(0xFFEAF2E9),
                    border = BorderStroke(1.dp, Color(0xFFBFD7BF))
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = icon,
                            contentDescription = title,
                            tint = OasisPrimary,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(14.dp))

                // Title, Subtitle, Description
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = title,
                            fontSize = 16.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = OasisPrimary
                        )

                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = Color(0xFFF1ECE3)
                        ) {
                            Text(
                                text = badgeText,
                                fontSize = 10.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = OasisPrimary,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(2.dp))

                    Text(
                        text = subtitle,
                        fontSize = 12.5.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF5A7258)
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = description,
                        fontSize = 11.5.sp,
                        color = OasisTextSecondary,
                        lineHeight = 16.sp
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                // Chevron icon
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = "فتح",
                    tint = OasisPrimary,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}
