package com.example

import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.Order
import com.example.ui.components.ReceiptDialog
import com.example.ui.components.StoreInfoDialog
import com.example.ui.screens.AboutStoreScreen
import com.example.ui.screens.CartScreen
import com.example.ui.screens.OrdersAndKhataScreen
import com.example.ui.screens.QuickListScreen
import com.example.ui.screens.ShopHomeScreen
import com.example.ui.theme.FaizanKaryanaTheme
import com.example.ui.theme.KaryanaGold
import com.example.ui.theme.KaryanaGreenDark
import com.example.viewmodel.KaryanaViewModel

enum class MainTab(
    val titleUrdu: String,
    val titleEn: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
) {
    SHOP(
        titleUrdu = "دکان",
        titleEn = "Shop",
        selectedIcon = Icons.Filled.Storefront,
        unselectedIcon = Icons.Outlined.Storefront,
        testTag = "nav_shop"
    ),
    QUICK_LIST(
        titleUrdu = "پرچی",
        titleEn = "Parchi",
        selectedIcon = Icons.Filled.Description,
        unselectedIcon = Icons.Outlined.Description,
        testTag = "nav_parchi"
    ),
    CART(
        titleUrdu = "ٹوکری",
        titleEn = "Cart",
        selectedIcon = Icons.Filled.ShoppingBag,
        unselectedIcon = Icons.Outlined.ShoppingBag,
        testTag = "nav_cart"
    ),
    KHATA(
        titleUrdu = "کھاتہ",
        titleEn = "Orders & Khata",
        selectedIcon = Icons.Filled.MenuBook,
        unselectedIcon = Icons.Outlined.MenuBook,
        testTag = "nav_khata"
    ),
    ABOUT(
        titleUrdu = "سٹور",
        titleEn = "About",
        selectedIcon = Icons.Filled.Info,
        unselectedIcon = Icons.Outlined.Info,
        testTag = "nav_about"
    )
}

class MainActivity : ComponentActivity() {
    private val viewModel: KaryanaViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT)
        )
        setContent {
            FaizanKaryanaTheme {
                MainAppContent(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun MainAppContent(viewModel: KaryanaViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var currentTab by remember { mutableStateOf(MainTab.SHOP) }
    var showInfoDialog by remember { mutableStateOf(false) }
    var viewingReceiptOrder by remember { mutableStateOf<Order?>(null) }

    if (currentTab != MainTab.SHOP) {
        BackHandler { currentTab = MainTab.SHOP }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets(0),
        bottomBar = {
            NavigationBar(
                containerColor = KaryanaGreenDark,
                contentColor = Color.White,
                modifier = Modifier.testTag("main_navigation_bar")
            ) {
                MainTab.entries.forEach { tab ->
                    val isSelected = currentTab == tab

                    NavigationBarItem(
                        selected = isSelected,
                        onClick = { currentTab = tab },
                        modifier = Modifier.testTag(tab.testTag),
                        icon = {
                            if (tab == MainTab.CART && uiState.totalCartCount > 0) {
                                BadgedBox(
                                    badge = {
                                        Badge(
                                            containerColor = KaryanaGold,
                                            contentColor = Color.Black
                                        ) {
                                            Text(
                                                text = uiState.totalCartCount.toString(),
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                ) {
                                    Icon(
                                        imageVector = if (isSelected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.titleEn,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                            } else {
                                Icon(
                                    imageVector = if (isSelected) tab.selectedIcon else tab.unselectedIcon,
                                    contentDescription = tab.titleEn,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        },
                        label = {
                            Text(
                                text = tab.titleUrdu,
                                fontSize = 11.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = KaryanaGreenDark,
                            selectedTextColor = KaryanaGold,
                            indicatorColor = KaryanaGold,
                            unselectedIconColor = Color.White.copy(alpha = 0.72f),
                            unselectedTextColor = Color.White.copy(alpha = 0.72f)
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        Crossfade(
            targetState = currentTab,
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = innerPadding.calculateBottomPadding()),
            label = "tab_crossfade"
        ) { tab ->
            when (tab) {
                MainTab.SHOP -> ShopHomeScreen(
                    viewModel = viewModel,
                    uiState = uiState,
                    onNavigateToCart = { currentTab = MainTab.CART },
                    onNavigateToQuickList = { currentTab = MainTab.QUICK_LIST },
                    onOpenInfoDialog = { showInfoDialog = true }
                )

                MainTab.QUICK_LIST -> QuickListScreen(
                    viewModel = viewModel,
                    uiState = uiState,
                    onNavigateBack = { currentTab = MainTab.SHOP }
                )

                MainTab.CART -> CartScreen(
                    viewModel = viewModel,
                    uiState = uiState,
                    onNavigateBack = { currentTab = MainTab.SHOP }
                )

                MainTab.KHATA -> OrdersAndKhataScreen(
                    viewModel = viewModel,
                    uiState = uiState,
                    onViewReceipt = { viewingReceiptOrder = it }
                )

                MainTab.ABOUT -> AboutStoreScreen()
            }
        }
    }

    if (showInfoDialog) {
        StoreInfoDialog(
            onDismiss = { showInfoDialog = false }
        )
    }

    uiState.lastPlacedOrder?.let { order ->
        ReceiptDialog(
            order = order,
            onDismiss = { viewModel.dismissLastPlacedOrder() }
        )
    }

    viewingReceiptOrder?.let { order ->
        ReceiptDialog(
            order = order,
            onDismiss = { viewingReceiptOrder = null }
        )
    }
}
