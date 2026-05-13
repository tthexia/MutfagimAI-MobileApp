package com.example.yenimobiluygulama.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.yenimobiluygulama.data.api.BenzerKullaniciDto
import com.example.yenimobiluygulama.data.api.OgunPlaniDto
import com.example.yenimobiluygulama.data.api.OneriDataDto
import com.example.yenimobiluygulama.data.api.OneriTarifDto
import com.example.yenimobiluygulama.data.repository.MutfagimRepository
import com.example.yenimobiluygulama.ui.components.GlassCard
import kotlinx.coroutines.launch

/**
 * AI ÖNERİ EKRANI
 * 3 modlu kişiselleştirilmiş tarif önerilerini gösterir:
 *   1. Malzemeli öğün planı (kahvaltı / öğle / akşam)
 *   2. Sağlıklı öğün önerileri (besin değerleri ile)
 *   3. Benzer kullanıcıların beğendikleri
 */
@Composable
fun OneriScreen(
    navController: NavController,
    kullaniciId: String
) {
    var loading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var data by remember { mutableStateOf<OneriDataDto?>(null) }

    val scope = rememberCoroutineScope()
    LaunchedEffect(kullaniciId) {
        scope.launch {
            loading = true
            errorMessage = null
            if (kullaniciId.isBlank()) {
                errorMessage = "Kullanıcı kimliği bulunamadı."
                loading = false
                return@launch
            }
            MutfagimRepository.getOneriler(kullaniciId)
                .onSuccess { data = it }
                .onFailure { errorMessage = it.message ?: "Öneriler alınamadı." }
            loading = false
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF6F7FB)),
        contentAlignment = Alignment.TopCenter
    ) {
        when {
            loading -> CircularProgressIndicator(modifier = Modifier.padding(top = 40.dp))

            errorMessage != null -> Text(
                text = errorMessage ?: "",
                color = Color.Red,
                modifier = Modifier.padding(top = 40.dp, start = 24.dp, end = 24.dp)
            )

            data != null -> OneriContent(data!!)
        }
    }
}

@Composable
private fun OneriContent(data: OneriDataDto) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column {
                Text(
                    text = "🤖 Sana Özel Öneriler",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Aktivite seviyesi: ${data.aktiviteSeviyesi}",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }

        // MOD 1 — MALZEMELİ
        item { SectionTitle("🛒 Elindeki Malzemelere Göre") }
        item { OgunPlaniRow(plan = data.malzemeli, showIngredientStatus = true) }

        // MOD 2 — SAĞLIKLI
        item { SectionTitle("🥗 Sağlıklı Öğünler") }
        item { OgunPlaniRow(plan = data.saglikli, showNutrition = true) }

        // MOD 3 — BENZERLİK
        item { SectionTitle("🤝 Benzer Zevkteki Kullanıcıların Beğendikleri") }
        if (data.benzerlik.benzerKullanicilar.isNotEmpty()) {
            item { BenzerKullaniciChips(data.benzerlik.benzerKullanicilar) }
        }
        items(data.benzerlik.oneriler) { tarif ->
            TarifKart(tarif = tarif, showNutrition = true, showScore = true)
        }

        if (data.benzerlik.oneriler.isEmpty()) {
            item {
                Text(
                    text = "Henüz yeterli etkileşim yok.",
                    fontSize = 12.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier.padding(top = 4.dp)
    )
}

@Composable
private fun OgunPlaniRow(
    plan: OgunPlaniDto,
    showIngredientStatus: Boolean = false,
    showNutrition: Boolean = false
) {
    val ogunler = listOf(
        "☀️ Kahvaltı" to plan.kahvalti,
        "🌞 Öğle"    to plan.ogle,
        "🌙 Akşam"   to plan.aksam
    )
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        ogunler.forEach { (label, tarifler) ->
            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(label, fontWeight = FontWeight.SemiBold)
                    if (tarifler.isEmpty()) {
                        Text("Öneri yok.", fontSize = 12.sp, color = Color.Gray)
                    } else {
                        tarifler.take(3).forEach { t ->
                            TarifMiniSatir(
                                tarif = t,
                                showIngredientStatus = showIngredientStatus,
                                showNutrition = showNutrition
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TarifMiniSatir(
    tarif: OneriTarifDto,
    showIngredientStatus: Boolean,
    showNutrition: Boolean
) {
    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Text(tarif.tarifAdi, fontWeight = FontWeight.Medium, fontSize = 14.sp)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("⏱ ${tarif.hazirlamaSuresi} dk", fontSize = 12.sp, color = Color.Gray)
            if (showIngredientStatus) {
                if (tarif.yapilabilir == true) {
                    Text("✓ Yapılabilir", fontSize = 12.sp, color = Color(0xFF16A34A))
                } else {
                    Text("%${tarif.yeterlilikOrani ?: 0} hazır", fontSize = 12.sp, color = Color(0xFFF59E0B))
                }
            }
            if (showNutrition && tarif.toplamBesinler != null) {
                val b = tarif.toplamBesinler
                Text(
                    "🔥 ${b.kalori.toInt()} kcal · 🥩 ${"%.1f".format(b.protein)}g",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }
    }
}

@Composable
private fun TarifKart(
    tarif: OneriTarifDto,
    showNutrition: Boolean = false,
    showScore: Boolean = false
) {
    GlassCard(modifier = Modifier.fillMaxWidth()) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(tarif.tarifAdi, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
            Text(
                "⏱ ${tarif.hazirlamaSuresi} dk · 👥 ${tarif.kisiSayisi}",
                fontSize = 12.sp,
                color = Color.Gray
            )
            if (showNutrition && tarif.toplamBesinler != null) {
                val b = tarif.toplamBesinler
                Text(
                    "🔥 ${b.kalori.toInt()} kcal · 🥩 ${"%.1f".format(b.protein)}g protein",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
            if (showScore && tarif.oneriSkoru != null) {
                Text(
                    "Öneri skoru: ${"%.2f".format(tarif.oneriSkoru)}",
                    fontSize = 11.sp,
                    color = Color(0xFF6366F1),
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
private fun BenzerKullaniciChips(kullanicilar: List<BenzerKullaniciDto>) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        kullanicilar.take(4).forEach { k ->
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(Color(0xFFEEF2FF))
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Text(
                    "${k.ad} ${k.soyad} · %${k.benzerlikOrani}",
                    fontSize = 11.sp,
                    color = Color(0xFF4338CA),
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}
