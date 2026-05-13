package com.example.yenimobiluygulama.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.yenimobiluygulama.navigation.Screen
import com.example.yenimobiluygulama.ui.components.*
import com.example.yenimobiluygulama.ui.theme.PrimaryBlue
import com.example.yenimobiluygulama.ui.theme.AccentOrange
import com.example.yenimobiluygulama.ui.theme.SuccessGreen

@Composable
fun HomeScreen(navController: NavController) {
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
                        text = "Geleceğin Şefi",
                        style = MaterialTheme.typography.displayLarge,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlue,
                        modifier = Modifier.scale(scale),
                        fontSize = 40.sp
                    )

                    Text(
                        text = "Yemeğinizi Robotunuz Hazırlasın",
                        style = MaterialTheme.typography.titleLarge,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onBackground,
                        fontSize = 22.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Yapay zeka destekli otonom mutfak robotu ile günlük yemek hazırlığını otomatikleştirin",
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Radar Animation
                    RadarAnimation(size = 180)

                    Spacer(modifier = Modifier.height(16.dp))

                    // Quick Action Buttons
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        CustomButton(
                            text = "🍽 Tarifler",
                            onClick = { navController.navigate(Screen.Recipes.route) },
                            modifier = Modifier.weight(1f)
                        )

                        GlowingButton(
                            text = "📦 Sipariş Ver",
                            onClick = { navController.navigate(Screen.Siparis.route) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // Stats Section
            item {
                PulseCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "Neden Mutfağım.ai?",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            StatItem(icon = "⏱", value = "65", suffix = "%", label = "Zaman\nTasarrufu")
                            StatItem(icon = "🍽", value = "200", suffix = "+", label = "Tarif\nÇeşidi")
                            StatItem(icon = "⭐", value = "4.8", suffix = "", label = "Kullanıcı\nPuanı")
                        }
                    }
                }
            }

            // 4 Adımlı İşlem Akışı
            item {
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "Nasıl Çalışır?",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "4 basit adımda yemeğiniz hazır",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        ProcessStepAnimated(
                            number = "1",
                            title = "AI Analizi",
                            description = "Dolabınızdaki malzemeler taranır ve tanınır",
                            delay = 0
                        )
                        ProcessStepAnimated(
                            number = "2",
                            title = "Öneri & Seçim",
                            description = "Size özel 3 sağlıklı tarif önerilir",
                            delay = 200
                        )
                        ProcessStepAnimated(
                            number = "3",
                            title = "Otomotize Pişirme",
                            description = "Robot malzemeleri hazırlar ve pişirir",
                            delay = 400
                        )
                        ProcessStepAnimated(
                            number = "4",
                            title = "Servis Hazır",
                            description = "Yemeğiniz tabağa servis edilir",
                            delay = 600
                        )
                    }
                }
            }

            // Feature Cards
            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Öne Çıkan Özellikler",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    FeatureCard(
                        icon = "🤖",
                        title = "Görsel Zeka & AI",
                        description = "Bilgisayarlı görü ile gerçek zamanlı ürün tanıma, tazelik kontrolü ve makro besin hesaplama",
                        features = listOf(
                            "Barkod olmadan ürün tanıma",
                            "Görsel tazelik analizi",
                            "Otomatik besin değeri hesaplama"
                        )
                    )

                    FeatureCard(
                        icon = "🦾",
                        title = "Robotik Tutucu Sistemi",
                        description = "3 parmaklı modüler uçlar ile hassas kavrama ve otomatik alet değişimi",
                        features = listOf(
                            "Yumurtadan sebzeye hassas tutuş",
                            "Otomatik spatula/çırpma teli değişimi",
                            "80-120cm kol uzunluğu"
                        )
                    )

                    FeatureCard(
                        icon = "📱",
                        title = "Cross-Platform Yönetim",
                        description = "Web, iOS ve Android üzerinden senkronize kontrol ve tarif yönetimi",
                        features = listOf(
                            "Bulut senkronizasyonu",
                            "Geçmiş tarifler ve puanlama",
                            "Uzaktan başlatma özelliği"
                        )
                    )
                }
            }

            // Benefits Section
            item {
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Avantajlar",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )

                        Divider()

                        BenefitItem(
                            icon = "⏱",
                            title = "Zaman Tasarrufu",
                            description = "Günde ortalama 2 saat kazanın"
                        )

                        BenefitItem(
                            icon = "🍽",
                            title = "Kişiselleştirilmiş Diyet",
                            description = "Beslenme ihtiyaçlarınıza özel menüler"
                        )

                        BenefitItem(
                            icon = "♻",
                            title = "Sıfır Atık Hedefi",
                            description = "Akıllı malzeme yönetimi ile israf önleme"
                        )

                        BenefitItem(
                            icon = "🤖",
                            title = "Tam Otomatik",
                            description = "Hazırlıktan servise kadar tüm süreç"
                        )

                        BenefitItem(
                            icon = "🔒",
                            title = "Güvenli & Hijyenik",
                            description = "Otomatik temizlik ve dezenfeksiyon"
                        )

                        BenefitItem(
                            icon = "📊",
                            title = "Besin Takibi",
                            description = "Günlük kalori ve makro besin raporu"
                        )
                    }
                }
            }

            // Who is it for?
            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Kimler İçin?",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        QuickTargetCard(
                            icon = "💼",
                            title = "Profesyoneller",
                            modifier = Modifier.weight(1f)
                        )
                        QuickTargetCard(
                            icon = "🎓",
                            title = "Öğrenciler",
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        QuickTargetCard(
                            icon = "👨‍👩‍👧‍👦",
                            title = "Aileler",
                            modifier = Modifier.weight(1f)
                        )
                        QuickTargetCard(
                            icon = "🥗",
                            title = "Sağlık Odaklı",
                            modifier = Modifier.weight(1f)
                        )
                    }

                    CustomButton(
                        text = "Tüm Hedef Kitleyi Gör",
                        onClick = { navController.navigate(Screen.KimlerIcin.route) },
                        modifier = Modifier.fillMaxWidth()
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
                            text = "Mutfak Devrimi Başlasın!",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )

                        Text(
                            text = "Mutfağınıza geleceği getirin. Bugün sipariş verin, hayatınız değişsin.",
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        GlowingButton(
                            text = "Hemen Sipariş Ver",
                            onClick = { navController.navigate(Screen.Siparis.route) },
                            modifier = Modifier.fillMaxWidth()
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            CustomButton(
                                text = "Robot Hakkında",
                                onClick = { navController.navigate(Screen.Robot.route) },
                                modifier = Modifier.weight(1f),
                                backgroundColor = Color.Gray
                            )

                            CustomButton(
                                text = "Panel",
                                onClick = { navController.navigate(Screen.Dashboard.route) },
                                modifier = Modifier.weight(1f),
                                backgroundColor = Color.Gray
                            )
                        }
                    }
                }
            }

            // Footer Info
            item {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Ücretsiz Kargo & Kurulum",
                        style = MaterialTheme.typography.bodyMedium,
                        color = SuccessGreen,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Yardım: 0850 123 45 67",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun StatItem(icon: String, value: String, suffix: String, label: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(text = icon, fontSize = 32.sp)
        Row(verticalAlignment = Alignment.Bottom) {
            AnimatedCounter(targetValue = value.toIntOrNull() ?: 0, suffix = suffix)
        }
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
            fontSize = 11.sp
        )
    }
}

@Composable
fun FeatureCard(
    icon: String,
    title: String,
    description: String,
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

            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
            )

            Divider()

            features.forEach { feature ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "✓", color = SuccessGreen, fontSize = 16.sp)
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
fun BenefitItem(icon: String, title: String, description: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Text(text = icon, fontSize = 24.sp)

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = description,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )
        }
    }
}

@Composable
fun QuickTargetCard(icon: String, title: String, modifier: Modifier = Modifier) {
    GlassCard(
        modifier = modifier,
        cornerRadius = 12.dp
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(text = icon, fontSize = 32.sp)
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }
    }
}
