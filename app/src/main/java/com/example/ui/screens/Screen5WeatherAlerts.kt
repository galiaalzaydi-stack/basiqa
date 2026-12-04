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
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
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
 * SCREEN 5: Weather Alerts (تنبيهات الطقس - الجفرة والواحات)
 * Master brand design matching the Waha visual system:
 * - Master Palm Tree Silhouette Logo
 * - Title: تنبيهات الطقس - الجفرة والواحات
 * - Subtitle: تحذيرات وتنبؤات زراعية يومية للمزارعين
 * - Sub-nav chips
 * - 3 Metric Cards with Top-Left Dark Green Ribbon (الحرارة، الرطوبة، سرعة الرياح)
 * - Region selection pills
 * - Agricultural Warning Card with highlight badge
 * - 5-Day Forecast Card
 * - Action Button: "+ تفعيل التنبيهات الفورية للمزرعة"
 */
@Composable
fun Screen5WeatherAlerts(
    onNavigate: (AppScreen) -> Unit,
    onBack: () -> Unit,
    onOpenAllScreensGrid: () -> Unit
) {
    val context = LocalContext.current
    var selectedRegion by remember { mutableStateOf("الجفرة") }
    var alertsEnabled by remember { mutableStateOf(true) }

    val forecastList = listOf(
        Triple("الأربعاء", "27° C", "مشمس • ري عادي"),
        Triple("الخميس", "40° C", "موجة حارة • ري مبكر ⚠️"),
        Triple("الجمعة", "31° C", "معتدل • رياح خفيفة"),
        Triple("السبت", "29° C", "مشمس ومستقر"),
        Triple("الأحد", "30° C", "طقس واحات مثالي")
    )

    Scaffold(
        containerColor = OasisBackground
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(OasisBackground)
        ) {
            // Subtle corner palm fronds watermarks
            CornerPalmFronds(
                modifier = Modifier
                    .size(240.dp)
                    .align(Alignment.TopStart),
                isTopLeft = true
            )
            CornerPalmFronds(
                modifier = Modifier
                    .size(240.dp)
                    .align(Alignment.BottomEnd),
                isTopLeft = false
            )

            // Top Quick Navigation Bar (Back & Grid Switcher)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.75f))
                        .testTag("weather_back_btn")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "رجوع",
                        tint = OasisPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }

                IconButton(
                    onClick = onOpenAllScreensGrid,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.75f))
                        .testTag("weather_grid_btn")
                ) {
                    Icon(
                        imageVector = Icons.Default.GridView,
                        contentDescription = "استعراض الشاشات",
                        tint = OasisPrimary,
                        modifier = Modifier.size(18.dp)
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
                    .padding(horizontal = 18.dp, vertical = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(4.dp))

                // Official Waha Logo
                Image(
                    painter = painterResource(id = R.drawable.waha_logo),
                    contentDescription = "شعار باسقة",
                    modifier = Modifier
                        .height(40.dp)
                        .aspectRatio(1f / 1.2f, matchHeightConstraintsFirst = true)
                        .testTag("weather_palm_logo"),
                    contentScale = androidx.compose.ui.layout.ContentScale.Fit
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Screen Title
                Text(
                    text = "تنبيهات الطقس - الجفرة والواحات",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = OasisPrimary,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(3.dp))

                // Subtitle
                Text(
                    text = "تحذيرات وتنبؤات زراعية يومية للمزارعين",
                    fontSize = 14.5.sp,
                    fontWeight = FontWeight.Medium,
                    color = OasisPrimary.copy(alpha = 0.85f),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Farmer Path Navigation Chips
                FarmerSubNavRow(
                    currentScreen = AppScreen.WEATHER_ALERTS,
                    onNavigate = onNavigate
                )

                Spacer(modifier = Modifier.height(16.dp))

                // 3 WEATHER METRIC CARDS
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Card 1: درجة الحرارة
                        WeatherMetricCard(
                            title = "درجة الحرارة",
                            value = "28° C",
                            subtitle = "مشمس ومعتدل",
                            icon = {
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFFFEF3C7)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.WbSunny,
                                        contentDescription = null,
                                        tint = Color(0xFFD97706),
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            },
                            modifier = Modifier.weight(1f),
                            testTag = "card_weather_temp"
                        )

                        // Card 2: الرطوبة النسبية
                        WeatherMetricCard(
                            title = "الرطوبة النسبية",
                            value = "35%",
                            subtitle = "جفاف صحراوي",
                            icon = {
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFFE1F5FE)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.WaterDrop,
                                        contentDescription = null,
                                        tint = Color(0xFF0288D1),
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            },
                            modifier = Modifier.weight(1f),
                            testTag = "card_weather_humidity"
                        )

                        // Card 3: سرعة الرياح
                        WeatherMetricCard(
                            title = "سرعة الرياح",
                            value = "12 كم/س",
                            subtitle = "شمالية هادئة",
                            icon = {
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFFE2F0E0)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Air,
                                        contentDescription = null,
                                        tint = Color(0xFF2E7D32),
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            },
                            modifier = Modifier.weight(1f),
                            testTag = "card_weather_wind"
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // REGION PILLS ROW
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        listOf("الجفرة", "هون", "سوكنة", "الودان").forEach { regionName ->
                            val isSelected = selectedRegion == regionName
                            Surface(
                                onClick = { selectedRegion = regionName },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(36.dp)
                                    .clip(RoundedCornerShape(12.dp)),
                                shape = RoundedCornerShape(12.dp),
                                color = if (isSelected) OasisPrimary else Color.White,
                                border = if (isSelected) null else BorderStroke(1.2.dp, OasisPrimary)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(horizontal = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.Center
                                ) {
                                    if (isSelected) {
                                        Icon(
                                            imageVector = Icons.Default.CheckCircle,
                                            contentDescription = null,
                                            tint = Color.White,
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Spacer(modifier = Modifier.width(3.dp))
                                    }
                                    Text(
                                        text = regionName,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isSelected) Color.White else OasisPrimary,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // AGRICULTURAL WARNING BANNER CARD
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(elevation = 2.5.dp, shape = RoundedCornerShape(22.dp))
                        .clip(RoundedCornerShape(22.dp))
                        .testTag("card_agri_warning"),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        // Ribbon accent in dark green
                        CornerRibbonAccent(
                            modifier = Modifier
                                .size(28.dp)
                                .align(Alignment.TopStart)
                        )

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = Color(0xFFFDECE8),
                                    border = BorderStroke(1.dp, Color(0xFFC62828))
                                ) {
                                    Text(
                                        text = "تحذير مناخي عاجل",
                                        color = Color(0xFFC62828),
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }

                                Text(
                                    text = "تنبيه زراعي: موجة حرارة",
                                    fontSize = 16.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = OasisPrimary
                                )
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = "يوم الخميس القادم من المتوقع وصول درجات الحرارة إلى 40° مئوية في واحة $selectedRegion. يُنصح بتبكير دورات ري النخيل فجراً وتجنب رش الأسمدة والمبيدات في أوقات الظهيرة حفاظاً على نمو ثمار البلح.",
                                fontSize = 14.sp,
                                color = OasisPrimary.copy(alpha = 0.9f),
                                lineHeight = 21.sp,
                                textAlign = TextAlign.Right
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // 5-DAY FORECAST CARD
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(elevation = 2.5.dp, shape = RoundedCornerShape(22.dp))
                        .clip(RoundedCornerShape(22.dp))
                        .testTag("card_5day_forecast"),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        CornerRibbonAccent(
                            modifier = Modifier
                                .size(28.dp)
                                .align(Alignment.TopStart)
                        )

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp)
                        ) {
                            Text(
                                text = "توقعات الـ 5 أيام القادمة",
                                fontSize = 17.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = OasisPrimary,
                                modifier = Modifier.fillMaxWidth(),
                                textAlign = TextAlign.Right
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            forecastList.forEachIndexed { index, (day, temp, note) ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            // Left: Temperature
                                            Text(
                                                text = temp,
                                                fontSize = 16.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = if (temp.contains("40")) Color(0xFFC62828) else OasisPrimary
                                            )

                                            // Center note
                                            Text(
                                                text = note,
                                                fontSize = 12.5.sp,
                                                color = OasisPrimary.copy(alpha = 0.8f)
                                            )

                                            // Right: Day Name
                                            Text(
                                                text = day,
                                                fontSize = 15.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = OasisPrimary
                                            )
                                        }
                                    }
                                }

                                if (index < forecastList.lastIndex) {
                                    HorizontalDivider(
                                        color = Color(0xFFF0EBE1),
                                        thickness = 1.dp
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // BOTTOM ACTION BUTTON
                Button(
                    onClick = {
                        alertsEnabled = !alertsEnabled
                        val msg = if (alertsEnabled) {
                            "تم تفعيل تنبيهات الطقس والري لمنطقة $selectedRegion بنجاح!"
                        } else {
                            "تم إيقاف التنبيهات المؤقتة"
                        }
                        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .shadow(elevation = 2.dp, shape = RoundedCornerShape(16.dp))
                        .testTag("btn_toggle_weather_alerts"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = OasisPrimary)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = if (alertsEnabled) "التنبيهات الفورية مفعّلة 🔔" else "تفعيل التنبيهات الفورية 🔕",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.Default.NotificationsActive,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}

/**
 * Metric summary card with top-left dark green corner ribbon
 */
@Composable
private fun WeatherMetricCard(
    title: String,
    value: String,
    subtitle: String,
    icon: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String
) {
    Card(
        modifier = modifier
            .height(148.dp)
            .shadow(elevation = 2.dp, shape = RoundedCornerShape(20.dp))
            .clip(RoundedCornerShape(20.dp))
            .testTag(testTag),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            CornerRibbonAccent(
                modifier = Modifier
                    .size(28.dp)
                    .align(Alignment.TopStart)
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 6.dp, vertical = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Box(modifier = Modifier.size(32.dp), contentAlignment = Alignment.Center) {
                    icon()
                }

                Text(
                    text = title,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = OasisPrimary,
                    textAlign = TextAlign.Center,
                    maxLines = 1
                )

                Text(
                    text = value,
                    fontSize = 17.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = OasisPrimary,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = subtitle,
                    fontSize = 9.5.sp,
                    fontWeight = FontWeight.Normal,
                    color = OasisPrimary.copy(alpha = 0.8f),
                    textAlign = TextAlign.Center,
                    lineHeight = 12.sp,
                    maxLines = 2
                )
            }
        }
    }
}
