package com.example.ui.screens

import android.widget.Toast
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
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
import com.example.data.OrderDetails
import com.example.ui.components.CornerPalmFronds
import com.example.ui.components.CornerRibbonAccent
import com.example.ui.theme.*

/**
 * SCREEN 9: Driver Dashboard & Route Tracking (لوحة السائق وتتبع التوصيل)
 * Fully styled according to Waha master visual standards:
 * - Master Palm Tree Silhouette Logo
 * - Title: مسار السائق - تتبع الشحنة المباشر
 * - Subtitle: شحن التمور من واحة الجفرة إلى مدن ليبيا
 * - 3 Metric Cards with Top-Left Dark Green Ribbon (المسافة، الوقت المتبقي، حالة النقل)
 * - Animated Route Schematic Map: [الجفرة] ➔ [هون] ➔ [سوكنة] ➔ [الودان] ➔ [طرابلس]
 * - Driver & Recipient Card with call buttons
 * - Action Button: "تأكيد تسليم الشحنة"
 */
@Composable
fun Screen9DriverTracking(
    orderDetails: OrderDetails,
    onNavigate: (AppScreen) -> Unit,
    onBack: () -> Unit,
    onOpenAllScreensGrid: () -> Unit
) {
    val context = LocalContext.current
    var isDelivered by remember { mutableStateOf(false) }

    // Pulse animation for driver location
    val infiniteTransition = rememberInfiniteTransition(label = "driver_radar")
    val pulseRadius by infiniteTransition.animateFloat(
        initialValue = 10f,
        targetValue = 26f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulse_radius"
    )
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.8f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulse_alpha"
    )

    // Animated truck movement along route
    val animatedProgress by infiniteTransition.animateFloat(
        initialValue = 0.52f,
        targetValue = 0.74f,
        animationSpec = infiniteRepeatable(
            animation = tween(4000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "truck_movement"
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
            // Corner palm watermarks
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

            // Top Quick Navigation Bar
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
                        .testTag("driver_back_btn")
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
                        .testTag("driver_grid_btn")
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
                        .testTag("driver_palm_logo"),
                    contentScale = androidx.compose.ui.layout.ContentScale.Fit
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Title
                Text(
                    text = "مسار السائق - تتبع الشحنة المباشر",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = OasisPrimary,
                    textAlign = TextAlign.Center
                )

                // Subtitle
                Text(
                    text = "شحن التمور من واحة الجفرة إلى مدن ليبيا",
                    fontSize = 14.5.sp,
                    fontWeight = FontWeight.Medium,
                    color = OasisPrimary.copy(alpha = 0.85f),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(16.dp))

                // 3 METRIC CARDS ROW
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Card 1: المسافة
                        DriverMetricCard(
                            title = "المسافة",
                            value = "120 كم",
                            subtitle = "متبقي 45 كم للهدف",
                            icon = {
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFFE2F0E0)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Navigation,
                                        contentDescription = null,
                                        tint = Color(0xFF2E7D32),
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            },
                            modifier = Modifier.weight(1f),
                            testTag = "card_driver_dist"
                        )

                        // Card 2: الوقت المقدر
                        DriverMetricCard(
                            title = "الوقت المتبقي",
                            value = "40 دقيقة",
                            subtitle = "وصول تقريبي 13:30",
                            icon = {
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFFFEF3C7)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Schedule,
                                        contentDescription = null,
                                        tint = Color(0xFFD97706),
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            },
                            modifier = Modifier.weight(1f),
                            testTag = "card_driver_time"
                        )

                        // Card 3: حالة الشحنة
                        DriverMetricCard(
                            title = "حالة النقل",
                            value = if (isDelivered) "تم التسليم ✔" else "على الطريق",
                            subtitle = if (isDelivered) "تم الاستلام بنجاح" else "شاحنة مبردة #14",
                            icon = {
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFFE1F5FE)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.LocalShipping,
                                        contentDescription = null,
                                        tint = Color(0xFF0288D1),
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            },
                            modifier = Modifier.weight(1f),
                            testTag = "card_driver_status"
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // ROUTE SCHEMATIC MAP CARD (White with top-left ribbon)
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(elevation = 2.5.dp, shape = RoundedCornerShape(22.dp))
                        .clip(RoundedCornerShape(22.dp))
                        .testTag("card_driver_map"),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        CornerRibbonAccent(
                            modifier = Modifier
                                .size(30.dp)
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
                                    color = Color(0xFFE2F0E0)
                                ) {
                                    Text(
                                        text = "تتبع فوري GPS 🛰️",
                                        color = Color(0xFF2E7D32),
                                        fontSize = 11.5.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }

                                Text(
                                    text = "خريطة مسار النقل المباشر",
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = OasisPrimary
                                )
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            // Interactive Oasis Highway Schematic Canvas
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(150.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(Color(0xFFF9F7F3))
                            ) {
                                Canvas(modifier = Modifier.fillMaxSize()) {
                                    val w = size.width
                                    val h = size.height

                                    val pStart = Offset(w * 0.12f, h * 0.78f) // الجفرة
                                    val pHun = Offset(w * 0.32f, h * 0.65f)   // هون
                                    val pSokna = Offset(w * 0.50f, h * 0.52f) // سوكنة
                                    val pWaddan = Offset(w * 0.70f, h * 0.38f) // الودان
                                    val pTripoli = Offset(w * 0.88f, h * 0.22f) // طرابلس

                                    // Draw road background line
                                    val roadPath = Path().apply {
                                        moveTo(pStart.x, pStart.y)
                                        lineTo(pHun.x, pHun.y)
                                        lineTo(pSokna.x, pSokna.y)
                                        lineTo(pWaddan.x, pWaddan.y)
                                        lineTo(pTripoli.x, pTripoli.y)
                                    }

                                    drawPath(
                                        path = roadPath,
                                        color = Color(0xFFDCD2C4),
                                        style = Stroke(width = 10f, cap = StrokeCap.Round)
                                    )

                                    // Active traveled road segment
                                    val activeRoadPath = Path().apply {
                                        moveTo(pStart.x, pStart.y)
                                        lineTo(pHun.x, pHun.y)
                                        lineTo(pSokna.x, pSokna.y)
                                        val midX = pSokna.x + (pWaddan.x - pSokna.x) * animatedProgress
                                        val midY = pSokna.y + (pWaddan.y - pSokna.y) * animatedProgress
                                        lineTo(midX, midY)
                                    }
                                    drawPath(
                                        path = activeRoadPath,
                                        color = Color(0xFF1E431D),
                                        style = Stroke(width = 10f, cap = StrokeCap.Round)
                                    )

                                    // Draw oasis station nodes
                                    listOf(pStart, pHun, pSokna, pWaddan, pTripoli).forEachIndexed { idx, pt ->
                                        drawCircle(
                                            color = Color.White,
                                            radius = 12f,
                                            center = pt
                                        )
                                        drawCircle(
                                            color = if (idx <= 2) Color(0xFF1E431D) else Color(0xFF8C7B6B),
                                            radius = 8f,
                                            center = pt
                                        )
                                    }

                                    // Draw moving truck indicator
                                    val truckX = pSokna.x + (pWaddan.x - pSokna.x) * animatedProgress
                                    val truckY = pSokna.y + (pWaddan.y - pSokna.y) * animatedProgress
                                    val truckPos = Offset(truckX, truckY)

                                    // Radar pulse circle
                                    drawCircle(
                                        color = Color(0xFF2E7D32).copy(alpha = pulseAlpha),
                                        radius = pulseRadius * 1.5f,
                                        center = truckPos
                                    )
                                    drawCircle(
                                        color = Color(0xFF2E7D32),
                                        radius = 12f,
                                        center = truckPos
                                    )
                                    drawCircle(
                                        color = Color.White,
                                        radius = 5f,
                                        center = truckPos
                                    )
                                }

                                // City Labels Row
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .align(Alignment.BottomCenter)
                                        .padding(horizontal = 8.dp, vertical = 6.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text("الجفرة (المزرعة)", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = OasisPrimary)
                                    Text("هون", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = OasisPrimary)
                                    Text("سوكنة", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = OasisPrimary)
                                    Text("الودان", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = OasisPrimary)
                                    Text("طرابلس (الوجهة)", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = OasisPrimary)
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // DRIVER & CUSTOMER DETAILS CARD
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(elevation = 2.5.dp, shape = RoundedCornerShape(22.dp))
                        .clip(RoundedCornerShape(22.dp))
                        .testTag("card_driver_info"),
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
                                text = "بيانات التوصيل والتواصل",
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = OasisPrimary,
                                modifier = Modifier.fillMaxWidth(),
                                textAlign = TextAlign.Right
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            // Driver Info
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Button(
                                    onClick = {
                                        Toast.makeText(context, "جاري الاتصال بالسائق سالم...", Toast.LENGTH_SHORT).show()
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE2F0E0)),
                                    shape = RoundedCornerShape(10.dp),
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Icon(Icons.Default.Phone, contentDescription = null, tint = Color(0xFF2E7D32), modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("اتصال", color = Color(0xFF2E7D32), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }

                                Column(horizontalAlignment = Alignment.End) {
                                    Text("السائق: سالم الفرجاني", fontSize = 14.5.sp, fontWeight = FontWeight.Bold, color = OasisPrimary)
                                    Text("شاحنة تبريد تمور #14 - واحة الجفرة", fontSize = 12.sp, color = OasisPrimary.copy(alpha = 0.75f))
                                }
                            }

                            HorizontalDivider(
                                color = Color(0xFFF0EBE1),
                                thickness = 1.dp,
                                modifier = Modifier.padding(vertical = 10.dp)
                            )

                            // Customer Info
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Button(
                                    onClick = {
                                        Toast.makeText(context, "جاري إرسال رسالة نصية للعميل...", Toast.LENGTH_SHORT).show()
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE1F5FE)),
                                    shape = RoundedCornerShape(10.dp),
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Icon(Icons.Default.Message, contentDescription = null, tint = Color(0xFF0288D1), modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("رسالة", color = Color(0xFF0288D1), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }

                                Column(horizontalAlignment = Alignment.End) {
                                    Text("المستلم: ${orderDetails.customerName}", fontSize = 14.5.sp, fontWeight = FontWeight.Bold, color = OasisPrimary)
                                    Text(orderDetails.customerAddress, fontSize = 12.sp, color = OasisPrimary.copy(alpha = 0.75f))
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // BOTTOM ACTION BUTTON: تأكيد التسليم
                Button(
                    onClick = {
                        isDelivered = true
                        Toast.makeText(context, "تم تأكيد تسليم طلب التمور رقم ${orderDetails.orderId} بنجاح!", Toast.LENGTH_LONG).show()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .shadow(elevation = 2.dp, shape = RoundedCornerShape(16.dp))
                        .testTag("btn_confirm_delivery"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = OasisPrimary)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = if (isDelivered) "تم تسليم الطلب بنجاح ✔" else "تأكيد تسليم الشحنة للعميل",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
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
private fun DriverMetricCard(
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
