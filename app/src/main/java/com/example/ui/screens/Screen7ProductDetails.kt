package com.example.ui.screens

import android.content.Intent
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
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.*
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
import com.example.data.DateProduct
import com.example.data.SampleDataProvider
import com.example.ui.components.CornerPalmFronds
import com.example.ui.theme.*

/**
 * SCREEN 7: Product Details (تفاصيل المنتج)
 * Exact match to user screenshot:
 * - Top Bar: Back arrow [<], Title "تفاصيل المنتج", Share Icon [📤]
 * - Hero Image: Rounded card with glossy dates photo
 * - Main Title: "الدقلة - ملكة التمور"
 * - Three Badges Row: [جودة: ممتاز ⭐] [المزارع: أحمد محمد 👨‍🌾] [الجفرة - هون 📍]
 * - Section "الوصف" with complete Arabic narrative
 * - Two Stat Blocks: [تاريخ الحصاد: أكتوبر 2024 📅] | [الكمية المتوفرة: 500 كغ 📦]
 * - Section "الفوائد الغذائية" with 3 pills: [مصدر طاقة طبيعي ⚡] [حديد وبوتاسيوم ✨] [ألياف غذائية 🍃]
 * - Action Buttons:
 *     1. "اطلب الآن" (Solid Dark Green)
 *     2. "اضف للسلة" (Light Outlined)
 *     3. "تواصل مع المزارع" (Outlined with Chat/Phone icon)
 * - Section "منتجات ذات صلة": 3 cards [الصعيدي] [المجهول] [الخضراي]
 */
@Composable
fun Screen7ProductDetails(
    product: DateProduct,
    onNavigate: (AppScreen) -> Unit,
    onAddToCart: (DateProduct, Int) -> Unit,
    onBack: () -> Unit,
    onOpenAllScreensGrid: () -> Unit
) {
    val context = LocalContext.current
    var currentProduct by remember(product) { mutableStateOf(product) }
    var showContactDialog by remember { mutableStateOf(false) }

    // Dynamic variety titles & attributes
    val varietyTitleMap = mapOf(
        "الدقلة" to "الدقلة - ملكة التمور",
        "الصعيدي" to "الصعيدي - أصالة الواحة",
        "الحمراوي" to "الحمراوي - ذهب سوكنة",
        "المجهول" to "المجهول - ملك التمور",
        "الخضراي" to "الخضراي - بركة ودان",
        "التاغيات" to "التاغيات - التراث العريق",
        "البستيان" to "البستيان - رحيق البساتين",
        "الآبل" to "الآبل - تمور الواحة النادرة"
    )

    val varietyDescriptionMap = mapOf(
        "الدقلة" to "تمر الدقلة المعروف بجودته العالية وطعمه الحلو المعتدل، نصف جاف، لونه ذهبي مميز وقوام طري. مثالي للاستهلاك اليومي وهو من أشهر التمور الليبية.",
        "الصعيدي" to "تمر الصعيدي الجفراوي الأصيل بلونه الكهرماني الجذاب وقوامه الرطب المتماسك، معبأ طازجاً من واحات هون ونخيلها المعطاء.",
        "الحمراوي" to "تمر الحمراوي ذو اللون البني المحمر والمذاق الغني المركز، نكهة واحات سوكنة الأصيلة وعراقة النخلة الليبية.",
        "المجهول" to "ملك التمور بحباته الكبيرة وقوامه الكراميلي الغني بالسكريات الطبيعية والمعادن، قطاف يدوي نخب أول من مزارع الجفرة.",
        "الخضراي" to "تمر الخضراي المميز من واحات ودان، قليل السكر ذو حلاوة هادئة وقيمة غذائية عالية ملائمة للاستهلاك العائلي اليومي.",
        "التاغيات" to "صنف التاغيات التراثي العريق من قلب واحة الجفرة، يتميز بطعمه التقليدي الفريد وتاريخه المتوارث عبر أجيال المزارعين.",
        "البستيان" to "تمور البستيان البستانية النقية بقوامها اللين ومذاقها الرحيقي الصافي، إنتاج محدود من مزارع واحة سوكنة الخصبة.",
        "الآبل" to "صنف الآبل النادر والمحبوب لدى أهل الواحات، جودة استثنائية ونكهة عسلية أصيلة من واحة هون التاريخية."
    )

    val displayTitle = varietyTitleMap[currentProduct.nameAr] ?: "${currentProduct.nameAr} - واحة الجفرة"
    val displayDescription = varietyDescriptionMap[currentProduct.nameAr] ?: currentProduct.description

    // Related products (exclude current product)
    val relatedProducts = remember(currentProduct) {
        val candidates = listOf("الصعيدي", "المجهول", "الخضراي", "الدقلة", "الحمراوي", "التاغيات")
        candidates.filter { it != currentProduct.nameAr }.take(3).map { name ->
            SampleDataProvider.dateProducts.find { it.nameAr == name }
                ?: DateProduct(
                    id = name,
                    nameAr = name,
                    priceDinar = 15.0,
                    description = "تمور $name الفاخرة من مزارع واحات الجفرة",
                    origin = "الجفرة"
                )
        }
    }

    Scaffold(
        containerColor = OasisBackground,
        topBar = {
            // Clean Top Bar matching reference image
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 14.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Back Button (Left chevron / arrow)
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .size(38.dp)
                        .testTag("details_back_btn")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "رجوع",
                        tint = OasisPrimary,
                        modifier = Modifier.size(24.dp)
                    )
                }

                // Centered Screen Title: تفاصيل المنتج with Waha Logo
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
                        text = "تفاصيل المنتج",
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        color = OasisPrimary,
                        textAlign = TextAlign.Center
                    )
                }

                // Share / Action Button (Right)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = {
                            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_SUBJECT, "تمور واحة الجفرة - ${currentProduct.nameAr}")
                                putExtra(Intent.EXTRA_TEXT, "اكتشف ${displayTitle} من مزارع واحة الجفرة عبر تطبيق واحة!")
                            }
                            try {
                                context.startActivity(Intent.createChooser(shareIntent, "مشاركة المنتج"))
                            } catch (e: Exception) {
                                Toast.makeText(context, "تم نسخ رابط منتج ${currentProduct.nameAr}", Toast.LENGTH_SHORT).show()
                            }
                        },
                        modifier = Modifier
                            .size(38.dp)
                            .testTag("details_share_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Share,
                            contentDescription = "مشاركة",
                            tint = OasisPrimary,
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    // Grid poster button for full demo navigation
                    IconButton(
                        onClick = onOpenAllScreensGrid,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.GridView,
                            contentDescription = "استعراض الشاشات",
                            tint = OasisPrimary.copy(alpha = 0.6f),
                            modifier = Modifier.size(18.dp)
                        )
                    }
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
            // Subtle Palm Fronds Watermarks in corners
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
                // 1. HERO IMAGE CARD (Rounded rectangle with dates photo)
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(188.dp)
                        .shadow(elevation = 2.dp, shape = RoundedCornerShape(16.dp))
                        .clip(RoundedCornerShape(16.dp))
                        .testTag("hero_dates_image"),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF5EFE6)),
                    border = BorderStroke(1.dp, Color(0xFFE2D8C7))
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_deglet_dates),
                        contentDescription = currentProduct.nameAr,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // 2. MAIN TITLE (e.g. الدقلة - ملكة التمور)
                Text(
                    text = displayTitle,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = OasisPrimary,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(10.dp))

                // 3. THREE BADGES ROW: [جودة: ممتاز ⭐] [المزارع: أحمد محمد 👨‍🌾] [الجفرة - هون 📍]
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Badge 1: جودة: ممتاز
                        DetailTagBadge(
                            text = "جودة: ممتاز",
                            icon = {
                                Icon(
                                    imageVector = Icons.Default.StarBorder,
                                    contentDescription = null,
                                    tint = OasisPrimary,
                                    modifier = Modifier.size(15.dp)
                                )
                            }
                        )

                        // Badge 2: المزارع: أحمد محمد
                        DetailTagBadge(
                            text = "المزارع: أحمد محمد",
                            icon = {
                                Icon(
                                    imageVector = Icons.Default.Agriculture,
                                    contentDescription = null,
                                    tint = OasisPrimary,
                                    modifier = Modifier.size(15.dp)
                                )
                            }
                        )

                        // Badge 3: الجفرة - هون
                        DetailTagBadge(
                            text = "الجفرة - هون",
                            icon = {
                                Icon(
                                    imageVector = Icons.Default.LocationOn,
                                    contentDescription = null,
                                    tint = OasisPrimary,
                                    modifier = Modifier.size(15.dp)
                                )
                            }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // 4. SECTION: الوصف (Description)
                Text(
                    text = "الوصف",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = OasisPrimary,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = displayDescription,
                    fontSize = 13.5.sp,
                    fontWeight = FontWeight.Normal,
                    color = OasisPrimary.copy(alpha = 0.9f),
                    textAlign = TextAlign.Center,
                    lineHeight = 21.sp,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )

                Spacer(modifier = Modifier.height(14.dp))

                // 5. STATS ROW: [تاريخ الحصاد: أكتوبر 2024 📅] | [الكمية المتوفرة: 500 كغ 📦]
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Right Block: تاريخ الحصاد
                        Row(
                            modifier = Modifier.weight(1f),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.DateRange,
                                contentDescription = null,
                                tint = OasisPrimary,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Column {
                                Text(
                                    text = "تاريخ الحصاد:",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = OasisPrimary
                                )
                                Text(
                                    text = "أكتوبر 2024",
                                    fontSize = 12.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = OasisPrimary
                                )
                            }
                        }

                        // Divider line
                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .height(36.dp)
                                .background(Color(0xFFC7BBAA))
                        )

                        // Left Block: الكمية المتوفرة
                        Row(
                            modifier = Modifier.weight(1f),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Inventory2,
                                contentDescription = null,
                                tint = OasisPrimary,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Column {
                                Text(
                                    text = "الكمية المتوفرة:",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = OasisPrimary
                                )
                                Text(
                                    text = "500 كغ",
                                    fontSize = 12.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = OasisPrimary
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // 6. SECTION: الفوائد الغذائية (Nutritional Benefits)
                Text(
                    text = "الفوائد الغذائية",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = OasisPrimary,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                // 3 Benefit Pills: [مصدر طاقة طبيعي ⚡] [حديد وبوتاسيوم ✨] [ألياف غذائية 🍃]
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        NutritionalPill(
                            text = "مصدر طاقة طبيعي",
                            icon = Icons.Default.Bolt
                        )
                        NutritionalPill(
                            text = "حديد وبوتاسيوم",
                            icon = Icons.Default.AutoAwesome
                        )
                        NutritionalPill(
                            text = "ألياف غذائية",
                            icon = Icons.Default.Eco
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // 7. ACTION BUTTONS (Stacked Vertically)
                // Button 1: اطلب الآن (Filled Dark Green)
                Button(
                    onClick = {
                        onAddToCart(currentProduct, 5)
                        Toast.makeText(context, "تم تجهيز طلب ${currentProduct.nameAr} بنجاح!", Toast.LENGTH_SHORT).show()
                        onNavigate(AppScreen.ORDER_CHECKOUT)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("btn_order_now"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = OasisPrimary)
                ) {
                    Text(
                        text = "اطلب الآن",
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Button 2: اضف للسلة (Outlined)
                OutlinedButton(
                    onClick = {
                        onAddToCart(currentProduct, 2)
                        Toast.makeText(context, "تمت إضافة 2 كغ من ${currentProduct.nameAr} إلى السلة 🛒", Toast.LENGTH_SHORT).show()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(46.dp)
                        .testTag("btn_add_to_cart"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(containerColor = Color(0xFFFBF9F5)),
                    border = BorderStroke(1.2.dp, OasisPrimary)
                ) {
                    Text(
                        text = "اضف للسلة",
                        color = OasisPrimary,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Button 3: تواصل مع المزارع (Outlined with icon)
                OutlinedButton(
                    onClick = { showContactDialog = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(46.dp)
                        .testTag("btn_contact_farmer"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(containerColor = Color(0xFFFBF9F5)),
                    border = BorderStroke(1.2.dp, OasisPrimary)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "تواصل مع المزارع",
                            color = OasisPrimary,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Chat,
                            contentDescription = "تواصل",
                            tint = OasisPrimary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // 8. SECTION: منتجات ذات صلة (Related Products)
                Text(
                    text = "منتجات ذات صلة",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = OasisPrimary,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(10.dp))

                // 3 Related Product Cards: [الصعيدي] [المجهول] [الخضراي]
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        relatedProducts.forEach { item ->
                            RelatedProductCard(
                                varietyName = item.nameAr,
                                modifier = Modifier.weight(1f),
                                onClick = {
                                    currentProduct = item
                                    Toast.makeText(context, "تم استعراض ${item.nameAr}", Toast.LENGTH_SHORT).show()
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }

            // Farmer Direct Contact Dialog
            if (showContactDialog) {
                AlertDialog(
                    onDismissRequest = { showContactDialog = false },
                    title = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Agriculture,
                                contentDescription = null,
                                tint = OasisPrimary,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "تواصل مع المزارع أحمد محمد",
                                fontWeight = FontWeight.Bold,
                                color = OasisPrimary,
                                fontSize = 16.sp
                            )
                        }
                    },
                    text = {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = "المزرعة: مزارع النخيل العريقة - واحة الجفرة (هون)",
                                fontSize = 13.5.sp,
                                color = OasisPrimary
                            )
                            Text(
                                text = "رقم التواصل المباشر: 091-2345678",
                                fontSize = 13.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = OasisPrimary
                            )
                            Text(
                                text = "يمكنك طلب كميات خاصة أو زيارة المزرعة أثناء موسم الجني لعام 2024.",
                                fontSize = 12.5.sp,
                                color = OasisTextSecondary
                            )
                        }
                    },
                    confirmButton = {
                        Button(
                            onClick = {
                                showContactDialog = false
                                Toast.makeText(context, "جاري فتح محادثة المزارع أحمد محمد...", Toast.LENGTH_SHORT).show()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = OasisPrimary)
                        ) {
                            Text("محادثة واتساب", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = { showContactDialog = false }) {
                            Text("إلغاء", color = OasisPrimary)
                        }
                    }
                )
            }
        }
    }
}

/**
 * Detail Tag Badge for metadata (Quality, Farmer, Origin)
 */
@Composable
private fun DetailTagBadge(
    text: String,
    icon: @Composable () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = Color(0xFFE2EDE2),
        border = BorderStroke(1.dp, Color(0xFFBFD7BF))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 7.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            icon()
            Text(
                text = text,
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Bold,
                color = OasisPrimary
            )
        }
    }
}

/**
 * Nutritional Benefit Pill Chip
 */
@Composable
private fun NutritionalPill(
    text: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = Color(0xFFD6E7D5),
        border = BorderStroke(1.dp, Color(0xFFBFD7BF))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = OasisPrimary,
                modifier = Modifier.size(14.dp)
            )
            Text(
                text = text,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = OasisPrimary
            )
        }
    }
}

/**
 * Related Product Card:
 * Shows a miniature date fruit photo, rounded card with dark green border, and variety name below.
 */
@Composable
private fun RelatedProductCard(
    varietyName: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .height(98.dp)
            .shadow(elevation = 1.dp, shape = RoundedCornerShape(12.dp))
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .testTag("related_product_$varietyName"),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.2.dp, OasisPrimary)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(vertical = 6.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Miniature photo of dates
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_deglet_dates),
                    contentDescription = varietyName,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Text(
                text = varietyName,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = OasisPrimary,
                textAlign = TextAlign.Center,
                maxLines = 1
            )
        }
    }
}
