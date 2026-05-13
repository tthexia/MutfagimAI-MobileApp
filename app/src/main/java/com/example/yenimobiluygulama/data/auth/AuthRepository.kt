package com.example.yenimobiluygulama.data.auth

import android.content.Context
import android.content.SharedPreferences
import com.example.yenimobiluygulama.data.api.ApiClient
import com.example.yenimobiluygulama.data.api.LoginRequest
import retrofit2.HttpException
import java.io.IOException

/**
 * Mobil için minimal token-tabanlı kimlik yönetimi.
 *
 * Token'ı `SharedPreferences`'da saklar. Application context tek seferlik
 * `init(applicationContext)` çağrısı ile verilir (MainActivity.onCreate).
 *
 * Daha güvenli bir saklama (EncryptedSharedPreferences) ileride eklenebilir;
 * şimdilik tek bağımlılık olmadan sade tutuldu.
 */
object AuthRepository {

    private const val PREFS_NAME = "mutfagim_auth"
    private const val KEY_TOKEN  = "api_token"
    private const val KEY_USER_ID = "user_id"
    private const val KEY_USER_AD = "user_ad"

    @Volatile private var prefs: SharedPreferences? = null

    fun init(context: Context) {
        if (prefs == null) {
            synchronized(this) {
                if (prefs == null) {
                    prefs = context.applicationContext
                        .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                }
            }
        }
    }

    private fun requirePrefs(): SharedPreferences =
        prefs ?: error("AuthRepository.init(context) çağrılmadı.")

    fun getToken(): String? = requirePrefs().getString(KEY_TOKEN, null)

    fun getUserId(): String? = requirePrefs().getString(KEY_USER_ID, null)

    fun getUserAd(): String? = requirePrefs().getString(KEY_USER_AD, null)

    fun isLoggedIn(): Boolean = !getToken().isNullOrBlank()

    /** Login API çağrısı + token saklama. Kullanıcı dostu hata mesajları döner. */
    suspend fun login(email: String, password: String): Result<Unit> = try {
        val response = ApiClient.apiService.login(LoginRequest(email, password))
        if (response.status != "success" || response.token.isNullOrBlank()) {
            Result.failure(IllegalStateException(response.message.ifBlank { "Giriş başarısız." }))
        } else {
            requirePrefs().edit()
                .putString(KEY_TOKEN, response.token)
                .putString(KEY_USER_ID, response.user?.id ?: "")
                .putString(KEY_USER_AD, "${response.user?.ad ?: ""} ${response.user?.soyad ?: ""}".trim())
                .apply()
            Result.success(Unit)
        }
    } catch (e: HttpException) {
        Result.failure(IllegalStateException(humanizeHttpError(e.code())))
    } catch (e: IOException) {
        Result.failure(IllegalStateException("İnternet bağlantısı kurulamadı. Lütfen bağlantınızı kontrol edin."))
    } catch (e: Throwable) {
        Result.failure(IllegalStateException("Beklenmeyen bir hata oluştu. Lütfen tekrar deneyin."))
    }

    private fun humanizeHttpError(code: Int): String = when (code) {
        401 -> "E-posta veya şifre hatalı."
        403 -> "Bu işlem için yetkiniz yok."
        404 -> "Sunucuya ulaşılamadı."
        419 -> "Oturum doğrulaması başarısız. Lütfen tekrar deneyin."
        422 -> "Girilen bilgiler geçersiz."
        429 -> "Çok fazla deneme. Bir süre bekleyip tekrar deneyin."
        in 500..599 -> "Sunucu hatası. Lütfen daha sonra tekrar deneyin."
        else -> "Giriş yapılamadı. Lütfen tekrar deneyin."
    }

    /** Token'ı temizle (logout). API çağrısı opsiyonel, hata olsa da local clear yine yapılır. */
    suspend fun logout(): Result<Unit> = runCatching {
        try {
            ApiClient.apiService.logout()
        } catch (_: Throwable) {
            // sunucudan cevap gelmezse de local token temizle
        }
        requirePrefs().edit()
            .remove(KEY_TOKEN)
            .remove(KEY_USER_ID)
            .remove(KEY_USER_AD)
            .apply()
    }
}
