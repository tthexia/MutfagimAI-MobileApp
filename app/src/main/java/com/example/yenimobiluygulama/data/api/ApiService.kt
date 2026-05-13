package com.example.yenimobiluygulama.data.api

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {

    // ── İçerik Yönetimi ──────────────────────────────────
    @GET("get/tarifler")
    suspend fun getTarifler(): ApiResponse<TarifDto>

    @GET("get/besinler")
    suspend fun getBesinler(): ApiResponse<BesinDto>

    @GET("get/tarif-kategorileri")
    suspend fun getTarifKategorileri(): ApiResponse<TarifKategoriDto>

    // ── Mutfak & Robotik ─────────────────────────────────
    @GET("get/robotlar")
    suspend fun getRobotlar(): ApiResponse<RobotDto>

    // ── Sistem ───────────────────────────────────────────
    @GET("get/birimler")
    suspend fun getBirimler(): ApiResponse<BirimDto>

    // ── Detay Görüntüleme ─────────────────────────────────
    @GET("detail/{model}/{id}")
    suspend fun getTarifDetay(
        @Path("model") model: String,
        @Path("id") id: String
    ): ApiResponse<TarifDto>

    // ── Robot İşlemi (POST) ───────────────────────────────
    @POST("robot-islem")
    suspend fun robotIslem(@Body request: RobotIslemRequest): RobotIslemResponse

    // ── AI Öneri ──────────────────────────────────────────
    @GET("oneri/{kullaniciId}")
    suspend fun getOneri(@Path("kullaniciId") kullaniciId: String): OneriResponse

    // ── Auth ──────────────────────────────────────────────
    @POST("login")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    @POST("logout")
    suspend fun logout(): GenericResponse

    @GET("me")
    suspend fun me(): LoginResponse
}
