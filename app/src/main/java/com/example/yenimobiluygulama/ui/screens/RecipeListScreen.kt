package com.example.yenimobiluygulama.ui.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.yenimobiluygulama.data.Recipe
import com.example.yenimobiluygulama.navigation.Screen
import com.example.yenimobiluygulama.ui.components.*
import com.example.yenimobiluygulama.ui.theme.PrimaryBlue
import com.example.yenimobiluygulama.ui.theme.SuccessGreen
import com.example.yenimobiluygulama.ui.viewmodel.RecipeUiState
import com.example.yenimobiluygulama.ui.viewmodel.RecipeViewModel
import kotlinx.coroutines.delay

@Composable
fun RecipeListScreen(
    navController: NavController,
    recipeViewModel: RecipeViewModel = viewModel()
) {
    var selectedFilter by remember { mutableStateOf("Tümü") }

    val uiState by recipeViewModel.uiState.collectAsState()
    val categories by recipeViewModel.categories.collectAsState()

    // uiState'e bağlı türetilmiş liste — state değişince otomatik güncellenir
    val recipes = remember(uiState, selectedFilter) {
        val all = when (val s = uiState) {
            is RecipeUiState.Success -> s.recipes
            is RecipeUiState.Error   -> s.recipes
            else -> emptyList()
        }
        if (selectedFilter == "Tümü") all
        else all.filter { it.tags.contains(selectedFilter) }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        GradientBackground()

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Keşfet",
                    style = MaterialTheme.typography.displayLarge,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlue
                )

                Spacer(modifier = Modifier.height(8.dp))

                // API bağlantı durumu
                when (uiState) {
                    is RecipeUiState.Success -> {
                        if ((uiState as RecipeUiState.Success).fromApi) {
                            HudBadge(
                                text = "● API'den yüklendi",
                                backgroundColor = SuccessGreen.copy(alpha = 0.15f),
                                textColor = SuccessGreen
                            )
                        }
                    }
                    is RecipeUiState.Error -> {
                        HudBadge(
                            text = "⚠ Yerel veri (${(uiState as RecipeUiState.Error).message})",
                            backgroundColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.3f),
                            textColor = MaterialTheme.colorScheme.error
                        )
                    }
                    else -> {}
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Filtreler
                if (categories.isNotEmpty()) {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(categories) { filter ->
                            HudBadge(
                                text = filter,
                                modifier = Modifier.clickable { selectedFilter = filter },
                                backgroundColor = if (selectedFilter == filter)
                                    PrimaryBlue.copy(alpha = 0.3f)
                                else
                                    MaterialTheme.colorScheme.surfaceVariant,
                                textColor = if (selectedFilter == filter)
                                    PrimaryBlue
                                else
                                    MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }

            // Loading durumu
            if (uiState is RecipeUiState.Loading) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            CircularProgressIndicator(color = PrimaryBlue)
                            Text(
                                text = "Tarifler yükleniyor...",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )
                        }
                    }
                }
            }

            itemsIndexed(recipes) { index, recipe ->
                AnimatedRecipeCard(
                    recipe = recipe,
                    delay = index * 80,
                    onClick = {
                        navController.navigate("${Screen.RecipeDetail.route}/${recipe.id}")
                    }
                )
            }

            item {
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun AnimatedRecipeCard(
    recipe: Recipe,
    delay: Int = 0,
    onClick: () -> Unit
) {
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

    val offsetY by animateFloatAsState(
        targetValue = if (visible) 0f else 30f,
        animationSpec = tween(400),
        label = "offsetY"
    )

    GlassCard(
        modifier = Modifier
            .fillMaxWidth()
            .offset(y = offsetY.dp)
            .alpha(alpha)
            .clickable(onClick = onClick)
            .animateContentSize()
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Resim
            if (recipe.imageUrl.isNotBlank()) {
                AsyncImage(
                    model = recipe.imageUrl,
                    contentDescription = recipe.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
            }

            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = recipe.name,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = recipe.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                }

                HudBadge(
                    text = recipe.difficulty,
                    textColor = when (recipe.difficulty) {
                        "Kolay" -> SuccessGreen
                        "Orta" -> PrimaryBlue
                        else -> MaterialTheme.colorScheme.secondary
                    }
                )
            }

            // İstatistikler
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                RecipeStat(icon = "⏱", text = "${recipe.prepTime + recipe.cookTime} dk")
                RecipeStat(icon = "🔥", text = "${recipe.calories} kcal")
                RecipeStat(icon = "💪", text = "${recipe.protein}g protein")
            }

            // Etiketler
            if (recipe.tags.isNotEmpty()) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    recipe.tags.take(3).forEach { tag ->
                        HudBadge(
                            text = tag,
                            backgroundColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                            textColor = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun RecipeStat(icon: String, text: String) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = icon, fontSize = 16.sp)
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
        )
    }
}
