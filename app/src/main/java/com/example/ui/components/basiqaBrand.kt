package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.*

/**
 * Official basiqa Logo with Palm Tree above Arabic text باسقة
 * Using the authentic official logo asset (assets/logo/basiqa_logo.png / R.drawable.basiqa_logo)
 * - Aspect ratio 1:1.2 (palm tree above text باسقة), centered
 * - Original colors #2D5A27 dark green
 * - Transparent background
 */
@Composable
fun basiqaOfficialLogo(
    modifier: Modifier = Modifier,
    height: Dp = 40.dp
) {
    Image(
        painter = painterResource(id = R.drawable.basiqa_logo),
        contentDescription = "شعار باسقة",
        modifier = modifier
            .height(height)
            .aspectRatio(1f / 1.2f, matchHeightConstraintsFirst = true)
            .testTag("basiqa_official_logo"),
        contentScale = ContentScale.Fit
    )
}

/**
 * Exact Palm Tree Emblem from reference image:
 * Detailed date palm tree silhouette with cascading curved fronds,
 * segmented trunk, and ground line base in #1E431D / #2D5A27.
 */
@Composable
fun basiqaPalmIcon(
    modifier: Modifier = Modifier,
    color: Color = OasisPrimary,
    size: Dp = 64.dp
) {
    Image(
        painter = painterResource(id = R.drawable.basiqa_logo),
        contentDescription = "شعار باسقة",
        modifier = modifier
            .size(size)
            .testTag("basiqa_palm_tree_emblem"),
        contentScale = ContentScale.Fit
    )
}

/**
 * Circular Farmer Wheat/Spike emblem matching reference image
 */
@Composable
fun FarmerRoleIcon(modifier: Modifier = Modifier, size: Dp = 48.dp) {
    Image(
        painter = painterResource(id = R.drawable.ic_badge_farmer),
        contentDescription = "المزارع",
        modifier = modifier.size(size)
    )
}

/**
 * Circular Consumer Shopping Cart emblem matching reference image
 */
@Composable
fun ConsumerRoleIcon(modifier: Modifier = Modifier, size: Dp = 48.dp) {
    Image(
        painter = painterResource(id = R.drawable.ic_badge_consumer),
        contentDescription = "المستهلك",
        modifier = modifier.size(size)
    )
}

/**
 * Circular Driver Delivery Truck emblem matching reference image
 */
@Composable
fun DriverRoleIcon(modifier: Modifier = Modifier, size: Dp = 48.dp) {
    Image(
        painter = painterResource(id = R.drawable.ic_badge_driver),
        contentDescription = "السائق",
        modifier = modifier.size(size)
    )
}

/**
 * basiqa Brand Logo with official logo image
 */
@Composable
fun basiqaLogo(
    modifier: Modifier = Modifier,
    textColor: Color = OasisPrimary,
    iconColor: Color = OasisPrimary,
    showText: Boolean = true,
    fontSize: TextUnit = 22.sp
) {
    if (showText) {
        // Full official logo with palm tree and text باسقة
        Image(
            painter = painterResource(id = R.drawable.basiqa_logo),
            contentDescription = "شعار باسقة",
            modifier = modifier
                .height(40.dp)
                .aspectRatio(1f / 1.2f, matchHeightConstraintsFirst = true)
                .testTag("basiqa_brand_logo"),
            contentScale = ContentScale.Fit
        )
    } else {
        // Emblem only
        Image(
            painter = painterResource(id = R.drawable_basiqa_logo),
            contentDescription = "شعار باسقة",
            modifier = modifier
                .size(32.dp)
                .testTag("basiqa_brand_logo"),
            contentScale = ContentScale.Fit
        )
    }
}

/**
 * Palm leaf watermark in screen corners
 */
@Composable
fun PalmWatermark(
    modifier: Modifier = Modifier,
    tint: Color = OasisPrimary.copy(alpha = 0.05f)
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        for (i in 0..4) {
            val angleRatio = i / 4f
            val frondPath = Path().apply {
                moveTo(w, 0f)
                val ctrlX = w * (0.3f + angleRatio * 0.4f)
                val ctrlY = h * (0.2f + (1f - angleRatio) * 0.6f)
                val endX = w * (angleRatio * 0.6f)
                val endY = h * (0.4f + angleRatio * 0.5f)
                quadraticTo(ctrlX, ctrlY, endX, endY)
            }
            drawPath(
                path = frondPath,
                color = tint,
                style = Stroke(width = 2.5f, cap = StrokeCap.Round)
            )
        }
    }
}

/**
 * Clean Top Bar for inner screens
 */
@Composable
fun basiqaHeaderBar(
    title: String? = null,
    showBack: Boolean = false,
    onBack: (() -> Unit)? = null,
    onOpenAllScreensGrid: (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {}
) {
    Surface(
        color = OasisCardBackground,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("basiqa_header_bar"),
        shadowElevation = 2.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Right side (in RTL): Back or Logo
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (showBack && onBack != null) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(OasisCardSoft)
                            .testTag("header_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "رجوع",
                            tint = OasisPrimary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                if (title != null) {
                    Text(
                        text = title,
                        color = OasisPrimary,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                } else {
                    basiqaLogo(fontSize = 20.sp)
                }
            }

            // Left side (in RTL): Action icons (Grid overview, Notifications, Profile)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                actions()

                if (onOpenAllScreensGrid != null) {
                    IconButton(
                        onClick = onOpenAllScreensGrid,
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(OasisCardSoft)
                            .testTag("grid_screens_switcher_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.GridView,
                            contentDescription = "شبكة الشاشات الـ 9",
                            tint = OasisPrimary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }
    }
}

/**
 * Signature Curved Top-Left Dark Green Ribbon on basiqa cards
 */
@Composable
fun CornerRibbonAccent(
    modifier: Modifier = Modifier,
    color: Color = OasisPrimary
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        val ribbonPath = Path().apply {
            moveTo(0f, 0f)
            lineTo(w, 0f)
            quadraticTo(w * 0.15f, h * 0.45f, 0f, h)
            close()
        }
        drawPath(path = ribbonPath, color = color)
    }
}

/**
 * Delicate artistic palm fronds for screen corner watermarks
 */
@Composable
fun CornerPalmFronds(
    modifier: Modifier = Modifier,
    isTopLeft: Boolean
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val frondColor = OasisPrimary.copy(alpha = 0.10f)

        val originX = if (isTopLeft) 0f else w
        val originY = if (isTopLeft) 0f else h

        for (i in 0..5) {
            val progress = i / 5f
            val targetX = if (isTopLeft) {
                w * (0.3f + progress * 0.65f)
            } else {
                w * (0.7f - progress * 0.65f)
            }
            val targetY = if (isTopLeft) {
                h * (0.85f - progress * 0.5f)
            } else {
                h * (0.15f + progress * 0.5f)
            }

            val ctrlX = if (isTopLeft) w * 0.4f else w * 0.6f
            val ctrlY = if (isTopLeft) h * 0.3f else h * 0.7f

            val p = Path().apply {
                moveTo(originX, originY)
                quadraticTo(ctrlX, ctrlY, targetX, targetY)
            }

            drawPath(
                path = p,
                color = frondColor,
                style = androidx.compose.ui.graphics.drawscope.Stroke(
                    width = 2.2f,
                    cap = StrokeCap.Round
                )
            )

            // Feathered leaflets
            for (step in 1..7) {
                val t = step / 8f
                val fx = (1 - t) * (1 - t) * originX + 2 * (1 - t) * t * ctrlX + t * t * targetX
                val fy = (1 - t) * (1 - t) * originY + 2 * (1 - t) * t * ctrlY + t * t * targetY

                val leafDir = if (isTopLeft) 1f else -1f
                val leafPath = Path().apply {
                    moveTo(fx, fy)
                    lineTo(fx + leafDir * (w * 0.05f), fy + (h * 0.04f))
                }
                drawPath(
                    path = leafPath,
                    color = frondColor,
                    style = androidx.compose.ui.graphics.drawscope.Stroke(
                        width = 1.6f,
                        cap = StrokeCap.Round
                    )
                )
            }
        }
    }
}
