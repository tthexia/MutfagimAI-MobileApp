package com.example.yenimobiluygulama.data

data class Recipe(
    val id: Int,
    val name: String,
    val description: String,
    val prepTime: Int, // dakika
    val cookTime: Int, // dakika
    val difficulty: String, // "Kolay", "Orta", "Zor"
    val ingredients: List<String>,
    val steps: List<String>,
    val calories: Int,
    val protein: Int, // gram
    val carbs: Int, // gram
    val fat: Int, // gram
    val imageUrl: String = "",
    val tags: List<String> = emptyList(),
    val servingSize: String = "",           // kisi_sayisi (API'den)
    val requiredTools: List<String> = emptyList() // gerekli_araclar (API'den)
)

data class RobotStatus(
    val isActive: Boolean,
    val currentRecipe: String?,
    val progress: Float, // 0.0 - 1.0
    val estimatedTimeLeft: Int // dakika
)

data class UserProfile(
    val name: String,
    val email: String,
    val dietaryPreferences: List<String>,
    val allergies: List<String>,
    val favoriteRecipes: List<Int>
)
