package com.example.yenimobiluygulama.ui.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.yenimobiluygulama.data.api.ApiClient
import com.example.yenimobiluygulama.data.api.RobotIslemRequest
import com.example.yenimobiluygulama.data.auth.AuthRepository
import com.example.yenimobiluygulama.data.repository.MutfagimRepository
import com.example.yenimobiluygulama.ui.components.*
import com.example.yenimobiluygulama.ui.theme.PrimaryBlue
import com.example.yenimobiluygulama.ui.theme.SuccessGreen
import com.example.yenimobiluygulama.ui.viewmodel.RecipeViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.compose.runtime.rememberCoroutineScope

private const val ROBOT_ID = "6960dfd7be99091c122d58b0"

@Composable
fun RecipeDetailScreen(
    navController: NavController,
    recipeId: Int,
    recipeViewModel: RecipeViewModel = viewModel()
) {
    // Önce ViewModel cache'inden, yoksa singleton repository cache'inden al
    val recipe = recipeViewModel.getRecipeById(recipeId)
        ?: MutfagimRepository.getRecipeById(recipeId)

    if (recipe == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Tarif bulunamadı")
        }
        return
    }

    var cookingStarted by remember { mutableStateOf(false) }
    var cookingError by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()

    Box(modifier = Modifier.fillMaxSize()) {
        GradientBackground()

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(16.dp))

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = recipe.name,
                        style = MaterialTheme.typography.displayLarge,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlue
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = recipe.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        HudBadge(text = recipe.difficulty)
                        if (recipe.prepTime > 0)
                            HudBadge(text = "${recipe.prepTime} dk")
                        if (recipe.calories > 0)
                            HudBadge(text = "${recipe.calories} kcal")
                        if (recipe.servingSize.isNotBlank())
                            HudBadge(text = "👥 ${recipe.servingSize}")
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
            }

            // Besin Değerleri (sadece API'den gelen gerçek veriler varsa)
            if (recipe.protein > 0 || recipe.carbs > 0 || recipe.fat > 0) {
                item {
                    PulseCard(modifier = Modifier.fillMaxWidth()) {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text(
                                text = "Besin Değerleri",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Divider()
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceAround
                            ) {
                                NutritionItem("💪 Protein", "${recipe.protein}g")
                                NutritionItem("🍞 Karb", "${recipe.carbs}g")
                                NutritionItem("🥑 Yağ", "${recipe.fat}g")
                            }
                        }
                    }
                }
            }

            // Malzemeler
            if (recipe.ingredients.isNotEmpty()) {
                item {
                    GlassCard(modifier = Modifier.fillMaxWidth()) {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text(
                                text = "Malzemeler",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Divider()
                            recipe.ingredients.forEachIndexed { index, ingredient ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    HudBadge(
                                        text = "${index + 1}",
                                        backgroundColor = PrimaryBlue.copy(alpha = 0.15f),
                                        textColor = PrimaryBlue
                                    )
                                    Text(
                                        text = ingredient,
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Gerekli Araçlar (API'den gelen yeni alan)
            if (recipe.requiredTools.isNotEmpty()) {
                item {
                    GlassCard(modifier = Modifier.fillMaxWidth()) {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text(
                                text = "Gerekli Araçlar",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Divider()
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                recipe.requiredTools.forEach { tool ->
                                    HudBadge(
                                        text = "🍳 $tool",
                                        backgroundColor = MaterialTheme.colorScheme.surfaceVariant,
                                        textColor = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Hazırlama Adımları başlık
            item {
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(
                            text = "Hazırlama Adımları",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Divider()
                    }
                }
            }

            itemsIndexed(recipe.steps) { index, step ->
                AnimatedStepCard(
                    stepNumber = index + 1,
                    stepText = step,
                    delay = index * 100
                )
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))

                if (!cookingStarted) {
                    GlowingButton(
                        text = "🤖 Pişirmeyi Başlat",
                        onClick = {
                            cookingError = null
                            cookingStarted = true
                            scope.launch {
                                try {
                                    ApiClient.apiService.robotIslem(
                                        RobotIslemRequest(
                                            robotId = ROBOT_ID,
                                            islemTipi = "YEMEK_KOMUTU",
                                            aciklama = recipe.name,
                                            kullaniciId = AuthRepository.getUserId().orEmpty()
                                        )
                                    )
                                } catch (e: Exception) {
                                    cookingStarted = false
                                    cookingError = "Komut gönderilemedi: ${e.message}"
                                }
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                    cookingError?.let { msg ->
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = msg, color = MaterialTheme.colorScheme.error)
                    }
                } else {
                    PulseCard(modifier = Modifier.fillMaxWidth()) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = "Robot Hazırlıyor...",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = SuccessGreen
                            )
                            ScanningEffect(isScanning = true)
                            Text(
                                text = "Malzemeler taranıyor ve hazırlanıyor",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                CustomButton(
                    text = "Geri",
                    onClick = { navController.popBackStack() },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun NutritionItem(label: String, value: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = PrimaryBlue
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
        )
    }
}

@Composable
fun AnimatedStepCard(stepNumber: Int, stepText: String, delay: Int = 0) {
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(delay.toLong())
        visible = true
    }

    val alpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(400),
        label = "alpha"
    )
    val offsetX by animateFloatAsState(
        targetValue = if (visible) 0f else -30f,
        animationSpec = tween(400),
        label = "offsetX"
    )

    GlassCard(
        modifier = Modifier
            .fillMaxWidth()
            .offset(x = offsetX.dp)
            .alpha(alpha)
            .animateContentSize()
    ) {
        Row(
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            HudBadge(
                text = stepNumber.toString(),
                backgroundColor = PrimaryBlue.copy(alpha = 0.2f),
                textColor = PrimaryBlue
            )
            Text(
                text = stepText,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.weight(1f)
            )
        }
    }
}
