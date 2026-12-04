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
 * SCREEN 8: Order Confirmation / Checkout (إتمام الطلب وتأكيد الشراء)
 * Styled with the unified Waha design:
 * - Master Palm Tree Silhouette Logo
 * - Title: إتمام الطلب - تأكيد الشراء
 * - Subtitle: مراجعة المنتجات وعنوان التوصيل المباشر
 * - 3 Summary Cards with Corner Ribbon Accent
 * - Delivery Destination Region Pills
 * - Order Items & Payment Method Card
 * - Action Button: "تأكيد الطلب وتتبع الشحنة"
 */
@Composable
fun Screen8OrderCheckout(
    orderDetails: OrderDetails,
    onNavigate: (AppScreen) -> Unit,
    onBack: () -> Unit,
    onOpenAllScreensGrid: () -> Unit
) {
    val context = LocalContext.current
    var selectedCity by remember { mutableStateOf("طرابلس") }
    var selectedPayment by remember { mutableStateOf("الدفع عند الاستلام") }

    val cities = listOf("طرابلس", "الجفرة", "هون", "سوكنة", "الودان", "بنغازي")
    val paymentOptions = listOf("الدفع عند الاستلام", "تداول / سداد", "تحويل مصرفي")

    val deliveryFee = if (selectedCity in listOf("الجفرة", "هون", "سوكنة", "الودان")) 3.0 else 5.0
    val totalAmount = orderDetails.totalProductPrice + deliveryFee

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
                        .testTag("checkout_back_btn")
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
                        .testTag("checkout_grid_btn")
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
                        .testTag("checkout_palm_logo"),
                    contentScale = androidx.compose.ui.layout.ContentScale.Fit
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Title
                Text(
                    text = "إتمام الطلب - تأكيد الشراء",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = OasisPrimary,
                    textAlign = TextAlign.Center
                )

                // Subtitle
                Text(
                    text = "مراجعة المنتجات وعنوان التوصيل المباشر",
                    fontSize = 14.5.sp,
                    fontWeight = FontWeight.Medium,
                    color = OasisPrimary.copy(alpha = 0.85f),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(16.dp))

                // 3 SUMMARY METRIC CARDS ROW
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Card 1: حالة الطلب
                        CheckoutMetricCard(
                            title = "حالة الطلب",
                            value = "مؤكد ✔",
                            subtitle = "رقم ${orderDetails.orderId}",
                            icon = {
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFFE2F0E0)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.CheckCircle,
                                        contentDescription = null,
                                        tint = Color(0xFF2E7D32),
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            },
                            modifier = Modifier.weight(1f),
                            testTag = "card_checkout_status"
                        )

                        // Card 2: المنتجات
                        CheckoutMetricCard(
                            title = "سعر المنتجات",
                            value = "${orderDetails.totalProductPrice.toInt()} د.ل",
                            subtitle = "${orderDetails.quantityKg} كغ ${orderDetails.productName}",
                            icon = {
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFFFEF3C7)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.ShoppingBag,
                                        contentDescription = null,
                                        tint = Color(0xFFD97706),
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            },
                            modifier = Modifier.weight(1f),
                            testTag = "card_checkout_products"
                        )

                        // Card 3: التوصيل
                        CheckoutMetricCard(
                            title = "رسوم التوصيل",
                            value = "${deliveryFee.toInt()} د.ل",
                            subtitle = "إلى $selectedCity",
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
                            testTag = "card_checkout_delivery"
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // DESTINATION CITY SELECTION PILLS
                Text(
                    text = "مدينة التوصيل",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = OasisPrimary,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Right
                )

                Spacer(modifier = Modifier.height(8.dp))

                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        cities.take(3).forEach { cityName ->
                            val isSelected = selectedCity == cityName
                            Surface(
                                onClick = { selectedCity = cityName },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(38.dp)
                                    .clip(RoundedCornerShape(12.dp)),
                                shape = RoundedCornerShape(12.dp),
                                color = if (isSelected) OasisPrimary else Color.White,
                                border = if (isSelected) null else BorderStroke(1.2.dp, OasisPrimary)
                            ) {
                                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                    Text(
                                        text = cityName,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isSelected) Color.White else OasisPrimary
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        cities.drop(3).forEach { cityName ->
                            val isSelected = selectedCity == cityName
                            Surface(
                                onClick = { selectedCity = cityName },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(38.dp)
                                    .clip(RoundedCornerShape(12.dp)),
                                shape = RoundedCornerShape(12.dp),
                                color = if (isSelected) OasisPrimary else Color.White,
                                border = if (isSelected) null else BorderStroke(1.2.dp, OasisPrimary)
                            ) {
                                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                    Text(
                                        text = cityName,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isSelected) Color.White else OasisPrimary
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // ORDER DETAILS & PAYMENT CARD (White with corner ribbon)
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(elevation = 2.5.dp, shape = RoundedCornerShape(22.dp))
                        .clip(RoundedCornerShape(22.dp))
                        .testTag("card_order_details"),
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
                            Text(
                                text = "تفاصيل الطلب والفاتورة",
                                fontSize = 17.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = OasisPrimary,
                                modifier = Modifier.fillMaxWidth(),
                                textAlign = TextAlign.Right
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            // Details Rows
                            InvoiceDetailRow("رقم الشحنة", orderDetails.orderId)
                            InvoiceDetailRow("الصنف", "${orderDetails.quantityKg} كغ ${orderDetails.productName}")
                            InvoiceDetailRow("المستلم", orderDetails.customerName)
                            InvoiceDetailRow("وقت الوصول المقدر", orderDetails.deliveryWindow)
                            InvoiceDetailRow("وجهة الشحن", "$selectedCity - ${orderDetails.customerAddress}")

                            HorizontalDivider(
                                color = Color(0xFFF0EBE1),
                                thickness = 1.dp,
                                modifier = Modifier.padding(vertical = 10.dp)
                            )

                            // Total calculation
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "${totalAmount.toInt()} د.ل",
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = OasisPrimary
                                )
                                Text(
                                    text = "المجموع الإجمالي",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = OasisPrimary
                                )
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            Text(
                                text = "طريقة الدفع",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = OasisPrimary,
                                modifier = Modifier.fillMaxWidth(),
                                textAlign = TextAlign.Right
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            // Payment method selector
                            paymentOptions.forEach { method ->
                                val isSelected = selectedPayment == method
                                Surface(
                                    onClick = { selectedPayment = method },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp)
                                        .height(42.dp),
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (isSelected) OasisPrimary else Color(0xFFF9F7F3),
                                    border = BorderStroke(1.2.dp, OasisPrimary)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(horizontal = 14.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        if (isSelected) {
                                            Icon(
                                                imageVector = Icons.Default.CheckCircle,
                                                contentDescription = null,
                                                tint = Color.White,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        } else {
                                            Box(modifier = Modifier.size(18.dp))
                                        }

                                        Text(
                                            text = method,
                                            fontSize = 13.5.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isSelected) Color.White else OasisPrimary
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // BOTTOM ACTION BUTTON
                Button(
                    onClick = {
                        Toast.makeText(context, "تم تأكيد طلبك بنجاح! جاري الانتقال للتتبع المباشر...", Toast.LENGTH_SHORT).show()
                        onNavigate(AppScreen.DRIVER_TRACKING)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .shadow(elevation = 2.dp, shape = RoundedCornerShape(16.dp))
                        .testTag("btn_confirm_order_tracking"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = OasisPrimary)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "تأكيد الطلب وتتبع الشحنة",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.Default.LocalShipping,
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

@Composable
private fun InvoiceDetailRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = value,
            fontSize = 13.5.sp,
            fontWeight = FontWeight.SemiBold,
            color = OasisPrimary
        )
        Text(
            text = label,
            fontSize = 13.sp,
            color = OasisPrimary.copy(alpha = 0.75f)
        )
    }
}

/**
 * Metric summary card with top-left dark green corner ribbon
 */
@Composable
private fun CheckoutMetricCard(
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
