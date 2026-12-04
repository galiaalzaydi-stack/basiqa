package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.AppScreen
import com.example.ui.components.CornerPalmFronds
import com.example.ui.theme.*

enum class UserRoleSelection {
    FARMER,
    CONSUMER,
    DRIVER
}

/**
 * SCREEN 1: Home - Role Selection (الشاشة الرئيسية - اختر نوع الدخول)
 * 100% exact reproduction of the user's reference mockup image:
 * - Clean warm ivory/cream background #F6F1EA
 * - Detailed date palm tree silhouette logo in dark oasis green #1E431D
 * - Brand title "باسقة" in large bold Arabic font
 * - Subtitle "اختر نوع الدخول"
 * - 3 exact white rounded cards with 1.2dp dark green outline:
 *     1. [Green Wheat Badge]   المزارع      >
 *     2. [Green Cart Badge]    المستهلك     >
 *     3. [Green Truck Badge]   السائق       >
 * - Rounded primary button "متابعة" in #1E431D
 * - Footer: "ليس لديك حساب؟ إنشاء حساب جديد" with underline
 */
@Composable
fun Screen1Home(
    onNavigate: (AppScreen) -> Unit,
    onOpenAllScreensGrid: () -> Unit
) {
    var selectedRole by remember { mutableStateOf(UserRoleSelection.FARMER) }
    var showSignUpDialog by remember { mutableStateOf(false) }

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

            // Discreet navigation helper to jump to any of the 9 screens
            IconButton(
                onClick = onOpenAllScreensGrid,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .statusBarsPadding()
                    .padding(top = 8.dp, end = 12.dp)
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.6f))
                    .testTag("open_grid_overview_btn")
            ) {
                Icon(
                    imageVector = Icons.Default.GridView,
                    contentDescription = "استعراض الشاشات الـ 9",
                    tint = OasisPrimary.copy(alpha = 0.7f),
                    modifier = Modifier.size(18.dp)
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .statusBarsPadding()
                    .navigationBarsPadding()
                    .padding(horizontal = 26.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Top Brand & Header Section
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.height(16.dp))

                    // Official Waha Logo (Palm tree above واحة text)
                    Image(
                        painter = painterResource(id = R.drawable.waha_logo),
                        contentDescription = "شعار باسقة",
                        modifier = Modifier
                            .height(115.dp)
                            .aspectRatio(1f / 1.2f, matchHeightConstraintsFirst = true)
                            .testTag("home_palm_tree_logo"),
                        contentScale = androidx.compose.ui.layout.ContentScale.Fit
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Subtitle: اختر نوع الدخول
                    Text(
                        text = "اختر نوع الدخول",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = OasisPrimary,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    // 3 Exact Role Selection Cards
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Card 1: المزارع
                        ExactRoleCard(
                            title = "المزارع",
                            badgeDrawableRes = R.drawable.ic_badge_farmer,
                            isSelected = selectedRole == UserRoleSelection.FARMER,
                            testTag = "role_card_farmer",
                            onClick = { selectedRole = UserRoleSelection.FARMER }
                        )

                        // Card 2: المستهلك
                        ExactRoleCard(
                            title = "المستهلك",
                            badgeDrawableRes = R.drawable.ic_badge_consumer,
                            isSelected = selectedRole == UserRoleSelection.CONSUMER,
                            testTag = "role_card_consumer",
                            onClick = { selectedRole = UserRoleSelection.CONSUMER }
                        )

                        // Card 3: السائق
                        ExactRoleCard(
                            title = "السائق",
                            badgeDrawableRes = R.drawable.ic_badge_driver,
                            isSelected = selectedRole == UserRoleSelection.DRIVER,
                            testTag = "role_card_driver",
                            onClick = { selectedRole = UserRoleSelection.DRIVER }
                        )
                    }
                }

                // Bottom Action Button & Footer
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 28.dp, bottom = 10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Button: متابعة
                    Button(
                        onClick = {
                            when (selectedRole) {
                                UserRoleSelection.FARMER -> onNavigate(AppScreen.FARMER_DASHBOARD)
                                UserRoleSelection.CONSUMER -> onNavigate(AppScreen.CONSUMER_MARKET)
                                UserRoleSelection.DRIVER -> onNavigate(AppScreen.DRIVER_TRACKING)
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(58.dp)
                            .shadow(3.dp, RoundedCornerShape(22.dp))
                            .testTag("btn_continue_role"),
                        shape = RoundedCornerShape(22.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = OasisPrimary
                        )
                    ) {
                        Text(
                            text = "متابعة",
                            fontSize = 23.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    // Footer Link: ليس لديك حساب؟ إنشاء حساب جديد
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null
                            ) { showSignUpDialog = true }
                            .padding(vertical = 4.dp)
                            .testTag("link_create_account")
                    ) {
                        Text(
                            text = "ليس لديك حساب؟ ",
                            fontSize = 14.5.sp,
                            fontWeight = FontWeight.Medium,
                            color = OasisPrimary
                        )
                        Text(
                            text = "إنشاء حساب جديد",
                            fontSize = 14.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = OasisPrimary,
                            textDecoration = TextDecoration.Underline
                        )
                    }
                }
            }
        }
    }

    if (showSignUpDialog) {
        AlertDialog(
            onDismissRequest = { showSignUpDialog = false },
            title = {
                Text(
                    text = "إنشاء حساب جديد في باسقة",
                    fontWeight = FontWeight.Bold,
                    color = OasisPrimary
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "اختر دورك الحالي (${
                            when (selectedRole) {
                                UserRoleSelection.FARMER -> "مزارع"
                                UserRoleSelection.CONSUMER -> "مستهلك"
                                UserRoleSelection.DRIVER -> "سائق"
                            }
                        }) للمتابعة إلى باسقة.",
                        fontSize = 14.sp,
                        color = OasisPrimary
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        showSignUpDialog = false
                        when (selectedRole) {
                            UserRoleSelection.FARMER -> onNavigate(AppScreen.FARMER_DASHBOARD)
                            UserRoleSelection.CONSUMER -> onNavigate(AppScreen.CONSUMER_MARKET)
                            UserRoleSelection.DRIVER -> onNavigate(AppScreen.DRIVER_TRACKING)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = OasisPrimary)
                ) {
                    Text("متابعة")
                }
            },
            dismissButton = {
                TextButton(onClick = { showSignUpDialog = false }) {
                    Text("إلغاء", color = OasisTextMuted)
                }
            },
            containerColor = OasisCardBackground,
            shape = RoundedCornerShape(20.dp)
        )
    }
}

/**
 * Exact Card matching the mockup:
 * - White container with 24.dp rounded corners
 * - Fine dark green outline (#1E431D) with 1.2dp width
 * - Exact horizontal positioning:
 *   [Left: Circular Green Badge] ---- [Center: Arabic Title] ---- [Right: Green Chevron >]
 */
@Composable
fun ExactRoleCard(
    title: String,
    badgeDrawableRes: Int,
    isSelected: Boolean,
    testTag: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(86.dp)
            .shadow(
                elevation = if (isSelected) 4.dp else 1.5.dp,
                shape = RoundedCornerShape(24.dp)
            )
            .clip(RoundedCornerShape(24.dp))
            .clickable { onClick() }
            .testTag(testTag),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(
            width = if (isSelected) 1.8.dp else 1.2.dp,
            color = OasisPrimary
        )
    ) {
        // Enforce LTR positioning for the 3 visual columns inside the card:
        // Column 1 (Left): Green badge icon
        // Column 2 (Center): Arabic text centered
        // Column 3 (Right): Green chevron '>'
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Left: Circular Badge (48dp x 48dp)
                Image(
                    painter = painterResource(id = badgeDrawableRes),
                    contentDescription = null,
                    modifier = Modifier.size(48.dp)
                )

                // Center: Role title
                Text(
                    text = title,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = OasisPrimary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(1f)
                )

                // Right: Chevron >
                Icon(
                    painter = painterResource(id = R.drawable.ic_card_chevron),
                    contentDescription = null,
                    tint = OasisPrimary,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}
