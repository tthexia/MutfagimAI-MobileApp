package com.example.yenimobiluygulama.data

object MockData {
    val products = listOf(
        Product(
            id = 1,
            name = "Mutfağım.ai Home",
            modelCode = "MAI-HOME-001",
            description = "4 kişilik aileler için ideal, günlük mutfak ihtiyaçlarınızı karşılayan akıllı robot",
            price = 29000.0,
            features = listOf(
                "4 kişilik porsiyonlar",
                "50+ ön yüklü tarif",
                "Sesli asistan desteği",
                "Dolap tarama özelliği",
                "Temel robotik kol",
                "Mobil uygulama kontrolü",
                "1 yıl garanti"
            ),
            targetAudience = "4 kişilik aileler için",
            specifications = ProductSpecifications(
                dimensions = "60cm x 80cm x 150cm",
                weight = "45 kg",
                powerConsumption = "1500W",
                capacity = "4 porsiyon",
                armReach = "80cm",
                maxPayload = "5kg",
                operatingTemp = "5°C - 40°C"
            )
        ),
        Product(
            id = 2,
            name = "Mutfağım.ai Pro",
            modelCode = "MAI-PRO-001",
            description = "İşletmeler ve büyük mutfaklar için profesyonel seviye robot mutfak asistanı",
            price = 85000.0,
            features = listOf(
                "8-12 kişilik porsiyonlar",
                "200+ profesyonel tarif",
                "Gelişmiş AI motor",
                "Çoklu dolap tarama",
                "Çift robotik kol sistemi",
                "Bulut senkronizasyon",
                "Öncelikli destek",
                "3 yıl garanti"
            ),
            targetAudience = "İşletmeler & büyük mutfaklar için",
            specifications = ProductSpecifications(
                dimensions = "80cm x 100cm x 180cm",
                weight = "75 kg",
                powerConsumption = "2500W",
                capacity = "12 porsiyon",
                armReach = "120cm",
                maxPayload = "10kg",
                operatingTemp = "5°C - 45°C"
            )
        )
    )


    val sampleRecipes = listOf(
        Recipe(
            id = 1,
            name = "Tavuklu Pilav",
            description = "Geleneksel Türk mutfağından lezzetli tavuklu pilav",
            prepTime = 15,
            cookTime = 30,
            difficulty = "Kolay",
            ingredients = listOf(
                "2 su bardağı pirinç",
                "300g tavuk göğsü",
                "2 yemek kaşığı tereyağı",
                "3.5 su bardağı tavuk suyu",
                "Tuz, karabiber"
            ),
            steps = listOf(
                "Pirinçleri yıkayın ve suda bekletin",
                "Tavuk göğsünü küp şeklinde doğrayın",
                "Tencerede tereyağını eritin",
                "Tavukları soteleyin",
                "Pirinçleri ekleyin ve karıştırın",
                "Tavuk suyunu ekleyin ve pişirin"
            ),
            calories = 450,
            protein = 25,
            carbs = 60,
            fat = 12,
            tags = listOf("Türk Mutfağı", "Ana Yemek", "Pilav")
        ),
        Recipe(
            id = 2,
            name = "Izgara Somon",
            description = "Sağlıklı ve omega-3 açısından zengin ızgara somon",
            prepTime = 10,
            cookTime = 15,
            difficulty = "Kolay",
            ingredients = listOf(
                "2 dilim somon fileto",
                "Zeytinyağı",
                "Limon suyu",
                "Taze dereotu",
                "Tuz, karabiber"
            ),
            steps = listOf(
                "Somon filetolarını yıkayın",
                "Zeytinyağı ve baharatlarla marine edin",
                "Izgarayı ısıtın",
                "Somon filetolarını ızgara yapın",
                "Limon suyu sıkarak servis edin"
            ),
            calories = 280,
            protein = 35,
            carbs = 5,
            fat = 18,
            tags = listOf("Sağlıklı", "Balık", "Protein")
        ),
        Recipe(
            id = 3,
            name = "Sebzeli Makarna",
            description = "Renkli sebzelerle hazırlanan sağlıklı makarna",
            prepTime = 10,
            cookTime = 20,
            difficulty = "Kolay",
            ingredients = listOf(
                "250g makarna",
                "1 kırmızı biber",
                "1 yeşil biber",
                "1 havuç",
                "1 kabak",
                "2 diş sarımsak",
                "Zeytinyağı"
            ),
            steps = listOf(
                "Makarnayı haşlayın",
                "Sebzeleri doğrayın",
                "Tavada sarımsağı kavurun",
                "Sebzeleri ekleyin ve soteleyin",
                "Haşlanmış makarnayı ekleyin",
                "Karıştırarak servis edin"
            ),
            calories = 380,
            protein = 12,
            carbs = 65,
            fat = 8,
            tags = listOf("Vejetaryen", "Sebze", "Makarna")
        ),
        Recipe(
            id = 4,
            name = "Mercimek Çorbası",
            description = "Geleneksel Türk mercimek çorbası",
            prepTime = 10,
            cookTime = 25,
            difficulty = "Kolay",
            ingredients = listOf(
                "1 su bardağı kırmızı mercimek",
                "1 soğan",
                "1 havuç",
                "2 yemek kaşığı tereyağı",
                "1 tatlı kaşığı salça",
                "Tuz, karabiber, kimyon"
            ),
            steps = listOf(
                "Mercimeği yıkayın",
                "Soğan ve havucu doğrayın",
                "Tereyağında soğan ve salçayı kavurun",
                "Mercimek ve havucu ekleyin",
                "Su ekleyip pişirin",
                "Blenderdan geçirerek servis edin"
            ),
            calories = 220,
            protein = 14,
            carbs = 35,
            fat = 6,
            tags = listOf("Çorba", "Vejetaryen", "Türk Mutfağı")
        ),
        Recipe(
            id = 5,
            name = "Izgara Tavuk Salatası",
            description = "Protein açısından zengin sağlıklı salata",
            prepTime = 15,
            cookTime = 15,
            difficulty = "Kolay",
            ingredients = listOf(
                "200g tavuk göğsü",
                "Marul",
                "Domates",
                "Salatalık",
                "Mısır",
                "Zeytinyağı",
                "Limon suyu"
            ),
            steps = listOf(
                "Tavuk göğsünü ızgara yapın",
                "Sebzeleri doğrayın",
                "Tavuğu dilimleyin",
                "Tüm malzemeleri karıştırın",
                "Sos hazırlayıp ekleyin"
            ),
            calories = 320,
            protein = 28,
            carbs = 18,
            fat = 15,
            tags = listOf("Sağlıklı", "Salata", "Protein")
        )
    )

    val sampleRobotStatus = RobotStatus(
        isActive = true,
        currentRecipe = "Tavuklu Pilav",
        progress = 0.65f,
        estimatedTimeLeft = 15
    )

    val sampleUserProfile = UserProfile(
        name = "Batuhan",
        email = "batuhan@example.com",
        dietaryPreferences = listOf("Sağlıklı", "Yüksek Protein"),
        allergies = listOf("Fıstık"),
        favoriteRecipes = listOf(1, 2, 5)
    )

    fun getRecipeById(id: Int): Recipe? {
        return sampleRecipes.find { it.id == id }
    }

    fun getRecipesByTag(tag: String): List<Recipe> {
        return sampleRecipes.filter { it.tags.contains(tag) }
    }

    fun getFavoriteRecipes(userProfile: UserProfile): List<Recipe> {
        return sampleRecipes.filter { it.id in userProfile.favoriteRecipes }
    }
}
