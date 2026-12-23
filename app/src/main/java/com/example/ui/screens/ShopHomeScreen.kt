package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.SampleData
import com.example.data.model.Product
import com.example.ui.components.CartBottomBar
import com.example.ui.components.CategoryChipRow
import com.example.ui.components.ProductCard
import com.example.ui.components.ProductDetailSheet
import com.example.ui.components.StoreHeaderBar
import com.example.ui.components.StoreHeroBanner
import com.example.ui.theme.KaryanaFooterBg
import com.example.ui.theme.KaryanaGold
import com.example.ui.theme.KaryanaGreenPrimary
import com.example.util.WhatsAppHelper
import com.example.viewmodel.KaryanaUiState
import com.example.viewmodel.KaryanaViewModel

@Composable
fun ShopHomeScreen(
    viewModel: KaryanaViewModel,
    uiState: KaryanaUiState,
    onNavigateToCart: () -> Unit,
    onNavigateToQuickList: () -> Unit,
    onOpenInfoDialog: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var selectedProduct by remember { mutableStateOf<Product?>(null) }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets(0),
        topBar = {
            StoreHeaderBar(
                cartCount = uiState.totalCartCount,
                onCallClick = { WhatsAppHelper.dialPhone(context, SampleData.STORE_PHONE) },
                onInfoClick = onOpenInfoDialog,
                onCartClick = onNavigateToCart
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 158.dp),
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("products_grid"),
                contentPadding = PaddingValues(
                    bottom = if (uiState.totalCartCount > 0) 118.dp else 16.dp
                ),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item(span = { GridItemSpan(maxLineSpan) }) {
                    StoreHeroBanner(
                        onWhatsAppOrderClick = { WhatsAppHelper.openWhatsAppChat(context) },
                        onQuickListClick = onNavigateToQuickList
                    )
                }

                item(span = { GridItemSpan(maxLineSpan) }) {
                    OutlinedTextField(
                        value = uiState.searchQuery,
                        onValueChange = { viewModel.updateSearchQuery(it) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 2.dp)
                            .testTag("search_text_field"),
                        placeholder = {
                            Text(
                                text = "تلاش کریں (Atta, Ghee, Daal, Tea...)",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "Search",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        },
                        trailingIcon = {
                            if (uiState.searchQuery.isNotEmpty()) {
                                IconButton(onClick = { viewModel.updateSearchQuery("") }) {
                                    Icon(
                                        imageVector = Icons.Default.Clear,
                                        contentDescription = "Clear search",
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = KaryanaGreenPrimary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                            focusedContainerColor = MaterialTheme.colorScheme.surface,
                            unfocusedContainerColor = MaterialTheme.colorScheme.surface
                        )
                    )
                }

                item(span = { GridItemSpan(maxLineSpan) }) {
                    CategoryChipRow(
                        selectedCategory = uiState.selectedCategory,
                        onCategorySelected = { viewModel.selectCategory(it) }
                    )
                }

                item(span = { GridItemSpan(maxLineSpan) }) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${uiState.selectedCategory.titleUrdu} (${uiState.selectedCategory.titleEn})",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "${uiState.filteredProducts.size} items",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                if (uiState.filteredProducts.isEmpty()) {
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(40.dp)
                                .testTag("empty_search_state"),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Default.SearchOff,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(48.dp)
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "کوئی چیز نہیں ملی",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "No products matched your search.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                } else {
                    items(
                        items = uiState.filteredProducts,
                        key = { it.id }
                    ) { product ->
                        val cartQty = uiState.cartItems[product.id]?.quantity ?: 0
                        Box(modifier = Modifier.padding(horizontal = 12.dp)) {
                            ProductCard(
                                product = product,
                                cartQuantity = cartQty,
                                onAddToCart = { viewModel.addToCart(product) },
                                onDecrement = { viewModel.decrementFromCart(product) },
                                onProductClick = { selectedProduct = product }
                            )
                        }
                    }
                }

                // Store Footer matching the original HTML .footer { background: #111; color: #fff; text-align: center }
                item(span = { GridItemSpan(maxLineSpan) }) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 12.dp)
                            .background(KaryanaFooterBg)
                            .padding(horizontal = 20.dp, vertical = 22.dp)
                            .testTag("store_footer"),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Faizan Karyana Store - Aludewali",
                            style = MaterialTheme.typography.titleMedium,
                            color = KaryanaGold,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "خالص اشیاء، مناسب ریٹ اور فوری ہوم ڈلیوری",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.85f),
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Phone,
                                contentDescription = null,
                                tint = KaryanaGold,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "${SampleData.STORE_PHONE}  •  ${SampleData.STORE_TIMINGS}",
                                fontSize = 11.sp,
                                color = Color.White.copy(alpha = 0.7f)
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "© 2026 Faizan Karyana Store. All rights reserved.",
                            fontSize = 10.sp,
                            color = Color.White.copy(alpha = 0.5f)
                        )
                    }
                }
            }

            // Floating sticky cart bar docked cleanly at bottom of content (above NavigationBar)
            CartBottomBar(
                cartCount = uiState.totalCartCount,
                subtotalPkr = uiState.subtotalPkr,
                amountNeededForFreeDelivery = uiState.amountNeededForFreeDelivery,
                onViewCartClick = onNavigateToCart,
                modifier = Modifier.align(Alignment.BottomCenter)
            )
        }
    }

    selectedProduct?.let { prod ->
        val qty = uiState.cartItems[prod.id]?.quantity ?: 0
        ProductDetailSheet(
            product = prod,
            cartQuantity = qty,
            onAddToCart = { viewModel.addToCart(prod) },
            onDecrement = { viewModel.decrementFromCart(prod) },
            onDismiss = { selectedProduct = null }
        )
    }
}
