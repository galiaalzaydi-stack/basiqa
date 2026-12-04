package com.example.data

enum class AppScreen(val id: Int, val titleAr: String) {
    HOME(1, "الشاشة الرئيسية"),
    FARMER_DASHBOARD(2, "واجهة المزارع"),
    FARMER_PROFILE(3, "الملف الزراعي"),
    FARMER_FINANCIALS(4, "السجل المالي"),
    SMART_CALCULATOR(5, "الحاسبة الذكية"),
    WEATHER_ALERTS(6, "تنبيهات الطقس"),
    CONSUMER_MARKET(7, "سوق المستهلك"),
    PRODUCT_DETAILS(8, "تفاصيل المنتج"),
    ORDER_CHECKOUT(9, "إتمام الطلب"),
    DRIVER_TRACKING(10, "لوحة السائق")
}

data class DateProduct(
    val id: String,
    val nameAr: String,
    val priceDinar: Double,
    val priceUnit: String = "د.ل/كغ",
    val rating: Double = 4.8,
    val reviewsCount: Int = 127,
    val description: String,
    val origin: String = "الجفرة",
    val availableKg: Int = 2,
    val badge: String? = null
)

data class TransactionItem(
    val id: String,
    val title: String,
    val amountDinar: Double,
    val dateLabel: String,
    val isIncome: Boolean
)

data class DayForecast(
    val dayName: String,
    val tempMax: Int,
    val condition: String,
    val isAlertDay: Boolean = false
)

data class OrderDetails(
    val orderId: String = "#WH-10482",
    val productName: String = "تمور الدقلة",
    val quantityKg: Int = 2,
    val unitPriceDinar: Double = 12.0,
    val deliveryFeeDinar: Double = 5.0,
    val paymentMethod: String = "الدفع عند الاستلام",
    val deliveryWindow: String = "10:00 - 14:00",
    val customerName: String = "أحمد محمد",
    val customerAddress: String = "طرابلس - حي الأندلس",
    val distanceCompletedKm: Int = 120,
    val distanceRemainingKm: Int = 45,
    val timeRemainingMinutes: Int = 40
) {
    val totalProductPrice: Double get() = quantityKg * unitPriceDinar
    val grandTotal: Double get() = totalProductPrice + deliveryFeeDinar
}

object SampleDataProvider {
    // 8 varieties listed in the poster:
    // الدقلة +12 د.ل/كغ، المجهول +25 د.ل/كغ، البرحي +18 د.ل/كغ، السكرية 15 د.ل/كغ،
    // الخضري +13 د.ل/كغ، الصقعي +14 د.ل/كغ، العنبر +22 د.ل/كغ، الزاهدي +13 د.ل/كغ
    val dateProducts = listOf(
        DateProduct(
            id = "deglet",
            nameAr = "الدقلة",
            priceDinar = 12.0,
            rating = 4.9,
            reviewsCount = 142,
            description = "تمور دقلة طبيعية 100% من مزارع الجفرة، مذاق عسلي طري وفاخر، جني حديث ومعبأة بعناية فائقة للحفاظ على القيمة الغذائية.",
            origin = "الجفرة",
            availableKg = 45,
            badge = "فاخرة"
        ),
        DateProduct(
            id = "saidy",
            nameAr = "الصعيدي",
            priceDinar = 14.0,
            rating = 4.8,
            reviewsCount = 98,
            description = "تمور صعيدي جفراوية أصيلة بلون كهرماني ذهبي وقوام رطب متماسك، معبأة طازجة مباشرة من واحات هون.",
            origin = "هون",
            availableKg = 32,
            badge = "أصيل"
        ),
        DateProduct(
            id = "hamrawi",
            nameAr = "الحمراوي",
            priceDinar = 15.0,
            rating = 4.7,
            reviewsCount = 76,
            description = "تمور حمراوي بنية مائلة للاحمرار ذات نكهة غنية ومميزة، منتقاة بعناية من مزارع سوكنة المعطاءة.",
            origin = "سوكنة",
            availableKg = 24,
            badge = "مميز"
        ),
        DateProduct(
            id = "medjool",
            nameAr = "المجهول",
            priceDinar = 25.0,
            rating = 5.0,
            reviewsCount = 210,
            description = "ملك التمور بحبات ضخمة وقوام كراميلي غني يذوب في الفم، جودة تصديرية أولى من واحات الجفرة.",
            origin = "الجفرة",
            availableKg = 18,
            badge = "ملكي"
        ),
        DateProduct(
            id = "khadrai",
            nameAr = "الخضراي",
            priceDinar = 13.0,
            rating = 4.6,
            reviewsCount = 64,
            description = "تمور خضراي مميزة من واحات ودان، ذات حلاوة معتدلة وقيمة غذائية عالية ملائمة للاستهلاك اليومي.",
            origin = "ودان",
            availableKg = 13
        ),
        DateProduct(
            id = "taghyat",
            nameAr = "التاغيات",
            priceDinar = 16.0,
            rating = 4.8,
            reviewsCount = 52,
            description = "صنف التاغيات التراثي العريق من قلب نخيل الجفرة، طعم تقليدي فريد يحافظ على عراقة النخلة الليبية.",
            origin = "الجفرة",
            availableKg = 10,
            badge = "تراثي"
        ),
        DateProduct(
            id = "bistian",
            nameAr = "البستيان",
            priceDinar = 17.0,
            rating = 4.7,
            reviewsCount = 41,
            description = "تمور بستيان بستانية نقية، قوام لين ومذاق رحيقي صافٍ، إنتاج محدود من مزارع سوكنة.",
            origin = "سوكنة",
            availableKg = 5,
            badge = "نادر"
        ),
        DateProduct(
            id = "abel",
            nameAr = "الآبل",
            priceDinar = 18.0,
            rating = 4.9,
            reviewsCount = 37,
            description = "صنف الآبل النادر والمحبوب لدى أهل الواحات، جودة استثنائية ونكهة عسلية أصيلة.",
            origin = "هون",
            availableKg = 3,
            badge = "فاخر"
        )
    )

    val transactions = listOf(
        TransactionItem("1", "بيع تمور الدقلة", 1800.0, "اليوم", true),
        TransactionItem("2", "شراء أسمدة عضوية", 450.0, "أمس", false),
        TransactionItem("3", "بيع تمور البرحي", 1400.0, "12 أكتوبر", true),
        TransactionItem("4", "صيانة شبكة الري بالتنقيط", 220.0, "8 أكتوبر", false),
        TransactionItem("5", "بيع دفعة تمور سكرية", 850.0, "3 أكتوبر", true)
    )

    val forecast = listOf(
        DayForecast("الأربعاء", 27, "مشمس"),
        DayForecast("الخميس", 40, "موجة حرارة", isAlertDay = true),
        DayForecast("الجمعة", 31, "معتدل"),
        DayForecast("السبت", 29, "مشمس"),
        DayForecast("الأحد", 28, "صحو")
    )
}
