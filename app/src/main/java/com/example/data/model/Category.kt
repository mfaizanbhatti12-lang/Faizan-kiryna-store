package com.example.data.model

import androidx.annotation.DrawableRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CleaningServices
import androidx.compose.material.icons.filled.Coffee
import androidx.compose.material.icons.filled.Egg
import androidx.compose.material.icons.filled.Grain
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.Opacity
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.R

enum class Category(
    val titleEn: String,
    val titleUrdu: String,
    val icon: ImageVector,
    val description: String,
    @DrawableRes val imageRes: Int
) {
    ALL(
        titleEn = "All Items",
        titleUrdu = "تمام اشیاء",
        icon = Icons.Default.Storefront,
        description = "Everything in store",
        imageRes = R.drawable.img_store_hero
    ),
    DEALS(
        titleEn = "Special Deals",
        titleUrdu = "خاص آفرز",
        icon = Icons.Default.LocalOffer,
        description = "Discounted bundles & daily specials",
        imageRes = R.drawable.img_store_hero
    ),
    GRAINS_FLOUR(
        titleEn = "Atta & Rice",
        titleUrdu = "آٹا اور چاول",
        icon = Icons.Default.Grain,
        description = "Chakki Atta, Basmati rice & grains",
        imageRes = R.drawable.img_cat_staples
    ),
    GHEE_OIL(
        titleEn = "Ghee & Oil",
        titleUrdu = "گھی اور کوکنگ آئل",
        icon = Icons.Default.Opacity,
        description = "Dalda, Sufi, Habib & Pure Desi Ghee",
        imageRes = R.drawable.img_cat_oil_spices
    ),
    PULSES_DAAL(
        titleEn = "Daal & Pulses",
        titleUrdu = "دالیں اور چنے",
        icon = Icons.Default.Restaurant,
        description = "Chana, Moong, Masoor, Mash & Kabuli",
        imageRes = R.drawable.img_cat_staples
    ),
    SPICES_MASALA(
        titleEn = "Spices & Salt",
        titleUrdu = "مصالحہ جات",
        icon = Icons.Default.Spa,
        description = "National masala, haldi, mirch & salt",
        imageRes = R.drawable.img_cat_oil_spices
    ),
    TEA_SUGAR(
        titleEn = "Tea & Sugar",
        titleUrdu = "چائے اور چینی",
        icon = Icons.Default.Coffee,
        description = "Tapal, Lipton, sugar & natural jaggery (gur)",
        imageRes = R.drawable.img_cat_oil_spices
    ),
    DAIRY_BAKERY(
        titleEn = "Dairy & Bakery",
        titleUrdu = "دودھ، انڈے، بیکری",
        icon = Icons.Default.Egg,
        description = "Olpers, MilkPak, fresh eggs & bread",
        imageRes = R.drawable.img_cat_daily_home
    ),
    CLEANING_HOME(
        titleEn = "Cleaning & Soap",
        titleUrdu = "صفائی اور صابن",
        icon = Icons.Default.CleaningServices,
        description = "Surf Excel, Ariel, soap & dishwash",
        imageRes = R.drawable.img_cat_daily_home
    )
}
