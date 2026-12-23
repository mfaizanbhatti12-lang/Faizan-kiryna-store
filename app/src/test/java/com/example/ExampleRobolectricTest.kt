package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.SampleData
import com.example.data.model.Category
import com.example.viewmodel.KaryanaViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("Faizan Karyana", appName)
  }

  @Test
  fun `cart and order calculation test`() {
    val viewModel = KaryanaViewModel()
    val product = SampleData.initialProducts.first()

    viewModel.addToCart(product)
    val state = viewModel.uiState.value

    assertEquals(1, state.totalCartCount)
    assertEquals(product.pricePkr, state.subtotalPkr, 0.01)

    val order = viewModel.placeOrder()
    assertNotNull(order)
    assertEquals(0, viewModel.uiState.value.totalCartCount)
    assertEquals(1, viewModel.uiState.value.orders.size)
  }
}
