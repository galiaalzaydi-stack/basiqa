package com.example.ui.screens

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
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

data class FinancialTx(
    val id: String,
    val title: String,
    val typeLabel: String,
    val dateLabel: String,
    val amountFormatted: String,
    val isIncome: Boolean,
    val iconRes: Int
)

/**
 * SCREEN 3: Financial Records (السجل المالي - تتبع المصروفات والإيرادات)
 * Exact 100% replica of the user's reference mockup:
 * - Top Palm Tree Master Logo
 * - Main Title: "السجل المالي - تتبع المصروفات والإيرادات"
 * - Subtitle: "تحليل شهري وإدارة العمليات المالية"
 * - 3 Metric Cards with Top-Left Dark Green Ribbon:
 *     1. إجمالي الإيرادات (12,450 د.ل - زادت 8% من الشهر الماضي)
 *     2. إجمالي المصروفات (7,820 د.ل - انخفضت 3% من الشهر الماضي)
 *     3. صافي الربح (4,630 د.ل - هامش ربح 37%)
 * - 6-Month Profit Line Chart: "الربح الشهري - آخر 6 شهور" (11-point line curve from يناير to يونيو)
 * - Recent Transactions: "سجل المعاملات الأخيرة"
 *     - Row 1: [منطقة: الجفرة ⬆] [شهر: يونيو 2024 🗂]
 *     - Row 2: [المنطقة] [الودان] [سوكنة] [هون] [الجفرة ✔]
 *     - Transactions:
 *         • مبيعات تمور (+2,100 د.ل)
 *         • أسمدة (-850 د.ل)
 *         • عمالة (-1,200 د.ل)
 *         • ري (-400 د.ل)
 * - Full-width action button: "+ إضافة معاملة جديدة"
 */
@Composable
fun Screen3FarmerFinancials(
    onNavigate: (AppScreen) -> Unit,
    onBack: () -> Unit,
    onOpenAllScreensGrid: () -> Unit
) {
    val context = LocalContext.current
    var selectedRegion by remember { mutableStateOf("الجفرة") }
    val regions = listOf("المنطقة", "الودان", "سوكنة", "هون", "الجفرة")

    var showAddDialog by remember { mutableStateOf(false) }

    var transactionsList by remember {
        mutableStateOf(
            listOf(
                FinancialTx(
                    id = "1",
                    title = "مبيعات تمور",
                    typeLabel = "إيراد",
                    dateLabel = "2024/06/12",
                    amountFormatted = "+2,100 د.ل",
                    isIncome = true,
                    iconRes = R.drawable.ic_tx_dates
                ),
                FinancialTx(
                    id = "2",
                    title = "أسمدة",
                    typeLabel = "مصروف",
                    dateLabel = "2024/06/10",
                    amountFormatted = "-850 د.ل",
                    isIncome = false,
                    iconRes = R.drawable.ic_tx_fertilizer
                ),
                FinancialTx(
                    id = "3",
                    title = "عمالة",
                    typeLabel = "مصروف",
                    dateLabel = "2024/06/08",
                    amountFormatted = "-1,200 د.ل",
                    isIncome = false,
                    iconRes = R.drawable.ic_tx_labor
                ),
                FinancialTx(
                    id = "4",
                    title = "ري",
                    typeLabel = "مصروف",
                    dateLabel = "2024/06/05",
                    amountFormatted = "-400 د.ل",
                    isIncome = false,
                    iconRes = R.drawable.ic_tx_irrigation
                )
            )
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
            // Subtle corner palm fronds watermarks matching the mockup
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
                        .background(Color.White.copy(alpha = 0.85f))
                        .testTag("financials_back_btn")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "الرجوع لواجهة المزارع",
                        tint = OasisPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }

                IconButton(
                    onClick = onOpenAllScreensGrid,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.85f))
                        .testTag("financials_grid_btn")
                ) {
                    Icon(
                        imageVector = Icons.Default.GridView,
                        contentDescription = "استعراض الشاشات",
                        tint = OasisPrimary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            // Scrollable Screen Body
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .statusBarsPadding()
                    .navigationBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(6.dp))

                // Official basiqa Logo
                Image(
                    painter = painterResource(id = R.drawable.waha_logo),
                    contentDescription = "شعار باسقة",
                    modifier = Modifier
                        .height(40.dp)
                        .aspectRatio(1f / 1.2f, matchHeightConstraintsFirst = true)
                        .testTag("financials_palm_logo"),
                    contentScale = androidx.compose.ui.layout.ContentScale.Fit
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Title: السجل المالي - تتبع المصروفات والإيرادات
                Text(
                    text = "السجل المالي - تتبع المصروفات والإيرادات",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = OasisPrimary,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Subtitle: تحليل شهري وإدارة العمليات المالية
                Text(
                    text = "تحليل شهري وإدارة العمليات المالية",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = OasisPrimary.copy(alpha = 0.9f),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(18.dp))

                // 3 METRIC CARDS ROW
                // Visual LTR Order: [إجمالي الإيرادات] [إجمالي المصروفات] [صافي الربح]
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Card 1 (Left): إجمالي الإيرادات
                        FinancialSummaryCard(
                            title = "إجمالي الإيرادات",
                            value = "12,450 د.ل",
                            subtitle = "زادت 8% من الشهر الماضي",
                            icon = {
                                Box(
                                    modifier = Modifier
                                        .size(30.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFF6E9C6E)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.ArrowUpward,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            },
                            modifier = Modifier.weight(1f),
                            testTag = "card_total_income"
                        )

                        // Card 2 (Middle): إجمالي المصروفات
                        FinancialSummaryCard(
                            title = "إجمالي المصروفات",
                            value = "7,820 د.ل",
                            subtitle = "انخفضت 3% من الشهر الماضي",
                            icon = {
                                Box(
                                    modifier = Modifier
                                        .size(30.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFF944B32)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.KeyboardArrowDown,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            },
                            modifier = Modifier.weight(1f),
                            testTag = "card_total_expenses"
                        )

                        // Card 3 (Right): صافي الربح
                        FinancialSummaryCard(
                            title = "صافي الربح",
                            value = "4,630 د.ل",
                            subtitle = "هامش ربح 37%",
                            icon = {
                                Image(
                                    painter = painterResource(id = R.drawable.ic_balance_scales),
                                    contentDescription = null,
                                    modifier = Modifier.size(30.dp)
                                )
                            },
                            modifier = Modifier.weight(1f),
                            testTag = "card_net_profit"
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // MONTHLY PROFIT LINE CHART CARD ("الربح الشهري - آخر 6 شهور")
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(elevation = 2.dp, shape = RoundedCornerShape(20.dp))
                        .clip(RoundedCornerShape(20.dp))
                        .testTag("monthly_profit_chart_card"),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFE4DFD5))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "الربح الشهري - آخر 6 شهور",
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold,
                            color = OasisPrimary,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        // Custom 11-point Line Chart Canvas matching the mockup exactly
                        SixMonthsProfitCanvas(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(125.dp)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        // Month labels along X-axis: يناير, فبراير, مارس, أبريل, مايو, يونيو
                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 4.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                val months = listOf("يناير", "فبراير", "مارس", "أبريل", "مايو", "يونيو")
                                months.forEach { month ->
                                    Text(
                                        text = month,
                                        fontSize = 13.5.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = OasisPrimary,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // RECENT TRANSACTIONS SECTION
                // Section Title: سجل المعاملات الأخيرة (RTL)
                Text(
                    text = "سجل المعاملات الأخيرة",
                    fontSize = 19.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = OasisPrimary,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Right
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Filter Pill Row 1: [منطقة: الجفرة ⬆]  [شهر: يونيو 2024 🗂]
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Right pill: منطقة: الجفرة ⬆
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color.White,
                            border = BorderStroke(1.2.dp, OasisPrimary),
                            modifier = Modifier
                                .weight(1f)
                                .height(38.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(horizontal = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = "منطقة: $selectedRegion",
                                    fontSize = 13.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = OasisPrimary
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(
                                    imageVector = Icons.Default.ArrowUpward,
                                    contentDescription = null,
                                    tint = OasisPrimary,
                                    modifier = Modifier.size(15.dp)
                                )
                            }
                        }

                        // Left pill: شهر: يونيو 2024 🗂
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color.White,
                            border = BorderStroke(1.2.dp, OasisPrimary),
                            modifier = Modifier
                                .weight(1f)
                                .height(38.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(horizontal = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = "شهر: يونيو 2024",
                                    fontSize = 13.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = OasisPrimary
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(
                                    imageVector = Icons.Default.ViewAgenda,
                                    contentDescription = null,
                                    tint = OasisPrimary,
                                    modifier = Modifier.size(15.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Filter Pill Row 2: Region Pills Row (RTL)
                // In image: [المنطقة] [الودان] [سوكنة] [هون] [الجفرة ✔]
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // 1. المنطقة
                        TxRegionFilterPill(
                            title = "المنطقة",
                            isSelected = selectedRegion == "المنطقة",
                            modifier = Modifier.weight(1.05f),
                            onClick = { selectedRegion = "المنطقة" }
                        )
                        // 2. الودان
                        TxRegionFilterPill(
                            title = "الودان",
                            isSelected = selectedRegion == "الودان",
                            modifier = Modifier.weight(1.0f),
                            onClick = { selectedRegion = "الودان" }
                        )
                        // 3. سوكنة
                        TxRegionFilterPill(
                            title = "سوكنة",
                            isSelected = selectedRegion == "سوكنة",
                            modifier = Modifier.weight(1.0f),
                            onClick = { selectedRegion = "سوكنة" }
                        )
                        // 4. هون
                        TxRegionFilterPill(
                            title = "هون",
                            isSelected = selectedRegion == "هون",
                            modifier = Modifier.weight(0.95f),
                            onClick = { selectedRegion = "هون" }
                        )
                        // 5. الجفرة (Selected with checkmark in image)
                        TxRegionFilterPill(
                            title = "الجفرة",
                            isSelected = selectedRegion == "الجفرة",
                            modifier = Modifier.weight(1.2f),
                            onClick = { selectedRegion = "الجفرة" }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // TRANSACTIONS LIST
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    transactionsList.forEach { tx ->
                        FinancialTxCard(tx = tx)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // BOTTOM ACTION BUTTON: [إضافة معاملة جديدة +]
                Button(
                    onClick = { showAddDialog = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .shadow(elevation = 2.dp, shape = RoundedCornerShape(16.dp))
                        .testTag("btn_add_new_transaction"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = OasisPrimary)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "إضافة معاملة جديدة",
                            fontSize = 17.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }

    // Interactive Dialog to Add a New Transaction
    if (showAddDialog) {
        var newTitle by remember { mutableStateOf("") }
        var newAmount by remember { mutableStateOf("") }
        var isIncomeSelected by remember { mutableStateOf(true) }

        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = {
                Text(
                    text = "إضافة معاملة جديدة",
                    fontWeight = FontWeight.Bold,
                    color = OasisPrimary,
                    fontSize = 19.sp
                )
            },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Income / Expense Toggle
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { isIncomeSelected = true },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isIncomeSelected) OasisPrimary else Color(0xFFEAEAEA),
                                contentColor = if (isIncomeSelected) Color.White else OasisPrimary
                            ),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("إيراد (+)")
                        }
                        Button(
                            onClick = { isIncomeSelected = false },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (!isIncomeSelected) OasisPrimary else Color(0xFFEAEAEA),
                                contentColor = if (!isIncomeSelected) Color.White else OasisPrimary
                            ),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("مصروف (-)")
                        }
                    }

                    OutlinedTextField(
                        value = newTitle,
                        onValueChange = { newTitle = it },
                        label = { Text("بيان المعاملة (مثلاً: بيع تمور، شراء أسمدة)") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    OutlinedTextField(
                        value = newAmount,
                        onValueChange = { newAmount = it },
                        label = { Text("المبلغ (د.ل)") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val parsedAmount = newAmount.toDoubleOrNull() ?: 500.0
                        val formatted = if (isIncomeSelected) {
                            "+%,d د.ل".format(parsedAmount.toInt())
                        } else {
                            "-%,d د.ل".format(parsedAmount.toInt())
                        }
                        val newTx = FinancialTx(
                            id = (transactionsList.size + 1).toString(),
                            title = newTitle.ifBlank { if (isIncomeSelected) "إيراد محصول" else "مصروف تشغيلي" },
                            typeLabel = if (isIncomeSelected) "إيراد" else "مصروف",
                            dateLabel = "2024/06/15",
                            amountFormatted = formatted,
                            isIncome = isIncomeSelected,
                            iconRes = if (isIncomeSelected) R.drawable.ic_tx_dates else R.drawable.ic_tx_fertilizer
                        )
                        transactionsList = listOf(newTx) + transactionsList
                        Toast.makeText(context, "تم حفظ المعاملة بنجاح", Toast.LENGTH_SHORT).show()
                        showAddDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = OasisPrimary),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("حفظ", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) {
                    Text("إلغاء", color = OasisPrimary)
                }
            },
            containerColor = Color.White,
            shape = RoundedCornerShape(20.dp)
        )
    }
}

/**
 * Summary Metric Card with signature top-left curved ribbon
 */
@Composable
private fun FinancialSummaryCard(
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
            .shadow(elevation = 2.dp, shape = RoundedCornerShape(18.dp))
            .clip(RoundedCornerShape(18.dp))
            .testTag(testTag),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFE4DFD5))
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Signature top-left dark green corner ribbon
            CornerRibbonAccent(
                modifier = Modifier
                    .size(32.dp)
                    .align(Alignment.TopStart)
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 6.dp, vertical = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Top Icon
                Box(modifier = Modifier.size(32.dp), contentAlignment = Alignment.Center) {
                    icon()
                }

                // Title
                Text(
                    text = title,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = OasisPrimary,
                    textAlign = TextAlign.Center,
                    maxLines = 1
                )

                // Value
                Text(
                    text = value,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = OasisPrimary,
                    textAlign = TextAlign.Center
                )

                // Subtitle
                Text(
                    text = subtitle,
                    fontSize = 9.5.sp,
                    fontWeight = FontWeight.Normal,
                    color = OasisPrimary.copy(alpha = 0.85f),
                    textAlign = TextAlign.Center,
                    lineHeight = 12.sp,
                    maxLines = 2
                )
            }
        }
    }
}

/**
 * 6-Month Profit Line Chart with gridlines, 11-point green plot line, and vertex dots
 * Exact visual match to screenshot.
 */
@Composable
private fun SixMonthsProfitCanvas(
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // 11 Data Points corresponding exactly to the curve in the screenshot:
        // Jan -> (up) -> Feb -> (up) -> Mar -> (up) -> Apr (PEAK) -> (down) -> May (LOW) -> (up) -> Jun
        val points = listOf(
            Offset(w * 0.08f, h * 0.70f), // 1. يناير
            Offset(w * 0.17f, h * 0.48f), // 2. upward
            Offset(w * 0.26f, h * 0.60f), // 3. فبراير (dip)
            Offset(w * 0.35f, h * 0.48f), // 4. upward
            Offset(w * 0.44f, h * 0.58f), // 5. مارس (dip)
            Offset(w * 0.53f, h * 0.40f), // 6. climbing
            Offset(w * 0.62f, h * 0.14f), // 7. أبريل (PEAK)
            Offset(w * 0.71f, h * 0.46f), // 8. downward
            Offset(w * 0.80f, h * 0.68f), // 9. مايو (trough)
            Offset(w * 0.89f, h * 0.28f), // 10. high rebound
            Offset(w * 0.96f, h * 0.38f)  // 11. يونيو (slightly lower)
        )

        // Draw horizontal subtle grid lines (5 lines)
        val gridColor = Color(0xFFE4EDE3)
        for (i in 1..4) {
            val y = h * (i / 5f)
            drawLine(
                color = gridColor,
                start = Offset(w * 0.04f, y),
                end = Offset(w * 0.98f, y),
                strokeWidth = 1.0f
            )
        }

        // Draw vertical subtle grid lines corresponding to the 6 month columns
        val xCols = listOf(0.08f, 0.26f, 0.44f, 0.62f, 0.80f, 0.96f)
        xCols.forEach { colX ->
            drawLine(
                color = gridColor,
                start = Offset(w * colX, h * 0.08f),
                end = Offset(w * colX, h * 0.95f),
                strokeWidth = 1.0f
            )
        }

        // Draw connecting plot line
        val linePath = Path().apply {
            moveTo(points[0].x, points[0].y)
            for (i in 1 until points.size) {
                lineTo(points[i].x, points[i].y)
            }
        }

        drawPath(
            path = linePath,
            color = OasisPrimary,
            style = Stroke(
                width = 3.2f,
                cap = StrokeCap.Round
            )
        )

        // Draw solid dark green vertex dots matching mockup
        points.forEach { pt ->
            drawCircle(
                color = OasisPrimary,
                radius = 4.8f,
                center = pt
            )
        }
    }
}

/**
 * Region pill for the recent transactions filter row
 */
@Composable
private fun TxRegionFilterPill(
    title: String,
    isSelected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = modifier
            .height(34.dp)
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
            Text(
                text = title,
                fontSize = 12.5.sp,
                fontWeight = FontWeight.Bold,
                color = if (isSelected) Color.White else OasisPrimary,
                textAlign = TextAlign.Center
            )
            if (isSelected) {
                Spacer(modifier = Modifier.width(3.dp))
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(13.dp)
                )
            }
        }
    }
}

/**
 * Transaction card row (RTL aligned matching screenshot)
 */
@Composable
private fun FinancialTxCard(
    tx: FinancialTx
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(elevation = 1.2.dp, shape = RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .testTag("tx_card_${tx.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFECE7DC))
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 13.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Right side: Icon + Title + Date
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Image(
                        painter = painterResource(id = tx.iconRes),
                        contentDescription = tx.title,
                        modifier = Modifier.size(42.dp)
                    )

                    Column {
                        Text(
                            text = tx.title,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = OasisPrimary
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "${tx.typeLabel} • ${tx.dateLabel}",
                            fontSize = 12.sp,
                            color = OasisPrimary.copy(alpha = 0.75f)
                        )
                    }
                }

                // Left side: Amount
                // Negative amounts in screenshot have a distinct terracotta/reddish-brown shade
                Text(
                    text = tx.amountFormatted,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (tx.isIncome) OasisPrimary else Color(0xFF8C341F)
                )
            }
        }
    }
}

