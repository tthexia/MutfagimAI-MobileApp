package com.example.yenimobiluygulama.data.api

import com.google.gson.annotations.SerializedName
import com.example.yenimobiluygulama.data.Recipe

// ──────────────────────────────────────────────
//  Generic API Response Wrapper
//  { "status": "success", "collection": "...", "count": N, "data": [...] }
// ──────────────────────────────────────────────
data class ApiResponse<T>(
    @SerializedName("status")     val status: String = "",
    @SerializedName("collection") val collection: String = "",
    @SerializedName("count")      val count: Int = 0,
    @SerializedName("data")       val data: List<T> = emptyList()
)

// ──────────────────────────────────────────────
//  Malzeme (Ingredient inside a recipe)
// ──────────────────────────────────────────────
data class MalzemeDto(
    // besin_id ve birim_id field'ları API'de bazen string bazen object geldiği için
    // parse edilmiyor; sadece görüntüleme için gereken alanlar alınıyor
    @SerializedName("besin_adi") val besinAdi: String = "",
    @SerializedName("miktar")    val miktar: Double = 0.0,
    @SerializedName("notlar")    val notlar: String? = null
)

// ──────────────────────────────────────────────
//  Araç (Tool inside a recipe)
// ──────────────────────────────────────────────
data class AracDto(
    @SerializedName("arac_adi") val aracAdi: String = ""
)

// ──────────────────────────────────────────────
//  Tarif (Recipe)
// ──────────────────────────────────────────────
data class TarifDto(
    @SerializedName("id")               val id: String = "",
    @SerializedName("kullanici_id")     val kullaniciId: String = "",
    @SerializedName("kategori_id")      val kategoriId: String = "",
    @SerializedName("tarif_adi")        val tarifAdi: String = "",
    @SerializedName("aciklama")         val aciklama: String = "",
    @SerializedName("hazirlama_suresi") val hazirlamaSuresi: Int = 0,
    @SerializedName("kisi_sayisi")      val kisiSayisi: String = "",
    @SerializedName("resim_url")        val resimUrl: String? = null,
    @SerializedName("video_url")        val videoUrl: String? = null,
    @SerializedName("yapilis_adimlari") val yapilisAdimlari: List<String> = emptyList(),
    @SerializedName("malzemeler")       val malzemeler: List<MalzemeDto> = emptyList(),
    @SerializedName("gerekli_araclar")  val gerekliAraclar: List<AracDto> = emptyList(),
    @SerializedName("aktiflik")         val aktiflik: Boolean = true,
    @SerializedName("olusturma_tarihi") val olusturmaTarihi: String? = null
)

/**
 * DB'deki ham resim_url alanını tam URL'ye çevirir.
 *  - Zaten http(s) ise olduğu gibi
 *  - "uploads/..." ile başlıyorsa /uploads/ altında
 *  - aksi halde /storage/ altında
 * (Laravel Tarif modelindeki getResimAttribute() ile aynı mantık)
 */
fun resolveResimUrl(raw: String?): String {
    if (raw.isNullOrBlank()) return ""
    if (raw.startsWith("http://") || raw.startsWith("https://")) return raw
    val cleaned = raw.trimStart('/')
    val base = "https://mutfagimai.com"
    return when {
        cleaned.startsWith("uploads/") -> "$base/$cleaned"
        cleaned.startsWith("storage/") -> "$base/$cleaned"
        else -> "$base/storage/$cleaned"
    }
}

fun TarifDto.toRecipe(index: Int, kategoriler: Map<String, String> = emptyMap()): Recipe {
    val kategoriAdi = kategoriler[kategoriId] ?: ""
    val malzemeListesi = malzemeler.map { m ->
        val miktarStr = if (m.miktar > 0) "${m.miktar.toInt()} " else ""
        val notStr = if (!m.notlar.isNullOrBlank()) " (${m.notlar})" else ""
        "$miktarStr${m.besinAdi}$notStr"
    }
    val aracListesi = gerekliAraclar.map { it.aracAdi }.filter { it.isNotBlank() }
    return Recipe(
        id = index + 1,
        name = tarifAdi.ifBlank { "İsimsiz Tarif" },
        description = aciklama,
        prepTime = hazirlamaSuresi,
        cookTime = 0,
        difficulty = "Kolay",
        ingredients = malzemeListesi,
        steps = yapilisAdimlari,
        calories = 0,
        protein = 0,
        carbs = 0,
        fat = 0,
        imageUrl = resolveResimUrl(resimUrl),
        tags = if (kategoriAdi.isNotEmpty()) listOf(kategoriAdi) else emptyList(),
        servingSize = kisiSayisi,
        requiredTools = aracListesi
    )
}

// ──────────────────────────────────────────────
//  Tarif Kategorisi
// ──────────────────────────────────────────────
data class TarifKategoriDto(
    @SerializedName("id")           val id: String = "",
    @SerializedName("kategori_adi") val kategoriAdi: String = ""
)

// ──────────────────────────────────────────────
//  Robot
// ──────────────────────────────────────────────
data class RobotKullaniciDto(
    @SerializedName("ad")       val ad: String = "",
    @SerializedName("soyad")    val soyad: String = "",
    @SerializedName("email")    val email: String = "",
    @SerializedName("telefon")  val telefon: String = ""
)

data class RobotDto(
    @SerializedName("id")                val id: String = "",
    @SerializedName("kullanici_id")      val kullaniciId: String = "",
    @SerializedName("adi")               val adi: String = "",
    @SerializedName("model")             val model: String = "",
    @SerializedName("durum")             val durum: String = "",
    @SerializedName("batarya_yuzdesi")   val bataryaYuzdesi: Int = 0,
    @SerializedName("konum")             val konum: String = "",
    @SerializedName("son_bakim_tarihi")  val sonBakimTarihi: String? = null,
    @SerializedName("aktiflik")          val aktiflik: Boolean = true,
    @SerializedName("guncellenme_tarihi") val guncellenmetarihi: String? = null,
    @SerializedName("kullanici")         val kullanici: RobotKullaniciDto? = null
)

// ──────────────────────────────────────────────
//  Besin (Nutritional Item)
// ──────────────────────────────────────────────
data class BesinDto(
    @SerializedName("id")  val id: String = "",
    @SerializedName("ad")  val ad: String = ""
)

// ──────────────────────────────────────────────
//  Ölçü Birimi
// ──────────────────────────────────────────────
data class BirimDto(
    @SerializedName("id")        val id: String = "",
    @SerializedName("ad")        val ad: String = "",
    @SerializedName("kisaltma")  val kisaltma: String = ""
)

// ──────────────────────────────────────────────
//  Robot İşlem (POST)
// ──────────────────────────────────────────────
data class RobotIslemRequest(
    @SerializedName("robot_id")     val robotId: String,
    @SerializedName("islem_tipi")   val islemTipi: String,
    @SerializedName("aciklama")     val aciklama: String,
    @SerializedName("kullanici_id") val kullaniciId: String
)

data class RobotIslemResponse(
    @SerializedName("success") val success: Boolean = false,
    @SerializedName("message") val message: String = ""
)

// ──────────────────────────────────────────────
//  ÖNERİ API — /api/oneri/{kullaniciId}
// ──────────────────────────────────────────────

/** Besin değerleri (kalori / protein / yağ / karbonhidrat). */
data class BesinDegerleriDto(
    @SerializedName("kalori")       val kalori: Double = 0.0,
    @SerializedName("protein")      val protein: Double = 0.0,
    @SerializedName("yag")          val yag: Double = 0.0,
    @SerializedName("karbonhidrat") val karbonhidrat: Double = 0.0
)

/** Eksik malzeme detayı (Mod 1 için). */
data class EksikMalzemeDto(
    @SerializedName("besin_adi") val besinAdi: String = "",
    @SerializedName("gereken")   val gereken: Double = 0.0,
    @SerializedName("mevcut")    val mevcut: Double = 0.0,
    @SerializedName("eksik")     val eksik: Double = 0.0
)

/** Öneri içindeki tarif — esnek, tüm modlar tarafından kullanılır. */
data class OneriTarifDto(
    @SerializedName("id")               val id: String = "",
    @SerializedName("tarif_adi")        val tarifAdi: String = "",
    @SerializedName("aciklama")         val aciklama: String = "",
    @SerializedName("hazirlama_suresi") val hazirlamaSuresi: Int = 0,
    @SerializedName("kisi_sayisi")      val kisiSayisi: String = "",
    @SerializedName("resim_url")        val resimUrl: String? = null,
    @SerializedName("kategori_id")      val kategoriId: String = "",
    @SerializedName("oneri_skoru")      val oneriSkoru: Double? = null,
    @SerializedName("hibrit_skor")      val hibritSkor: Double? = null,
    @SerializedName("toplam_besinler")  val toplamBesinler: BesinDegerleriDto? = null,

    // Mod 1 (malzemeli) için
    @SerializedName("yapilabilir")            val yapilabilir: Boolean? = null,
    @SerializedName("malzemeYeterlilikOrani") val yeterlilikOrani: Int? = null,
    @SerializedName("eksikMalzemeler")        val eksikMalzemeler: List<EksikMalzemeDto> = emptyList()
)

data class OgunPlaniDto(
    @SerializedName("kahvalti") val kahvalti: List<OneriTarifDto> = emptyList(),
    @SerializedName("ogle")     val ogle: List<OneriTarifDto> = emptyList(),
    @SerializedName("aksam")    val aksam: List<OneriTarifDto> = emptyList()
)

data class BenzerKullaniciDto(
    @SerializedName("id")              val id: String = "",
    @SerializedName("ad")              val ad: String = "",
    @SerializedName("soyad")           val soyad: String = "",
    @SerializedName("benzerlik_orani") val benzerlikOrani: Double = 0.0
)

data class BenzerlikModDto(
    @SerializedName("benzer_kullanicilar") val benzerKullanicilar: List<BenzerKullaniciDto> = emptyList(),
    @SerializedName("oneriler")            val oneriler: List<OneriTarifDto> = emptyList()
)

data class OneriDataDto(
    @SerializedName("kullanici_id")      val kullaniciId: String = "",
    @SerializedName("aktivite_seviyesi") val aktiviteSeviyesi: String = "",
    @SerializedName("malzemeli")         val malzemeli: OgunPlaniDto = OgunPlaniDto(),
    @SerializedName("saglikli")          val saglikli: OgunPlaniDto = OgunPlaniDto(),
    @SerializedName("benzerlik")         val benzerlik: BenzerlikModDto = BenzerlikModDto()
)

data class OneriResponse(
    @SerializedName("status")  val status: String = "",
    @SerializedName("message") val message: String = "",
    @SerializedName("data")    val data: OneriDataDto = OneriDataDto()
)

// ──────────────────────────────────────────────
//  AUTH — /api/login, /api/me, /api/logout
// ──────────────────────────────────────────────

data class LoginRequest(
    @SerializedName("email")    val email: String,
    @SerializedName("password") val password: String
)

data class AuthUserDto(
    @SerializedName("id")    val id: String = "",
    @SerializedName("ad")    val ad: String = "",
    @SerializedName("soyad") val soyad: String = "",
    @SerializedName("email") val email: String = ""
)

data class LoginResponse(
    @SerializedName("status")  val status: String = "",
    @SerializedName("message") val message: String = "",
    @SerializedName("token")   val token: String? = null,
    @SerializedName("user")    val user: AuthUserDto? = null
)

data class GenericResponse(
    @SerializedName("status")  val status: String = "",
    @SerializedName("message") val message: String = ""
)
