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
import androidx.compose.ui.graphics.PathEffect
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
import com.example.data.DateProduct
import com.example.data.SampleDataProvider
import com.example.ui.components.CornerPalmFronds
import com.example.ui.theme.*

/**
 * SCREEN 6: Consumer Market (باسقة - منتجات تمور)
 * Exact match to user design:
 * - Top header with palm logo, "باسقة", "منتجات تمور"
 * - 8 date varieties in 2 columns (name only, no prices, minimalist date fruit icon):
 *   الدقلة، الصعيدي، الحمراوي، المجهول، الخضراي، التاغيات، البستيان، الآبل
 * - Bottom section: "مناطق الإنتاج — خط التوريد" with stylized map showing routes
 *   between الجفرة، هون، سوكنة، ودان
 * - Bottom Navigation Bar: الرئيسية، بحث، حسابي
 */
@Composable
fun Screen6ConsumerMarket(
    onNavigate: (AppScreen) -> Unit,
    onSelectProduct: (DateProduct) -> Unit,
    cartItemCount: Int,
    onAddToCart: (DateProduct) -> Unit,
    onBack: () -> Unit,
    onOpenAllScreensGrid: () -> Unit
) {
    val context = LocalContext.current
    var activeBottomTab by remember { mutableStateOf(0) }
    var showSearchDialog by remember { mutableStateOf(false) }

    // Map the 8 varieties in exact 2-column order:
    // Left column: الدقلة, الحمراوي, الخضراي, البستيان
    // Right column: الصعيدي, المجهول, التاغيات, الآبل
    val varietyPairs = listOf(
        Pair("الدقلة", "الصعيدي"),
        Pair("الحمراوي", "المجهول"),
        Pair("الخضراي", "التاغيات"),
        Pair("البستيان", "الآبل")
    )

    Scaffold(
        containerColor = OasisBackground,
        bottomBar = {
            ConsumerMarketBottomBar(
                selectedTab = activeBottomTab,
                onTabSelect = { tabIndex ->
                    activeBottomTab = tabIndex
                    when (tabIndex) {
                        0 -> onNavigate(AppScreen.HOME)
                        1 -> showSearchDialog = true
                        2 -> onNavigate(AppScreen.FARMER_DASHBOARD)
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(OasisBackground)
        ) {
            // Subtle Palm fronds watermarks in corners
            CornerPalmFronds(
                modifier = Modifier
                    .size(200.dp)
                    .align(Alignment.TopStart),
                isTopLeft = true
            )
            CornerPalmFronds(
                modifier = Modifier
                    .size(200.dp)
                    .align(Alignment.BottomEnd),
                isTopLeft = false
            )

            // Top bar controls (Back button & All Screens Grid button)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 14.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.85f))
                        .testTag("consumer_market_back_btn")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "رجوع",
                        tint = OasisPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (cartItemCount > 0) {
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { onNavigate(AppScreen.ORDER_CHECKOUT) },
                            color = OasisPrimary,
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.ShoppingCart,
                                    contentDescription = "السلة",
                                    tint = Color.White,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = "$cartItemCount",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp
                                )
                            }
                        }
                    }

                    IconButton(
                        onClick = onOpenAllScreensGrid,
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.85f))
                            .testTag("consumer_market_grid_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Default.GridView,
                            contentDescription = "استعراض الشاشات",
                            tint = OasisPrimary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            // Main Scrollable Content
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .statusBarsPadding()
                    .padding(top = 34.dp, bottom = 16.dp, start = 16.dp, end = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Official Waha Logo (Palm tree above واحة text)
                Image(
                    painter = painterResource(id = R.drawable.waha_logo),
                    contentDescription = "شعار باسقة",
                    modifier = Modifier
                        .height(88.dp)
                        .aspectRatio(1f / 1.2f, matchHeightConstraintsFirst = true)
                        .testTag("consumer_market_palm_logo"),
                    contentScale = androidx.compose.ui.layout.ContentScale.Fit
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Subtitle "منتجات تمور"
                Text(
                    text = "منتجات تمور",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = OasisPrimary,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(18.dp))

                // 8 Date Products Grid (2 columns x 4 rows)
                // Exactly:
                // Row 1: [الدقلة] [الصعيدي]
                // Row 2: [الحمراوي] [المجهول]
                // Row 3: [الخضراي] [التاغيات]
                // Row 4: [البستيان] [الآبل]
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        varietyPairs.forEach { (leftVariety, rightVariety) ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                // Left Card
                                MinimalistDateCard(
                                    varietyName = leftVariety,
                                    modifier = Modifier.weight(1f),
                                    onClick = {
                                        val product = SampleDataProvider.dateProducts.find { it.nameAr == leftVariety }
                                            ?: SampleDataProvider.dateProducts.first()
                                        onSelectProduct(product)
                                        onNavigate(AppScreen.PRODUCT_DETAILS)
                                    }
                                )

                                // Right Card
                                MinimalistDateCard(
                                    varietyName = rightVariety,
                                    modifier = Modifier.weight(1f),
                                    onClick = {
                                        val product = SampleDataProvider.dateProducts.find { it.nameAr == rightVariety }
                                            ?: SampleDataProvider.dateProducts.first()
                                        onSelectProduct(product)
                                        onNavigate(AppScreen.PRODUCT_DETAILS)
                                    }
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // Divider line above supply chain section
                HorizontalDivider(
                    modifier = Modifier.fillMaxWidth(),
                    color = Color(0xFFDDD4C6),
                    thickness = 1.dp
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Section Title: مناطق الإنتاج — خط التوريد
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    Text(
                        text = "مناطق الإنتاج — خط التوريد",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = OasisPrimary,
                        textAlign = TextAlign.Right
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Map of Production Regions & Supply Chain Routes
                SupplyChainMapCard(
                    onSelectCity = { city ->
                        Toast.makeText(context, "منطقة إنتاج: $city (واحات الجفرة)", Toast.LENGTH_SHORT).show()
                    }
                )

                Spacer(modifier = Modifier.height(8.dp))
            }

            // Quick Search Dialog
            if (showSearchDialog) {
                AlertDialog(
                    onDismissRequest = { showSearchDialog = false },
                    title = {
                        Text(
                            text = "البحث في أصناف التمور",
                            fontWeight = FontWeight.Bold,
                            color = OasisPrimary
                        )
                    },
                    text = {
                        Text(
                            text = "اختر أحد الأصناف الثمانية لعرض التفاصيل الكاملة والمزارع المنتجة في الجفرة وهون وسوكنة وودان.",
                            color = OasisTextSecondary
                        )
                    },
                    confirmButton = {
                        TextButton(onClick = { showSearchDialog = false }) {
                            Text("حسناً", color = OasisPrimary, fontWeight = FontWeight.Bold)
                        }
                    }
                )
            }
        }
    }
}

/**
 * Minimalist Date Product Card
 * Exactly as in reference image:
 * - Rounded rectangle
 * - White background
 * - Clean dark green border
 * - Minimalist date fruit icon with leaves
 * - Name in bold dark green
 * - NO PRICES
 */
@Composable
private fun MinimalistDateCard(
    varietyName: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .height(76.dp)
            .shadow(elevation = 1.dp, shape = RoundedCornerShape(14.dp))
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .testTag("date_card_$varietyName"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.2.dp, OasisPrimary)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(vertical = 8.dp, horizontal = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_date_minimal),
                contentDescription = varietyName,
                modifier = Modifier.size(24.dp)
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = varietyName,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = OasisPrimary,
                textAlign = TextAlign.Center,
                maxLines = 1
            )
        }
    }
}

/**
 * Supply Chain Map Card
 * Depicts the routes between the 4 major oasis production locations:
 * الجفرة، هون، سوكنة، ودان
 */
@Composable
private fun SupplyChainMapCard(
    modifier: Modifier = Modifier,
    onSelectCity: (String) -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(116.dp)
            .shadow(elevation = 1.5.dp, shape = RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF1EBE0)),
        border = BorderStroke(1.2.dp, OasisPrimary)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Background Map Artwork with Topographic Contours and Connecting Lines
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height

                // Topographic landscape contours
                val pathTerrain1 = Path().apply {
                    moveTo(0f, h * 0.3f)
                    cubicTo(w * 0.25f, h * 0.18f, w * 0.65f, h * 0.42f, w, h * 0.25f)
                    lineTo(w, h)
                    lineTo(0f, h)
                    close()
                }
                drawPath(path = pathTerrain1, color = Color(0xFFE8E0D2).copy(alpha = 0.7f))

                val pathTerrain2 = Path().apply {
                    moveTo(0f, h * 0.65f)
                    cubicTo(w * 0.35f, h * 0.5f, w * 0.75f, h * 0.8f, w, h * 0.62f)
                    lineTo(w, h)
                    lineTo(0f, h)
                    close()
                }
                drawPath(path = pathTerrain2, color = Color(0xFFE2D8C7).copy(alpha = 0.6f))

                // Faint sand road network
                drawLine(
                    color = Color.White.copy(alpha = 0.75f),
                    start = Offset(w * 0.05f, h * 0.85f),
                    end = Offset(w * 0.95f, h * 0.25f),
                    strokeWidth = 3.5f
                )
                drawLine(
                    color = Color.White.copy(alpha = 0.65f),
                    start = Offset(w * 0.35f, 0f),
                    end = Offset(w * 0.48f, h),
                    strokeWidth = 2.5f
                )

                // 4 Coordinate Points for the pins
                val p1 = Offset(w * 0.16f, h * 0.40f) // الجفرة
                val p2 = Offset(w * 0.40f, h * 0.44f) // هون
                val p3 = Offset(w * 0.64f, h * 0.44f) // سوكنة
                val p4 = Offset(w * 0.86f, h * 0.40f) // ودان

                val dashEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f), 0f)

                // Route 1: الجفرة -> هون (with curve and arrow indicator)
                val route1 = Path().apply {
                    moveTo(p1.x, p1.y)
                    quadraticTo((p1.x + p2.x) / 2, p1.y - 10f, p2.x, p2.y)
                }
                drawPath(
                    path = route1,
                    color = OasisPrimary,
                    style = Stroke(width = 2.2f, pathEffect = dashEffect)
                )

                // Route 2: هون <-> سوكنة (dual directional curve)
                val route2Top = Path().apply {
                    moveTo(p2.x, p2.y - 5f)
                    quadraticTo((p2.x + p3.x) / 2, p2.y - 15f, p3.x, p3.y - 5f)
                }
                drawPath(
                    path = route2Top,
                    color = OasisPrimary,
                    style = Stroke(width = 2f, pathEffect = dashEffect)
                )

                val route2Bottom = Path().apply {
                    moveTo(p3.x, p3.y + 5f)
                    quadraticTo((p2.x + p3.x) / 2, p2.y + 15f, p2.x, p2.y + 5f)
                }
                drawPath(
                    path = route2Bottom,
                    color = OasisPrimary,
                    style = Stroke(width = 2f, pathEffect = dashEffect)
                )

                // Route 3: سوكنة -> ودان
                val route3 = Path().apply {
                    moveTo(p3.x, p3.y)
                    quadraticTo((p3.x + p4.x) / 2, p3.y - 10f, p4.x, p4.y)
                }
                drawPath(
                    path = route3,
                    color = OasisPrimary,
                    style = Stroke(width = 2.2f, pathEffect = dashEffect)
                )

                // Draw tiny arrowheads on routes
                drawCircle(color = OasisPrimary, radius = 2.5f, center = Offset((p1.x + p2.x) / 2, p1.y - 5f))
                drawCircle(color = OasisPrimary, radius = 2.5f, center = Offset((p2.x + p3.x) / 2, p2.y - 10f))
                drawCircle(color = OasisPrimary, radius = 2.5f, center = Offset((p2.x + p3.x) / 2, p2.y + 10f))
                drawCircle(color = OasisPrimary, radius = 2.5f, center = Offset((p3.x + p4.x) / 2, p3.y - 5f))
            }

            // Cities & Pins arranged from left to right (الجفرة، هون، سوكنة، ودان)
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 6.dp),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val cities = listOf("الجفرة", "هون", "سوكنة", "ودان")
                    cities.forEach { city ->
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .clickable { onSelectCity(city) }
                                .padding(horizontal = 2.dp)
                        ) {
                            // Map Pin Marker
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = city,
                                tint = OasisPrimary,
                                modifier = Modifier.size(26.dp)
                            )

                            Spacer(modifier = Modifier.height(2.dp))

                            Text(
                                text = city,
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
    }
}

/**
 * Consumer Market Bottom Bar
 * Tabs: الرئيسية (Home), بحث (Search), حسابي (Profile)
 */
@Composable
private fun ConsumerMarketBottomBar(
    selectedTab: Int,
    onTabSelect: (Int) -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Color(0xFFF3ECE3),
        border = BorderStroke(1.dp, Color(0xFFE4DDD0))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(vertical = 6.dp, horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Tab 0: الرئيسية (Home)
            BottomBarItem(
                title = "الرئيسية",
                icon = Icons.Default.Home,
                isSelected = selectedTab == 0,
                onClick = { onTabSelect(0) }
            )

            // Tab 1: بحث (Search)
            BottomBarItem(
                title = "بحث",
                icon = Icons.Default.Search,
                isSelected = selectedTab == 1,
                onClick = { onTabSelect(1) }
            )

            // Tab 2: حسابي (Profile/Account)
            BottomBarItem(
                title = "حسابي",
                icon = Icons.Default.Person,
                isSelected = selectedTab == 2,
                onClick = { onTabSelect(2) }
            )
        }
    }
}

@Composable
private fun BottomBarItem(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = if (isSelected) OasisPrimary else OasisPrimary.copy(alpha = 0.6f),
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = title,
            fontSize = 12.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            color = if (isSelected) OasisPrimary else OasisPrimary.copy(alpha = 0.7f)
        )
    }
}
