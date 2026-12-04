package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.data.AppScreen
import com.example.data.DateProduct
import com.example.data.OrderDetails
import com.example.data.SampleDataProvider
import com.example.ui.components.PosterGridSheet
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.OasisBackground

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = OasisBackground
                ) {
                    WahaApp()
                }
            }
        }
    }
}

@Composable
fun WahaApp() {
    var currentScreen by remember { mutableStateOf(AppScreen.HOME) }
    var screenHistory by remember { mutableStateOf(listOf<AppScreen>()) }
    var showPosterGridModal by remember { mutableStateOf(false) }

    var selectedProduct by remember { mutableStateOf(SampleDataProvider.dateProducts[0]) }
    var cartItems by remember { mutableStateOf(mutableMapOf<String, Int>()) }
    val cartTotalCount = cartItems.values.sum()

    var orderDetails by remember {
        mutableStateOf(
            OrderDetails(
                orderId = "#WH-10482",
                productName = "تمور الدقلة",
                quantityKg = 2,
                unitPriceDinar = 12.0,
                deliveryFeeDinar = 5.0,
                paymentMethod = "الدفع عند الاستلام",
                deliveryWindow = "10:00 - 14:00",
                customerName = "أحمد محمد",
                customerAddress = "طرابلس - حي الأندلس",
                distanceCompletedKm = 120,
                distanceRemainingKm = 45,
                timeRemainingMinutes = 40
            )
        )
    }

    fun navigateTo(screen: AppScreen) {
        if (screen != currentScreen) {
            screenHistory = screenHistory + currentScreen
            currentScreen = screen
        }
    }

    fun navigateBack() {
        if (screenHistory.isNotEmpty()) {
            val prev = screenHistory.last()
            screenHistory = screenHistory.dropLast(1)
            currentScreen = prev
        } else if (currentScreen != AppScreen.HOME) {
            currentScreen = AppScreen.HOME
        }
    }

    BackHandler(enabled = currentScreen != AppScreen.HOME) {
        navigateBack()
    }

    AnimatedContent(
        targetState = currentScreen,
        transitionSpec = { fadeIn() togetherWith fadeOut() },
        label = "screen_transition"
    ) { screen ->
        when (screen) {
            AppScreen.HOME -> Screen1Home(
                onNavigate = { navigateTo(it) },
                onOpenAllScreensGrid = { showPosterGridModal = true }
            )

            AppScreen.FARMER_DASHBOARD -> ScreenFarmerDashboard(
                onNavigate = { navigateTo(it) },
                onBack = { navigateBack() },
                onOpenAllScreensGrid = { showPosterGridModal = true }
            )

            AppScreen.FARMER_PROFILE -> Screen2FarmerProfile(
                onNavigate = { navigateTo(it) },
                onBack = { navigateBack() },
                onOpenAllScreensGrid = { showPosterGridModal = true }
            )

            AppScreen.FARMER_FINANCIALS -> Screen3FarmerFinancials(
                onNavigate = { navigateTo(it) },
                onBack = { navigateBack() },
                onOpenAllScreensGrid = { showPosterGridModal = true }
            )

            AppScreen.SMART_CALCULATOR -> Screen4SmartCalculator(
                onNavigate = { navigateTo(it) },
                onBack = { navigateBack() },
                onOpenAllScreensGrid = { showPosterGridModal = true }
            )

            AppScreen.WEATHER_ALERTS -> Screen5WeatherAlerts(
                onNavigate = { navigateTo(it) },
                onBack = { navigateBack() },
                onOpenAllScreensGrid = { showPosterGridModal = true }
            )

            AppScreen.CONSUMER_MARKET -> Screen6ConsumerMarket(
                onNavigate = { navigateTo(it) },
                onSelectProduct = { selectedProduct = it },
                cartItemCount = cartTotalCount,
                onAddToCart = { prod ->
                    val cur = cartItems[prod.id] ?: 0
                    val newMap = HashMap(cartItems)
                    newMap[prod.id] = cur + 1
                    cartItems = newMap
                },
                onBack = { navigateBack() },
                onOpenAllScreensGrid = { showPosterGridModal = true }
            )

            AppScreen.PRODUCT_DETAILS -> Screen7ProductDetails(
                product = selectedProduct,
                onNavigate = { navigateTo(it) },
                onAddToCart = { prod, qty ->
                    val cur = cartItems[prod.id] ?: 0
                    val newMap = HashMap(cartItems)
                    newMap[prod.id] = cur + qty
                    cartItems = newMap
                    orderDetails = orderDetails.copy(
                        productName = "تمور ${prod.nameAr}",
                        quantityKg = qty,
                        unitPriceDinar = prod.priceDinar
                    )
                },
                onBack = { navigateBack() },
                onOpenAllScreensGrid = { showPosterGridModal = true }
            )

            AppScreen.ORDER_CHECKOUT -> Screen8OrderCheckout(
                orderDetails = orderDetails,
                onNavigate = { navigateTo(it) },
                onBack = { navigateBack() },
                onOpenAllScreensGrid = { showPosterGridModal = true }
            )

            AppScreen.DRIVER_TRACKING -> Screen9DriverTracking(
                orderDetails = orderDetails,
                onNavigate = { navigateTo(it) },
                onBack = { navigateBack() },
                onOpenAllScreensGrid = { showPosterGridModal = true }
            )
        }
    }

    // Modal Grid of all 9 screens matching the poster
    if (showPosterGridModal) {
        PosterGridSheet(
            currentScreen = currentScreen,
            onSelectScreen = { selected ->
                navigateTo(selected)
            },
            onDismiss = { showPosterGridModal = false }
        )
    }
}
