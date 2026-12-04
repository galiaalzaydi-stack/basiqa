package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AppScreen
import com.example.ui.theme.*

data class PosterScreenMeta(
    val screen: AppScreen,
    val numberStr: String,
    val titleAr: String,
    val sectionName: String,
    val icon: ImageVector
)

val posterScreensList = listOf(
    PosterScreenMeta(AppScreen.HOME, "1", "الشاشة الرئيسية", "اختيار الدور", Icons.Default.Home),
    PosterScreenMeta(AppScreen.FARMER_DASHBOARD, "★", "واجهة المزارع", "مسار المزارع", Icons.Default.Dashboard),
    PosterScreenMeta(AppScreen.FARMER_PROFILE, "2", "الملف الزراعي", "مسار المزارع", Icons.Default.Agriculture),
    PosterScreenMeta(AppScreen.FARMER_FINANCIALS, "3", "السجل المالي", "مسار المزارع", Icons.Default.AccountBalanceWallet),
    PosterScreenMeta(AppScreen.SMART_CALCULATOR, "4", "الحاسبة الذكية", "مسار المزارع", Icons.Default.Calculate),
    PosterScreenMeta(AppScreen.WEATHER_ALERTS, "5", "تنبيهات الطقس", "مسار المزارع", Icons.Default.WbSunny),
    PosterScreenMeta(AppScreen.CONSUMER_MARKET, "6", "سوق المستهلك", "مسار المستهلك", Icons.Default.ShoppingCart),
    PosterScreenMeta(AppScreen.PRODUCT_DETAILS, "7", "تفاصيل المنتج", "مسار المستهلك", Icons.Default.Info),
    PosterScreenMeta(AppScreen.ORDER_CHECKOUT, "8", "إتمام الطلب", "مسار المستهلك", Icons.Default.CheckCircle),
    PosterScreenMeta(AppScreen.DRIVER_TRACKING, "9", "لوحة السائق", "مسار السائق", Icons.Default.LocalShipping)
)

/**
 * Modal bottom sheet presenting all 9 screens exactly as laid out in the poster grid
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PosterGridSheet(
    currentScreen: AppScreen,
    onSelectScreen: (AppScreen) -> Unit,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = OasisBackground,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
        dragHandle = {
            BottomSheetDefaults.DragHandle(color = OasisPrimaryLight)
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 8.dp)
                .navigationBarsPadding()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    androidx.compose.foundation.Image(
                        painter = androidx.compose.ui.res.painterResource(id = com.example.R.drawable.waha_logo),
                        contentDescription = "شعار باسقة",
                        modifier = Modifier
                            .height(32.dp)
                            .aspectRatio(1f / 1.2f, matchHeightConstraintsFirst = true),
                        contentScale = androidx.compose.ui.layout.ContentScale.Fit
                    )
                    Column {
                        Text(
                            text = "شبكة بوستر الشاشات الـ 9",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = OasisPrimary
                        )
                        Text(
                            text = "تطبيق باسقة • دورة كاملة من المزرعة إلى المستهلك",
                            fontSize = 12.sp,
                            color = OasisTextSecondary
                        )
                    }
                }

                IconButton(onClick = onDismiss) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "إغلاق",
                        tint = OasisTextSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 380.dp)
                    .testTag("poster_grid_sheet_items")
            ) {
                items(posterScreensList) { meta ->
                    val isCurrent = meta.screen == currentScreen

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable {
                                onSelectScreen(meta.screen)
                                onDismiss()
                            },
                        colors = CardDefaults.cardColors(
                            containerColor = if (isCurrent) OasisPrimary else OasisCardBackground
                        ),
                        shape = RoundedCornerShape(16.dp),
                        elevation = CardDefaults.cardElevation(if (isCurrent) 4.dp else 1.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 12.dp, horizontal = 6.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Surface(
                                color = if (isCurrent) OasisTextLight.copy(alpha = 0.2f) else OasisAccent,
                                shape = CircleShape,
                                modifier = Modifier.size(34.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = meta.icon,
                                        contentDescription = null,
                                        tint = if (isCurrent) OasisTextLight else OasisPrimary,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = "(${meta.numberStr})",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isCurrent) OasisAccent else OasisPrimaryLight
                            )

                            Text(
                                text = meta.titleAr,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isCurrent) OasisTextLight else OasisTextPrimary,
                                textAlign = TextAlign.Center,
                                maxLines = 2
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
