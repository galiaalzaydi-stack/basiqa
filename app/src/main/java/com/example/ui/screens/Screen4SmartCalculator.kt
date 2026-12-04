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
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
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
 * SCREEN 4: Smart Calculator (الحاسبة الذكية)
 * Fully styled according to the Waha brand guidelines:
 * - Master Palm Tree Silhouette Logo
 * - Title: الحاسبة الذكية - حساب احتياجات الري والإنتاج
 * - Subtitle: تقدير المحصول، مياه الري، والتسميد لواحة الجفرة
 * - Sub-nav chips (لوحة المتابعة، السجل المالي، الحاسبة الذكية، تنبيهات الطقس)
 * - 3 Metric Cards with Top-Left Dark Green Ribbon (العائد المتوقع، مياه الري، التسميد)
 * - Region selection pills (الودان، سوكنة، هون، الجفرة)
 * - Calculation parameters card (عدد النخيل، معدل الإنتاج، صنف التمور)
 * - Action Button: "+ حفظ الحساب ومشاركته"
 */
@Composable
fun Screen4SmartCalculator(
    onNavigate: (AppScreen) -> Unit,
    onBack: () -> Unit,
    onOpenAllScreensGrid: () -> Unit
) {
    val context = LocalContext.current
    var palmCount by remember { mutableIntStateOf(50) }
    var avgKgPerPalm by remember { mutableIntStateOf(25) }
    var selectedVariety by remember { mutableStateOf("دقلة نور فاخرة") }
    var selectedRegion by remember { mutableStateOf("الجفرة") }

    val varieties = listOf(
        "دقلة نور فاخرة" to 12.0,
        "صقعي واحات" to 14.0,
        "خضري الجفرة" to 13.0,
        "مجهول ليبي" to 25.0
    )

    val currentPrice = varieties.find { it.first == selectedVariety }?.second ?: 12.0
    val totalProductionKg = palmCount * avgKgPerPalm
    val totalRevenueDinar = totalProductionKg * currentPrice
    val dailyWaterLiters = palmCount * 95 // 95 Liters/day per palm in desert summer
    val organicFertilizerKg = palmCount * 3 // 3 kg organic per tree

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
                        .testTag("calculator_back_btn")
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
                        .testTag("calculator_grid_btn")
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
                        .testTag("calculator_palm_logo"),
                    contentScale = androidx.compose.ui.layout.ContentScale.Fit
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Screen Title
                Text(
                    text = "الحاسبة الذكية - حساب احتياجات الري والإنتاج",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = OasisPrimary,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(3.dp))

                // Subtitle
                Text(
                    text = "تقدير المحصول، مياه الري، والتسميد لواحة الجفرة",
                    fontSize = 14.5.sp,
                    fontWeight = FontWeight.Medium,
                    color = OasisPrimary.copy(alpha = 0.85f),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Farmer Path Navigation Chips
                FarmerSubNavRow(
                    currentScreen = AppScreen.SMART_CALCULATOR,
                    onNavigate = onNavigate
                )

                Spacer(modifier = Modifier.height(16.dp))

                // 3 METRIC CARDS ROW (Exact Waha layout with top-left ribbons)
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Card 1: العائد المتوقع
                        CalculatorMetricCard(
                            title = "العائد المتوقع",
                            value = "${"%,d".format(totalRevenueDinar.toInt())} د.ل",
                            subtitle = "${"%,d".format(totalProductionKg)} كغ محصول",
                            icon = {
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFFE2F0E0)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.AttachMoney,
                                        contentDescription = null,
                                        tint = Color(0xFF2E7D32),
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            },
                            modifier = Modifier.weight(1f),
                            testTag = "card_calc_revenue"
                        )

                        // Card 2: مياه الري
                        CalculatorMetricCard(
                            title = "مياه الري",
                            value = "${"%,d".format(dailyWaterLiters)} ل/يوم",
                            subtitle = "دورة تنقيط صيفية",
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
                            testTag = "card_calc_water"
                        )

                        // Card 3: سماد عضوي
                        CalculatorMetricCard(
                            title = "سماد عضوي",
                            value = "${organicFertilizerKg} كغ",
                            subtitle = "3 كغ لكل نخلة",
                            icon = {
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFFFDECE8)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Eco,
                                        contentDescription = null,
                                        tint = Color(0xFFC67D3B),
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            },
                            modifier = Modifier.weight(1f),
                            testTag = "card_calc_fertilizer"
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

                // MAIN CALCULATOR INPUTS CARD (White with corner ribbon accent)
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(elevation = 2.5.dp, shape = RoundedCornerShape(22.dp))
                        .clip(RoundedCornerShape(22.dp))
                        .testTag("calculator_inputs_card"),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        // Corner ribbon accent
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
                                text = "بيانات المزرعة والإنتاج",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = OasisPrimary,
                                modifier = Modifier.fillMaxWidth(),
                                textAlign = TextAlign.Right
                            )

                            Spacer(modifier = Modifier.height(14.dp))

                            // صنف التمور
                            Text(
                                text = "صنف التمور الرئيسي",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = OasisPrimary,
                                modifier = Modifier.fillMaxWidth(),
                                textAlign = TextAlign.Right
                            )
                            Spacer(modifier = Modifier.height(6.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                varieties.take(2).forEach { (varietyName, price) ->
                                    val isChosen = selectedVariety == varietyName
                                    Surface(
                                        onClick = { selectedVariety = varietyName },
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(44.dp),
                                        shape = RoundedCornerShape(12.dp),
                                        color = if (isChosen) OasisPrimary else Color(0xFFF9F7F3),
                                        border = BorderStroke(1.2.dp, OasisPrimary)
                                    ) {
                                        Box(
                                            modifier = Modifier.fillMaxSize(),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = "$varietyName\n(${price.toInt()} د.ل/كغ)",
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = if (isChosen) Color.White else OasisPrimary,
                                                textAlign = TextAlign.Center,
                                                lineHeight = 14.sp
                                            )
                                        }
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(6.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                varieties.drop(2).forEach { (varietyName, price) ->
                                    val isChosen = selectedVariety == varietyName
                                    Surface(
                                        onClick = { selectedVariety = varietyName },
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(44.dp),
                                        shape = RoundedCornerShape(12.dp),
                                        color = if (isChosen) OasisPrimary else Color(0xFFF9F7F3),
                                        border = BorderStroke(1.2.dp, OasisPrimary)
                                    ) {
                                        Box(
                                            modifier = Modifier.fillMaxSize(),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = "$varietyName\n(${price.toInt()} د.ل/كغ)",
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = if (isChosen) Color.White else OasisPrimary,
                                                textAlign = TextAlign.Center,
                                                lineHeight = 14.sp
                                            )
                                        }
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            // Stepper 1: عدد النخيل
                            StepperInputRow(
                                label = "عدد النخيل بالمزرعة",
                                valueText = "$palmCount نخلة",
                                onMinus = { if (palmCount > 5) palmCount -= 5 },
                                onPlus = { palmCount += 5 }
                            )

                            Spacer(modifier = Modifier.height(14.dp))

                            // Stepper 2: متوسط الإنتاج
                            StepperInputRow(
                                label = "متوسط إنتاج النخلة",
                                valueText = "$avgKgPerPalm كغ / نخلة",
                                onMinus = { if (avgKgPerPalm > 5) avgKgPerPalm -= 5 },
                                onPlus = { avgKgPerPalm += 5 }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // BOTTOM ACTION BUTTON
                Button(
                    onClick = {
                        Toast.makeText(
                            context,
                            "تم حفظ تقديرات المحصول (${"%,d".format(totalProductionKg)} كغ) بنجاح!",
                            Toast.LENGTH_LONG
                        ).show()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .shadow(elevation = 2.dp, shape = RoundedCornerShape(16.dp))
                        .testTag("btn_save_calc_report"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = OasisPrimary)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "حفظ التقرير ومشاركته",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.Default.Share,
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
 * Stepper row for input values
 */
@Composable
private fun StepperInputRow(
    label: String,
    valueText: String,
    onMinus: () -> Unit,
    onPlus: () -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = label,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = OasisPrimary,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Right
        )
        Spacer(modifier = Modifier.height(6.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFF9F7F3), RoundedCornerShape(14.dp))
                .border(BorderStroke(1.dp, OasisPrimary.copy(alpha = 0.3f)), RoundedCornerShape(14.dp))
                .padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(
                onClick = onMinus,
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(Color.White)
            ) {
                Icon(Icons.Default.Remove, contentDescription = "تقليل", tint = OasisPrimary)
            }

            Text(
                text = valueText,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = OasisPrimary,
                textAlign = TextAlign.Center
            )

            IconButton(
                onClick = onPlus,
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(OasisPrimary)
            ) {
                Icon(Icons.Default.Add, contentDescription = "زيادة", tint = Color.White)
            }
        }
    }
}

/**
 * Metric summary card with top-left dark green corner ribbon
 */
@Composable
private fun CalculatorMetricCard(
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
                    fontSize = 16.5.sp,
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
