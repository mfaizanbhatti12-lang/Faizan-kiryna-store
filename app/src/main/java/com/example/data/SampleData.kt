package com.example.data

import com.example.data.model.Category
import com.example.data.model.KhataEntry
import com.example.data.model.Product

object SampleData {
    const val STORE_NAME = "Faizan Karyana Store"
    const val STORE_LOCATION = "Aludewali, District Gujrat / Punjab"
    const val STORE_PHONE = "+92 370 6423880"
    const val STORE_WHATSAPP = "923706423880" // Digits only without '+' for wa.me links
    const val OWNER_NAME = "M. Faizan Bhatti"
    const val STORE_TIMINGS = "8:00 AM – 10:30 PM (Daily)"
    const val FREE_DELIVERY_THRESHOLD = 1000.0
    const val STANDARD_DELIVERY_FEE = 60.0

    val initialProducts = listOf(
        // ATTA & RICE
        Product(
            id = "p_atta_10kg",
            nameEn = "Chakki Fresh Whole Wheat Atta",
            nameUrdu = "چکی کا تازہ آٹا",
            category = Category.GRAINS_FLOUR,
            pricePkr = 1420.0,
            originalPricePkr = 1500.0,
            unit = "10 kg Bag",
            description = "100% pure stone-ground whole wheat flour. Soft roti guarantee with rich natural fiber.",
            isSpecialDeal = true,
            isPopular = true
        ),
        Product(
            id = "p_atta_20kg",
            nameEn = "Chakki Fresh Atta 20kg",
            nameUrdu = "چکی آٹا 20 کلو تھیلا",
            category = Category.GRAINS_FLOUR,
            pricePkr = 2780.0,
            originalPricePkr = 2950.0,
            unit = "20 kg Bag",
            description = "Family economy pack. Pure wholesome chakki wheat with no chemicals or whitening.",
            isPopular = true
        ),
        Product(
            id = "p_rice_super_basmati",
            nameEn = "Super Kernel Basmati Rice",
            nameUrdu = "سپر کرنل باسمتی چاول",
            category = Category.GRAINS_FLOUR,
            pricePkr = 340.0,
            unit = "1 kg Pack",
            description = "Aromatic extra long grain aged basmati rice. Ideal for biryani and pulao.",
            isPopular = true
        ),
        Product(
            id = "p_rice_sella",
            nameEn = "Kainat Sella Steam Rice",
            nameUrdu = "کائنات سیلہ چاول",
            category = Category.GRAINS_FLOUR,
            pricePkr = 320.0,
            unit = "1 kg Pack",
            description = "Double steam high quality sella rice. Long non-sticky grains.",
            isPopular = false
        ),
        Product(
            id = "p_maida_suji",
            nameEn = "Fine Maida & Suji Combo",
            nameUrdu = "میدہ اور سوجی",
            category = Category.GRAINS_FLOUR,
            pricePkr = 175.0,
            unit = "1 kg Pack",
            description = "Refined white flour (maida) and fresh suji for halwa and bakery.",
            isPopular = false
        ),

        // GHEE & COOKING OIL
        Product(
            id = "p_dalda_ghee_1kg",
            nameEn = "Dalda Banaspati Ghee",
            nameUrdu = "ڈالڈا بناسپتی گھی",
            category = Category.GHEE_OIL,
            pricePkr = 525.0,
            originalPricePkr = 550.0,
            unit = "1 kg Pouch",
            description = "Rich aroma and traditional taste fortified with Vitamins A & D.",
            isSpecialDeal = true,
            isPopular = true
        ),
        Product(
            id = "p_habib_oil_1l",
            nameEn = "Habib Cooking Oil",
            nameUrdu = "حبیب کوکنگ آئل",
            category = Category.GHEE_OIL,
            pricePkr = 540.0,
            unit = "1 Litre Pouch",
            description = "100% pure cooking oil with zero cholesterol and natural antioxidants.",
            isPopular = true
        ),
        Product(
            id = "p_sufi_banaspati",
            nameEn = "Sufi Banaspati Ghee",
            nameUrdu = "صوفی بناسپتی گھی",
            category = Category.GHEE_OIL,
            pricePkr = 515.0,
            unit = "1 kg Pouch",
            description = "Premium vegetable banaspati ghee for rich Pakistani curries.",
            isPopular = false
        ),
        Product(
            id = "p_desi_ghee_pure",
            nameEn = "Pure Village Desi Ghee (خالص دیسی)",
            nameUrdu = "خالص دیسی گھی",
            category = Category.GHEE_OIL,
            pricePkr = 2350.0,
            originalPricePkr = 2500.0,
            unit = "1 kg Jar",
            description = "Freshly prepared village butter desi ghee from local Aludewali dairy cows and buffaloes.",
            isSpecialDeal = true,
            isPopular = true
        ),

        // DAAL & PULSES
        Product(
            id = "p_daal_chana",
            nameEn = "Daal Chana Special",
            nameUrdu = "دال چنا موٹی",
            category = Category.PULSES_DAAL,
            pricePkr = 260.0,
            unit = "1 kg Pack",
            description = "Clean, unpolished yellow split chickpeas. Quick cooking and flavorful.",
            isPopular = true
        ),
        Product(
            id = "p_daal_moong",
            nameEn = "Daal Moong Dhuli (Washed)",
            nameUrdu = "دال مونگ دھلی",
            category = Category.PULSES_DAAL,
            pricePkr = 290.0,
            unit = "1 kg Pack",
            description = "Easy to digest, nutritious yellow moong lentils.",
            isPopular = true
        ),
        Product(
            id = "p_daal_masoor",
            nameEn = "Daal Masoor Red Lentils",
            nameUrdu = "دال مسور سرخ",
            category = Category.PULSES_DAAL,
            pricePkr = 280.0,
            unit = "1 kg Pack",
            description = "Selected red lentils cleaned free from stones and husk.",
            isPopular = false
        ),
        Product(
            id = "p_daal_mash",
            nameEn = "Daal Mash Dhuli (Urad)",
            nameUrdu = "دال ماش دھلی",
            category = Category.PULSES_DAAL,
            pricePkr = 460.0,
            originalPricePkr = 490.0,
            unit = "1 kg Pack",
            description = "Super quality white mash daal for creamy fry daal recipes.",
            isPopular = true
        ),
        Product(
            id = "p_white_chana",
            nameEn = "Kabuli Chana (White)",
            nameUrdu = "سفید چنے کابلی",
            category = Category.PULSES_DAAL,
            pricePkr = 380.0,
            unit = "1 kg Pack",
            description = "Large bold white chickpeas for chana chaat and Lahori murgh chana.",
            isPopular = true
        ),
        Product(
            id = "p_kala_chana",
            nameEn = "Kala Chana (Desi)",
            nameUrdu = "کالا چنا دیسی",
            category = Category.PULSES_DAAL,
            pricePkr = 250.0,
            unit = "1 kg Pack",
            description = "Protein-packed authentic desi black chickpeas.",
            isPopular = false
        ),

        // SPICES & MASALA
        Product(
            id = "p_shan_biryani",
            nameEn = "Shan Bombay Biryani Masala",
            nameUrdu = "شان بمبئی بریانی مصالحہ",
            category = Category.SPICES_MASALA,
            pricePkr = 110.0,
            unit = "50g Box",
            description = "Original aromatic spice mix for classic spicy layered biryani.",
            isPopular = true
        ),
        Product(
            id = "p_national_korma",
            nameEn = "National Qorma Recipe Masala",
            nameUrdu = "نیشنل قورمہ مصالحہ",
            category = Category.SPICES_MASALA,
            pricePkr = 110.0,
            unit = "50g Box",
            description = "Perfect blend of rich spices for royal chicken or mutton korma.",
            isPopular = false
        ),
        Product(
            id = "p_lal_mirch",
            nameEn = "Pure Red Chilli Powder (لال مرچ)",
            nameUrdu = "پسی ہوئی سرخ مرچ",
            category = Category.SPICES_MASALA,
            pricePkr = 230.0,
            unit = "250g Pouch",
            description = "Sun-dried ground red chillies without any artificial color.",
            isPopular = true
        ),
        Product(
            id = "p_haldi_powder",
            nameEn = "Turmeric Powder (ہلدی پاؤڈر)",
            nameUrdu = "خالص ہلدی پاؤڈر",
            category = Category.SPICES_MASALA,
            pricePkr = 190.0,
            unit = "250g Pouch",
            description = "100% natural aromatic haldi for golden curries and health.",
            isPopular = false
        ),
        Product(
            id = "p_pink_salt",
            nameEn = "Khewra Pink Rock Salt",
            nameUrdu = "کھیوڑہ گلابی نمک",
            category = Category.SPICES_MASALA,
            pricePkr = 75.0,
            unit = "800g Pack",
            description = "Unrefined natural mineral rich Himalayan pink salt.",
            isPopular = true
        ),

        // TEA & SUGAR
        Product(
            id = "p_tapal_tea",
            nameEn = "Tapal Danedar Black Tea",
            nameUrdu = "ٹپال دانے دار چائے",
            category = Category.TEA_SUGAR,
            pricePkr = 690.0,
            originalPricePkr = 720.0,
            unit = "430g Family Pack",
            description = "Pakistan's favorite robust and aromatic black tea for karak chai.",
            isSpecialDeal = true,
            isPopular = true
        ),
        Product(
            id = "p_lipton_tea",
            nameEn = "Lipton Yellow Label Tea",
            nameUrdu = "لپٹن یلو لیبل چائے",
            category = Category.TEA_SUGAR,
            pricePkr = 680.0,
            unit = "380g Pack",
            description = "Fine blend of tea leaves offering smooth brisk flavor.",
            isPopular = false
        ),
        Product(
            id = "p_sugar_1kg",
            nameEn = "Refined White Sugar (چینی)",
            nameUrdu = "سفید چینی",
            category = Category.TEA_SUGAR,
            pricePkr = 145.0,
            unit = "1 kg Pack",
            description = "Pure sparkling white crystal sugar.",
            isPopular = true
        ),
        Product(
            id = "p_organic_gur",
            nameEn = "Desi Shakkar & Gur (گڑ)",
            nameUrdu = "دیسی گڑ اور شکر",
            category = Category.TEA_SUGAR,
            pricePkr = 190.0,
            unit = "1 kg Block",
            description = "Pure sugarcane jaggery from local Punjab cane farms with saunf and badam.",
            isPopular = true
        ),

        // DAIRY & BAKERY
        Product(
            id = "p_olpers_milk",
            nameEn = "Olper's UHT Pure Milk",
            nameUrdu = "اولپرز خالص دودھ",
            category = Category.DAIRY_BAKERY,
            pricePkr = 295.0,
            unit = "1 Litre TetraPak",
            description = "Full cream wholesome pure milk, homogenized and sterilized.",
            isPopular = true
        ),
        Product(
            id = "p_fresh_eggs",
            nameEn = "Fresh Farm Eggs (انڈے)",
            nameUrdu = "فارمی تازہ انڈے",
            category = Category.DAIRY_BAKERY,
            pricePkr = 310.0,
            unit = "1 Dozen (12 pcs)",
            description = "Freshly graded healthy farm eggs delivered safely.",
            isPopular = true
        ),
        Product(
            id = "p_dawn_bread",
            nameEn = "Dawn Plain Bread Large",
            nameUrdu = "ڈان بریڈ بڑی",
            category = Category.DAIRY_BAKERY,
            pricePkr = 160.0,
            unit = "Large Loaf",
            description = "Soft, fresh daily morning bread for wholesome breakfast.",
            isPopular = false
        ),
        Product(
            id = "p_sooper_biscuit",
            nameEn = "Peek Freans Sooper Family Pack",
            nameUrdu = "سوپر بسکٹ فیملی پیک",
            category = Category.DAIRY_BAKERY,
            pricePkr = 120.0,
            unit = "Pack",
            description = "Classic egg and milk biscuit loved by all ages with evening chai.",
            isPopular = true
        ),

        // CLEANING & HOUSEHOLD
        Product(
            id = "p_surf_excel",
            nameEn = "Surf Excel Detergent Powder",
            nameUrdu = "سرف ایکسل واشنگ پاؤڈر",
            category = Category.CLEANING_HOME,
            pricePkr = 390.0,
            originalPricePkr = 420.0,
            unit = "500g Pack",
            description = "Tough stain removal in 1 wash. Keeps fabrics bright and fragrant.",
            isSpecialDeal = true,
            isPopular = true
        ),
        Product(
            id = "p_vim_dishwash",
            nameEn = "Vim Anti-Grease Dishwash Bar",
            nameUrdu = "وم برتن دھونے کا صابن",
            category = Category.CLEANING_HOME,
            pricePkr = 95.0,
            unit = "300g Bar",
            description = "Powers through tough burnt grease on pots, pans, and plates.",
            isPopular = true
        ),
        Product(
            id = "p_lifebuoy_soap",
            nameEn = "Lifebuoy Total Germ Protection Soap",
            nameUrdu = "لائف بوائے صابن (3 پیک)",
            category = Category.CLEANING_HOME,
            pricePkr = 315.0,
            unit = "Bundle of 3",
            description = "Antibacterial family soap bar for complete daily cleanliness.",
            isPopular = false
        )
    )

    val sampleKhataEntries = listOf(
        KhataEntry(
            id = "k1",
            dateText = "20 Oct 2026",
            description = "Chakki Atta 10kg + Dalda Ghee (Credit)",
            amountPkr = 1945.0,
            isCreditDebit = true
        ),
        KhataEntry(
            id = "k2",
            dateText = "15 Oct 2026",
            description = "Paid via JazzCash (شکریہ)",
            amountPkr = 2000.0,
            isCreditDebit = false
        ),
        KhataEntry(
            id = "k3",
            dateText = "08 Oct 2026",
            description = "Weekly Groceries: Daal, Tea, Sugar & Surf",
            amountPkr = 2450.0,
            isCreditDebit = true
        )
    )
}
