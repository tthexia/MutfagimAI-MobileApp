package com.example.yenimobiluygulama.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.yenimobiluygulama.data.*
import com.example.yenimobiluygulama.ui.components.*
import com.example.yenimobiluygulama.ui.theme.PrimaryBlue
import com.example.yenimobiluygulama.ui.theme.SuccessGreen

@Composable
fun SiparisScreen(navController: NavController) {
    var currentStep by remember { mutableStateOf(1) }
    var selectedProduct by remember { mutableStateOf<Product?>(null) }
    var customerName by remember { mutableStateOf("") }
    var customerEmail by remember { mutableStateOf("") }
    var customerPhone by remember { mutableStateOf("") }
    var deliveryAddress by remember { mutableStateOf("") }
    var deliveryCity by remember { mutableStateOf("") }
    var deliveryDistrict by remember { mutableStateOf("") }
    var deliveryPostalCode by remember { mutableStateOf("") }
    var cardHolderName by remember { mutableStateOf("") }
    var cardNumber by remember { mutableStateOf("") }
    var expiryDate by remember { mutableStateOf("") }
    var cvv by remember { mutableStateOf("") }
    var selectedInstallment by remember { mutableStateOf(1) }
    var showSuccessDialog by remember { mutableStateOf(false) }

    val stepTitles = listOf("Model Seçimi", "Teslimat Bilgileri", "Ödeme")

    Box(modifier = Modifier.fillMaxSize()) {
        GradientBackground()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Header
            Text(
                text = "Sipariş Ver",
                style = MaterialTheme.typography.displayLarge,
                fontWeight = FontWeight.Bold,
                color = PrimaryBlue,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Step Indicator
            StepIndicator(
                currentStep = currentStep,
                totalSteps = 3,
                stepTitles = stepTitles
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Animated Step Content
            AnimatedContent(
                targetState = currentStep,
                transitionSpec = {
                    slideInHorizontally(
                        initialOffsetX = { if (targetState > initialState) 1000 else -1000 },
                        animationSpec = tween(300)
                    ) + fadeIn() togetherWith
                            slideOutHorizontally(
                                targetOffsetX = { if (targetState > initialState) -1000 else 1000 },
                                animationSpec = tween(300)
                            ) + fadeOut()
                },
                label = "stepTransition"
            ) { step ->
                when (step) {
                    1 -> Step1ProductSelection(
                        selectedProduct = selectedProduct,
                        onProductSelected = { selectedProduct = it },
                        onNext = {
                            if (selectedProduct != null) currentStep = 2
                        },
                        onBack = { navController.popBackStack() }
                    )

                    2 -> Step2DeliveryInfo(
                        customerName = customerName,
                        onNameChange = { customerName = it },
                        customerEmail = customerEmail,
                        onEmailChange = { customerEmail = it },
                        customerPhone = customerPhone,
                        onPhoneChange = { customerPhone = it },
                        deliveryAddress = deliveryAddress,
                        onAddressChange = { deliveryAddress = it },
                        deliveryCity = deliveryCity,
                        onCityChange = { deliveryCity = it },
                        deliveryDistrict = deliveryDistrict,
                        onDistrictChange = { deliveryDistrict = it },
                        deliveryPostalCode = deliveryPostalCode,
                        onPostalCodeChange = { deliveryPostalCode = it },
                        selectedProduct = selectedProduct,
                        onNext = {
                            if (customerName.isNotBlank() && customerEmail.isNotBlank() &&
                                customerPhone.isNotBlank() && deliveryAddress.isNotBlank() &&
                                deliveryCity.isNotBlank()) {
                                currentStep = 3
                            }
                        },
                        onBack = { currentStep = 1 }
                    )

                    3 -> Step3Payment(
                        cardHolderName = cardHolderName,
                        onCardHolderChange = { cardHolderName = it },
                        cardNumber = cardNumber,
                        onCardNumberChange = { cardNumber = it },
                        expiryDate = expiryDate,
                        onExpiryChange = { expiryDate = it },
                        cvv = cvv,
                        onCvvChange = { cvv = it },
                        selectedInstallment = selectedInstallment,
                        onInstallmentChange = { selectedInstallment = it },
                        selectedProduct = selectedProduct,
                        onComplete = { showSuccessDialog = true },
                        onBack = { currentStep = 2 }
                    )
                }
            }
        }

        // Success Dialog
        if (showSuccessDialog) {
            AlertDialog(
                onDismissRequest = { },
                title = {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "✅",
                            fontSize = 48.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Siparişiniz Alındı!")
                    }
                },
                text = {
                    Text(
                        "Siparişiniz başarıyla oluşturuldu. En kısa sürede ${selectedProduct?.name} için sizinle iletişime geçilecektir.\n\nSipariş özeti e-posta adresinize gönderildi.",
                        textAlign = TextAlign.Center
                    )
                },
                confirmButton = {
                    CustomButton(
                        text = "Tamam",
                        onClick = {
                            showSuccessDialog = false
                            navController.popBackStack()
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            )
        }
    }
}

@Composable
fun Step1ProductSelection(
    selectedProduct: Product?,
    onProductSelected: (Product) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Robot Modelini Seçin",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }

        items(MockData.products) { product ->
            ProductCard(
                product = product,
                isSelected = selectedProduct?.id == product.id,
                onClick = { onProductSelected(product) }
            )
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CustomButton(
                    text = "Geri",
                    onClick = onBack,
                    modifier = Modifier.weight(1f),
                    backgroundColor = Color.Gray
                )

                CustomButton(
                    text = "İleri",
                    onClick = onNext,
                    modifier = Modifier.weight(1f),
                    enabled = selectedProduct != null
                )
            }
        }
    }
}

@Composable
fun ProductCard(
    product: Product,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val borderColor = if (isSelected) PrimaryBlue else Color.LightGray

    GlassCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        borderColor = borderColor,
        borderWidth = if (isSelected) 2.dp else 1.dp
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = product.name,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = product.targetAudience,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }

                if (isSelected) {
                    Text(
                        text = "✓",
                        fontSize = 32.sp,
                        color = PrimaryBlue
                    )
                }
            }

            Text(
                text = product.description,
                style = MaterialTheme.typography.bodyMedium
            )

            Divider()

            Text(
                text = "Özellikler:",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold
            )

            product.features.take(4).forEach { feature ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(text = "•", color = PrimaryBlue, fontSize = 16.sp)
                    Text(
                        text = feature,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            if (product.features.size > 4) {
                Text(
                    text = "+${product.features.size - 4} özellik daha...",
                    style = MaterialTheme.typography.labelSmall,
                    color = PrimaryBlue
                )
            }

            Divider()

            Text(
                text = "₺${String.format("%,.2f", product.price)}",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = PrimaryBlue,
                fontSize = 28.sp
            )
        }
    }
}
