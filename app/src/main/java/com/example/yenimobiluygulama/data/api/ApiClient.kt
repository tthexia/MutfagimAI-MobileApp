package com.example.yenimobiluygulama.data.api

import com.example.yenimobiluygulama.data.auth.AuthRepository
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {

    private const val BASE_URL = "https://mutfagimai.com/api/"

    /**
     * Her isteğe `Authorization: Bearer <token>` header'ı ekler
     * (token varsa). Login isteği token'sız çalışır — sunucu zaten
     * public route olduğu için header eksikliği sorun değil.
     */
    private val authInterceptor = Interceptor { chain ->
        val original = chain.request()
        val token = AuthRepository.getToken()
        val request = if (!token.isNullOrBlank()) {
            original.newBuilder()
                .header("Authorization", "Bearer $token")
                .build()
        } else {
            original
        }
        chain.proceed(request)
    }

    private val httpClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .build()
    }

    val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(httpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
