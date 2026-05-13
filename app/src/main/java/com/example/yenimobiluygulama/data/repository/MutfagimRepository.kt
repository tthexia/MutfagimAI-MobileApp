package com.example.yenimobiluygulama.data.repository

import com.example.yenimobiluygulama.data.MockData
import com.example.yenimobiluygulama.data.Recipe
import com.example.yenimobiluygulama.data.api.ApiClient
import com.example.yenimobiluygulama.data.api.OneriDataDto
import com.example.yenimobiluygulama.data.api.RobotDto
import com.example.yenimobiluygulama.data.api.toRecipe

object MutfagimRepository {

    private val api = ApiClient.apiService

    // ── In-memory cache ───────────────────────────────────
    private var cachedRecipes: List<Recipe>? = null
    private var cachedKategoriler: Map<String, String>? = null

    // ── Kategoriler ───────────────────────────────────────

    suspend fun getKategoriler(): Result<Map<String, String>> = runCatching {
        cachedKategoriler?.let { return Result.success(it) }
        val response = api.getTarifKategorileri()
        val map = response.data.associate { it.id to it.kategoriAdi }
        cachedKategoriler = map
        map
    }

    suspend fun getKategoriIsimleri(): List<String> =
        getKategoriler().map { it.values.toList() }
            .getOrElse { listOf("Tatlılar", "Çorbalar", "Ana Yemekler") }

    // ── Tarifler ──────────────────────────────────────────

    suspend fun getTarifler(): Result<List<Recipe>> = runCatching {
        cachedRecipes?.let { return Result.success(it) }
        val kategoriler = getKategoriler().getOrElse { emptyMap() }
        val response = api.getTarifler()
        val recipes = response.data
            .filter { it.aktiflik }
            .mapIndexed { index, dto -> dto.toRecipe(index, kategoriler) }
        cachedRecipes = recipes
        recipes
    }

    fun getCachedRecipes(): List<Recipe> = cachedRecipes ?: MockData.sampleRecipes

    fun getRecipeById(id: Int): Recipe? = getCachedRecipes().find { it.id == id }

    fun getTariflerFallback(): List<Recipe> = MockData.sampleRecipes

    // ── Robotlar ──────────────────────────────────────────

    suspend fun getRobotlar(): Result<List<RobotDto>> = runCatching {
        val response = api.getRobotlar()
        response.data.filter { it.aktiflik }
    }

    // ── AI Öneri ──────────────────────────────────────────

    suspend fun getOneriler(kullaniciId: String): Result<OneriDataDto> = runCatching {
        val response = api.getOneri(kullaniciId)
        if (response.status != "success") {
            error(response.message.ifBlank { "Öneriler alınamadı" })
        }
        response.data
    }

    // ── Cache temizle ─────────────────────────────────────

    fun clearCache() {
        cachedRecipes = null
        cachedKategoriler = null
    }
}
