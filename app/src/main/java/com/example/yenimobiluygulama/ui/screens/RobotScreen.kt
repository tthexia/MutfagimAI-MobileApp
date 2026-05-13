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
import com.example.yenimobiluygulama.ui.theme.SuccessGreen

@Composable
fun RobotScreen(navController: NavController) {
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
                        text = "🤖",
                        fontSize = 64.sp,
                        modifier = Modifier.scale(scale)
                    )

                    Text(
                        text = "Robot Hakkında",
                        style = MaterialTheme.typography.displayLarge,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlue,
                        fontSize = 36.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // System Status
                    PulseCard(modifier = Modifier.fillMaxWidth()) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "Prototip Versiyon: V4",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlue
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {
                                SystemStatusItem("DURUM", "AKTİF", SuccessGreen)
                                SystemStatusItem("ISI", "24°C", PrimaryBlue)
                                SystemStatusItem("GECİKME", "12ms", PrimaryBlue)
                            }
                        }
                    }
                }
            }

            // Donanım Mimarisi
            item {
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "Donanım Mimarisi",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Havacılık sınıfı malzeme ve 7-eksenli robotik tasarım",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                        )

                        Divider()

                        HardwareFeature(
                            icon = "⚙",
                            title = "Fırçasız Motor",
                            value = "40.000 RPM tork"
                        )

                        HardwareFeature(
                            icon = "👁",
                            title = "LIDAR + Termal Görüş",
                            value = "Gelişmiş algılama sistemi"
                        )

                        HardwareFeature(
                            icon = "🦾",
                            title = "Karbon Fiber Gövde",
                            value = "Hafif ve dayanıklı yapı"
                        )

                        HardwareFeature(
                            icon = "🎯",
                            title = "7-Eksenli Tasarım",
                            value = "360° hareket özgürlüğü"
                        )
                    }
                }
            }

            // Sistem Spesifikasyonları
            item {
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "Sistem Spesifikasyonları",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )

                        Divider()

                        SpecificationItem(
                            label = "Nöromorfik Çip",
                            value = "5 TOPS işlem gücü"
                        )

                        SpecificationItem(
                            label = "Bellek",
                            value = "8GB LPDDR5"
                        )

                        SpecificationItem(
                            label = "Depolama",
                            value = "128GB NVMe"
                        )

                        SpecificationItem(
                            label = "Enerji Verimliliği",
                            value = "%92"
                        )

                        SpecificationItem(
                            label = "UV-C Sterilizasyon",
                            value = "Otomatik protokol"
                        )

                        Divider()

                        Text(
                            text = "Bağlantı Seçenekleri",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            HudBadge(text = "Wi-Fi 6E")
                            HudBadge(text = "Bluetooth 5.3")
                            HudBadge(text = "Matter")
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            HudBadge(text = "REST API")
                            HudBadge(text = "WebSocket")
                        }
                    }
                }
            }

            // Performans Kıyaslaması
            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Performans Kıyaslaması",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Robot vs İnsan Şef",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )

                    GlassCard(modifier = Modifier.fillMaxWidth()) {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            PerformanceRow(
                                metric = "Sıcaklık Kontrolü",
                                robotValue = "±0.5°C",
                                humanValue = "±5°C",
                                robotBetter = true
                            )

                            Divider()

                            PerformanceRow(
                                metric = "Doğrama Hızı",
                                robotValue = "240 dilim/dk",
                                humanValue = "60 dilim/dk",
                                robotBetter = true
                            )

                            Divider()

                            PerformanceRow(
                                metric = "Ölçüm Doğruluğu",
                                robotValue = "%99.9",
                                humanValue = "%85",
                                robotBetter = true
                            )

                            Divider()

                            PerformanceRow(
                                metric = "Çalışma Süresi",
                                robotValue = "24/7",
                                humanValue = "8-10 saat",
                                robotBetter = true
                            )
                        }
                    }
                }
            }

            // CTA Section
            item {
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "🚀",
                            fontSize = 48.sp
                        )

                        Text(
                            text = "Robotunuzu Sipariş Edin",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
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
fun SystemStatusItem(label: String, value: String, color: androidx.compose.ui.graphics.Color) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
            fontSize = 10.sp
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            color = color
        )
    }
}

@Composable
fun HardwareFeature(icon: String, title: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = icon, fontSize = 28.sp)

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = value,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )
        }
    }
}

@Composable
fun SpecificationItem(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun PerformanceRow(
    metric: String,
    robotValue: String,
    humanValue: String,
    robotBetter: Boolean
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = metric,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "🤖 Robot",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
                Text(
                    text = robotValue,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (robotBetter) SuccessGreen else PrimaryBlue
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = "👨‍🍳 İnsan",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
                Text(
                    text = humanValue,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
