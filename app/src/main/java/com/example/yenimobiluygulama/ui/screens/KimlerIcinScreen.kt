package com.example.yenimobiluygulama.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.yenimobiluygulama.navigation.Screen
import com.example.yenimobiluygulama.ui.components.*
import com.example.yenimobiluygulama.ui.theme.PrimaryBlue

@Composable
fun KimlerIcinScreen(navController: NavController) {
    val infiniteTransition = rememberInfiniteTransition(label = "hero")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    Box(modifier = Modifier.fillMaxSize()) {
        GradientBackground()

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Hero Section
            item {
                Spacer(modifier = Modifier.height(24.dp))

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "👥",
                        fontSize = 64.sp,
                        modifier = Modifier.scale(scale)
                    )

                    Text(
                        text = "Kimler İçin?",
                        style = MaterialTheme.typography.displayLarge,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlue,
                        fontSize = 36.sp
                    )

                    Text(
                        text = "Herkes için tasarlandı",
                        style = MaterialTheme.typography.titleLarge,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onBackground,
                        fontSize = 20.sp
                    )
                }
            }

            // BİREYSEL KULLANIM
            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "BİREYSEL KULLANIM",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlue
                    )

                    // Yoğun Profesyoneller
                    PersonaCard(
                        icon = "💼",
                        title = "Yoğun Profesyoneller",
                        quote = "Zamanım yok ama iyi beslenmek istiyorum",
                        features = listOf(
                            "Uzaktan kontrolle eve varmadan yemek hazır",
                            "Hızlı tarifler (15-30 dk)",
                            "Haftalık menü planlama",
                            "Otomatik market listesi"
                        )
                    )

                    // İleri Yaş & Güvenlik
                    PersonaCard(
                        icon = "👴",
                        title = "İleri Yaş & Güvenlik",
                        quote = "Ocağı açık unutma derdi yok",
                        features = listOf(
                            "Otomatik kesme sistemi",
                            "Diyetik menüler (tuz/şeker kontrolü)",
                            "Sesli komut desteği",
                            "Yakın bilgilendirme"
                        )
                    )

                    // Mutfak Acemileri
                    PersonaCard(
                        icon = "👨‍🍳",
                        title = "Mutfak Acemileri",
                        quote = "Yumurta bile kıramam diyenler",
                        features = listOf(
                            "Tam otomasyon, sıfır mutfak bilgisi gerekli",
                            "Her adım görsel rehber",
                            "Başarı garantisi",
                            "Basit arayüz"
                        )
                    )
                }
            }

            // TİCARİ ÇÖZÜMLER
            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "TİCARİ ÇÖZÜMLER",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlue
                    )

                    Text(
                        text = "İşletmeniz için özelleştirilmiş çözümler",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )

                    // Restoranlar
                    CommercialCard(
                        icon = "🍽",
                        title = "Restoranlar",
                        features = listOf(
                            "Standart lezzet kalitesi",
                            "Hızlı servis",
                            "Personel maliyeti optimizasyonu"
                        )
                    )

                    // Oteller
                    CommercialCard(
                        icon = "🏨",
                        title = "Oteller",
                        features = listOf(
                            "24/7 mutfak hizmeti",
                            "Çok dilli menü desteği",
                            "Oda servisi entegrasyonu"
                        )
                    )

                    // Hastaneler
                    CommercialCard(
                        icon = "🏥",
                        title = "Hastaneler",
                        features = listOf(
                            "Diyet programı uyumlu",
                            "Hijyen protokolleri",
                            "Alerjen kontrolü"
                        )
                    )

                    // Catering
                    CommercialCard(
                        icon = "🎉",
                        title = "Catering & Etkinlik",
                        features = listOf(
                            "Toplu üretim",
                            "Zamanlı servis",
                            "Çeşit garantisi"
                        )
                    )

                    // Fast Food
                    CommercialCard(
                        icon = "🍔",
                        title = "Fast Food",
                        features = listOf(
                            "Yüksek hız ve verimlilik",
                            "Tutarlı kalite",
                            "Minimum işgücü"
                        )
                    )

                    // Kurumsal Ofisler
                    CommercialCard(
                        icon = "🏢",
                        title = "Kurumsal Ofisler",
                        features = listOf(
                            "Çalışan refahı",
                            "Personel yemekhanesi",
                            "Sağlıklı beslenme programları"
                        )
                    )

                    // Pizzacılar
                    CommercialCard(
                        icon = "🍕",
                        title = "Pizzacılar & Fırınlar",
                        features = listOf(
                            "Otomatik hamur hazırlama",
                            "Malzeme dozajı",
                            "Pişirme takibi"
                        )
                    )

                    // Pastaneler
                    CommercialCard(
                        icon = "🎂",
                        title = "Pastaneler",
                        features = listOf(
                            "Hassas ölçüm",
                            "Karıştırma ve fırınlama",
                            "Dekorasyon desteği"
                        )
                    )

                    // Kafeler
                    CommercialCard(
                        icon = "☕",
                        title = "Kafeler",
                        features = listOf(
                            "Kahvaltı hazırlığı",
                            "Smoothie ve içecekler",
                            "Hızlı ürün çeşitliliği"
                        )
                    )

                    // Market & Hazır Yemek
                    CommercialCard(
                        icon = "🛒",
                        title = "Market & Hazır Yemek",
                        features = listOf(
                            "Günlük üretim",
                            "Paketleme hazır",
                            "RAF ömrü optimizasyonu"
                        )
                    )

                    // Food Truck
                    CommercialCard(
                        icon = "🚚",
                        title = "Food Truck",
                        features = listOf(
                            "Kompakt tasarım",
                            "Mobil kullanım",
                            "Enerji tasarrufu"
                        )
                    )
                }
            }

            // CTA Section
            item {
                PulseCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "🚀",
                            fontSize = 48.sp
                        )

                        Text(
                            text = "Size Uygun Çözümü Bulun",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )

                        Text(
                            text = "Bireysel kullanım veya ticari çözüm, size özel paket hazırlayalım",
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        GlowingButton(
                            text = "Sipariş Ver",
                            onClick = { navController.navigate(Screen.Siparis.route) },
                            modifier = Modifier.fillMaxWidth()
                        )

                        CustomButton(
                            text = "← Geri",
                            onClick = { navController.popBackStack() },
                            modifier = Modifier.fillMaxWidth(),
                            backgroundColor = androidx.compose.ui.graphics.Color.Gray
                        )
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun PersonaCard(
    icon: String,
    title: String,
    quote: String,
    features: List<String>
) {
    GlassCard(modifier = Modifier.fillMaxWidth()) {
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = icon, fontSize = 40.sp)

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Quote
            Text(
                text = "\"$quote\"",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = PrimaryBlue,
                modifier = Modifier.padding(vertical = 4.dp)
            )

            Divider()

            // Features
            features.forEach { feature ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Text(
                        text = "•",
                        color = PrimaryBlue,
                        fontSize = 20.sp,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                    Text(
                        text = feature,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}

@Composable
fun CommercialCard(
    icon: String,
    title: String,
    features: List<String>
) {
    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        cornerRadius = 12.dp
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = icon, fontSize = 32.sp)

                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            // Features
            features.forEach { feature ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Text(
                        text = "✓",
                        color = com.example.yenimobiluygulama.ui.theme.SuccessGreen,
                        fontSize = 16.sp,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                    Text(
                        text = feature,
                        style = MaterialTheme.typography.bodyMedium,
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}
