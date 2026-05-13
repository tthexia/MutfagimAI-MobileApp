package com.example.yenimobiluygulama.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.yenimobiluygulama.data.MockData
import com.example.yenimobiluygulama.data.auth.AuthRepository
import com.example.yenimobiluygulama.navigation.Screen
import com.example.yenimobiluygulama.ui.components.*
import com.example.yenimobiluygulama.ui.theme.PrimaryBlue
import com.example.yenimobiluygulama.ui.theme.SuccessGreen
import com.example.yenimobiluygulama.ui.viewmodel.RecipeUiState
import com.example.yenimobiluygulama.ui.viewmodel.RecipeViewModel
import com.example.yenimobiluygulama.ui.viewmodel.RobotUiState
import com.example.yenimobiluygulama.ui.viewmodel.RobotViewModel

@Composable
fun DashboardScreen(
    navController: NavController,
    recipeViewModel: RecipeViewModel = viewModel(),
    robotViewModel: RobotViewModel = viewModel()
) {
    val recipeUiState by recipeViewModel.uiState.collectAsState()
    val robotUiState by robotViewModel.uiState.collectAsState()

    val activeRobot = (robotUiState as? RobotUiState.Success)?.robots?.firstOrNull()

    val recipeCount = when (val s = recipeUiState) {
        is RecipeUiState.Success -> s.recipes.size
        else -> MockData.sampleRecipes.size
    }

    val latestRecipes = remember(recipeUiState) {
        recipeViewModel.allRecipes().take(3)
            .ifEmpty { MockData.sampleRecipes.take(3) }
    }

    // Batarya progress için animasyon
    val batteryProgress = activeRobot?.bataryaYuzdesi?.div(100f) ?: 0.65f
    val animatedBattery by animateFloatAsState(
        targetValue = batteryProgress,
        animationSpec = tween(1000),
        label = "battery"
    )

    Box(modifier = Modifier.fillMaxSize()) {
        GradientBackground()

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(16.dp))

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "Panel",
                        style = MaterialTheme.typography.displayLarge,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlue
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Robot durum badge
                    when (robotUiState) {
                        is RobotUiState.Success -> {
                            if (activeRobot != null) {
                                HudBadge(
                                    text = "● ${activeRobot.adi} robotuna bağlandı",
                                    backgroundColor = SuccessGreen.copy(alpha = 0.15f),
                                    textColor = SuccessGreen
                                )
                            } else {
                                HudBadge(
                                    text = "Aktif robot bulunamadı",
                                    backgroundColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f),
                                    textColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                )
                            }
                        }
                        is RobotUiState.Error -> HudBadge(
                            text = "⚠ Robot bağlantısı yok",
                            backgroundColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.3f),
                            textColor = MaterialTheme.colorScheme.error
                        )
                        else -> HudBadge(text = "Yükleniyor...")
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
            }

            // Robot Durum Kartı
            item {
                PulseCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = if (activeRobot != null)
                                "${activeRobot.adi} robotuna bağlandı"
                            else
                                "Robot Durumu",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = if (activeRobot != null) SuccessGreen else MaterialTheme.colorScheme.onSurface
                        )

                        RadarAnimation(size = 150)

                        if (activeRobot != null) {
                            // Gerçek robot verisi
                            Text(
                                text = "${activeRobot.adi} — ${activeRobot.model}",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlue
                            )

                            Text(
                                text = "Konum: ${activeRobot.konum.ifBlank { "Mutfak" }}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                            )

                            // Batarya
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "🔋 Batarya",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                Text(
                                    text = "%${activeRobot.bataryaYuzdesi}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = if (activeRobot.bataryaYuzdesi > 20) SuccessGreen
                                            else MaterialTheme.colorScheme.error
                                )
                            }

                            LinearProgressIndicator(
                                progress = { animatedBattery },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(4.dp)),
                                color = if (activeRobot.bataryaYuzdesi > 20) SuccessGreen
                                        else MaterialTheme.colorScheme.error
                            )
                        } else {
                            Text(
                                text = "Aktif robot bulunamadı.\nLütfen veritabanından robot ekleyin veya mevcut robotu aktifleştirin.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )
                        }
                    }
                }
            }

            // İstatistikler
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    GlassCard(modifier = Modifier.weight(1f), cornerRadius = 12.dp) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(text = "📚", fontSize = 32.sp)
                            AnimatedCounter(targetValue = recipeCount)
                            Text(text = "Tarif", style = MaterialTheme.typography.labelSmall)
                        }
                    }

                    GlassCard(modifier = Modifier.weight(1f), cornerRadius = 12.dp) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(text = "🤖", fontSize = 32.sp)
                            AnimatedCounter(
                                targetValue = (robotUiState as? RobotUiState.Success)?.robots?.size ?: 0
                            )
                            Text(text = "Robot", style = MaterialTheme.typography.labelSmall)
                        }
                    }

                    GlassCard(modifier = Modifier.weight(1f), cornerRadius = 12.dp) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(text = "⏱", fontSize = 32.sp)
                            AnimatedCounter(targetValue = 120, suffix = "dk")
                            Text(text = "Tasarruf", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }

            // Hızlı İşlemler
            item {
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(
                            text = "Hızlı İşlemler",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        CustomButton(
                            text = "🔍 Dolabı Tara",
                            onClick = { },
                            modifier = Modifier.fillMaxWidth()
                        )
                        CustomButton(
                            text = "🍽 Tarif Öner",
                            onClick = {
                                val userId = AuthRepository.getUserId()
                                if (!userId.isNullOrBlank()) {
                                    navController.navigate("${Screen.Oneri.route}/$userId")
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        )
                        CustomButton(
                            text = "📊 Besin Değerleri",
                            onClick = { },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            // Son Tarifler (API'den)
            if (latestRecipes.isNotEmpty()) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(
                            text = "Son Tarifler",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )

                        latestRecipes.forEach { recipe ->
                            GlassCard(
                                modifier = Modifier.fillMaxWidth(),
                                cornerRadius = 12.dp
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = recipe.name,
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = buildString {
                                                if (recipe.prepTime > 0) append("${recipe.prepTime} dk")
                                                if (recipe.servingSize.isNotBlank()) {
                                                    if (recipe.prepTime > 0) append(" • ")
                                                    append(recipe.servingSize)
                                                }
                                            },
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                        )
                                    }

                                    if (recipe.tags.isNotEmpty()) {
                                        HudBadge(text = recipe.tags.first())
                                    } else {
                                        HudBadge(text = recipe.difficulty)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(32.dp)) }
        }
    }
}
