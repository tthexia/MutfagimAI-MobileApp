package com.example.yenimobiluygulama.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.yenimobiluygulama.data.Product
import com.example.yenimobiluygulama.data.calculateOrderTotals
import com.example.yenimobiluygulama.ui.components.*
import com.example.yenimobiluygulama.ui.theme.PrimaryBlue

@Composable
fun Step2DeliveryInfo(
    customerName: String,
    onNameChange: (String) -> Unit,
    customerEmail: String,
    onEmailChange: (String) -> Unit,
    customerPhone: String,
    onPhoneChange: (String) -> Unit,
    deliveryAddress: String,
    onAddressChange: (String) -> Unit,
    deliveryCity: String,
    onCityChange: (String) -> Unit,
    deliveryDistrict: String,
    onDistrictChange: (String) -> Unit,
    deliveryPostalCode: String,
    onPostalCodeChange: (String) -> Unit,
    selectedProduct: Product?,
    onNext: () -> Unit,
    onBack: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Teslimat Bilgileri",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }

        item {
            InfoBox(
                icon = "📦",
                title = "Ücretsiz Kargo & Kurulum",
                description = "Ürün kargosuz ve profesyonel kurulum ile teslim edilir"
            )
        }

        item {
            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "İletişim Bilgileri",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    OutlinedTextField(
                        value = customerName,
                        onValueChange = onNameChange,
                        label = { Text("Ad Soyad *") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PrimaryBlue,
                            focusedLabelColor = PrimaryBlue
                        )
                    )

                    OutlinedTextField(
                        value = customerEmail,
                        onValueChange = onEmailChange,
                        label = { Text("E-posta *") },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PrimaryBlue,
                            focusedLabelColor = PrimaryBlue
                        )
                    )

                    OutlinedTextField(
                        value = customerPhone,
                        onValueChange = onPhoneChange,
                        label = { Text("Telefon *") },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PrimaryBlue,
                            focusedLabelColor = PrimaryBlue
                        ),
                        placeholder = { Text("0XXX XXX XX XX") }
                    )
                }
            }
        }

        item {
            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Teslimat Adresi",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    OutlinedTextField(
                        value = deliveryAddress,
                        onValueChange = onAddressChange,
                        label = { Text("Adres *") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PrimaryBlue,
                            focusedLabelColor = PrimaryBlue
                        )
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedTextField(
                            value = deliveryCity,
                            onValueChange = onCityChange,
                            label = { Text("İl *") },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = PrimaryBlue,
                                focusedLabelColor = PrimaryBlue
                            )
                        )

                        OutlinedTextField(
                            value = deliveryDistrict,
                            onValueChange = onDistrictChange,
                            label = { Text("İlçe") },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = PrimaryBlue,
                                focusedLabelColor = PrimaryBlue
                            )
                        )
                    }

                    OutlinedTextField(
                        value = deliveryPostalCode,
                        onValueChange = onPostalCodeChange,
                        label = { Text("Posta Kodu") },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PrimaryBlue,
                            focusedLabelColor = PrimaryBlue
                        )
                    )
                }
            }
        }

        item {
            // Order Summary
            selectedProduct?.let { product ->
                val totals = product.calculateOrderTotals()
                OrderSummaryCard(
                    productName = product.name,
                    productPrice = product.price,
                    quantity = 1,
                    subtotal = totals.subtotal,
                    taxAmount = totals.taxAmount,
                    shippingCost = totals.shippingCost,
                    installationCost = totals.installationCost,
                    total = totals.total
                )
            }
        }

        item {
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
                    enabled = customerName.isNotBlank() && customerEmail.isNotBlank() &&
                            customerPhone.isNotBlank() && deliveryAddress.isNotBlank() &&
                            deliveryCity.isNotBlank()
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun Step3Payment(
    cardHolderName: String,
    onCardHolderChange: (String) -> Unit,
    cardNumber: String,
    onCardNumberChange: (String) -> Unit,
    expiryDate: String,
    onExpiryChange: (String) -> Unit,
    cvv: String,
    onCvvChange: (String) -> Unit,
    selectedInstallment: Int,
    onInstallmentChange: (Int) -> Unit,
    selectedProduct: Product?,
    onComplete: () -> Unit,
    onBack: () -> Unit
) {
    val installmentOptions = listOf(1, 3, 6, 9, 12)

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Ödeme Bilgileri",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }

        item {
            InfoBox(
                icon = "🔒",
                title = "Güvenli Ödeme",
                description = "Ödeme bilgileriniz 256-bit SSL sertifikası ile korunmaktadır"
            )
        }

        item {
            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Kart Bilgileri",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    OutlinedTextField(
                        value = cardNumber,
                        onValueChange = { if (it.length <= 19) onCardNumberChange(it) },
                        label = { Text("Kart Numarası *") },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PrimaryBlue,
                            focusedLabelColor = PrimaryBlue
                        ),
                        placeholder = { Text("1234 5678 9012 3456") },
                        trailingIcon = {
                            Text("💳", fontSize = 20.sp)
                        }
                    )

                    OutlinedTextField(
                        value = cardHolderName,
                        onValueChange = onCardHolderChange,
                        label = { Text("Kart Sahibinin Adı *") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PrimaryBlue,
                            focusedLabelColor = PrimaryBlue
                        ),
                        placeholder = { Text("AD SOYAD") }
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedTextField(
                            value = expiryDate,
                            onValueChange = { if (it.length <= 5) onExpiryChange(it) },
                            label = { Text("Son Kullanma *") },
                            modifier = Modifier.weight(1f),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = PrimaryBlue,
                                focusedLabelColor = PrimaryBlue
                            ),
                            placeholder = { Text("MM/YY") }
                        )

                        OutlinedTextField(
                            value = cvv,
                            onValueChange = { if (it.length <= 3) onCvvChange(it) },
                            label = { Text("CVV *") },
                            modifier = Modifier.weight(1f),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = PrimaryBlue,
                                focusedLabelColor = PrimaryBlue
                            ),
                            placeholder = { Text("123") }
                        )
                    }
                }
            }
        }

        item {
            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Taksit Seçenekleri",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    installmentOptions.forEach { installment ->
                        val isSelected = selectedInstallment == installment
                        val monthlyAmount = selectedProduct?.let {
                            val totals = it.calculateOrderTotals()
                            totals.total / installment
                        } ?: 0.0

                        InstallmentOption(
                            installments = installment,
                            monthlyAmount = monthlyAmount,
                            isSelected = isSelected,
                            onClick = { onInstallmentChange(installment) }
                        )
                    }
                }
            }
        }

        item {
            selectedProduct?.let { product ->
                val totals = product.calculateOrderTotals()
                OrderSummaryCard(
                    productName = product.name,
                    productPrice = product.price,
                    quantity = 1,
                    subtotal = totals.subtotal,
                    taxAmount = totals.taxAmount,
                    shippingCost = totals.shippingCost,
                    installationCost = totals.installationCost,
                    total = totals.total
                )
            }
        }

        item {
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

                GlowingButton(
                    text = "Siparişi Tamamla",
                    onClick = onComplete,
                    modifier = Modifier.weight(2f)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun InstallmentOption(
    installments: Int,
    monthlyAmount: Double,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor = if (isSelected) PrimaryBlue.copy(alpha = 0.1f) else Color.Transparent
    val borderColor = if (isSelected) PrimaryBlue else Color.LightGray

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .then(
                if (isSelected) {
                    Modifier.border(2.dp, borderColor, RoundedCornerShape(12.dp))
                } else {
                    Modifier.border(1.dp, borderColor, RoundedCornerShape(12.dp))
                }
            )
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = if (installments == 1) "Tek Çekim" else "$installments Taksit",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "₺${String.format("%,.2f", monthlyAmount)} / ay",
                style = MaterialTheme.typography.bodyMedium,
                color = PrimaryBlue
            )
        }

        if (isSelected) {
            Text(
                text = "✓",
                fontSize = 24.sp,
                color = PrimaryBlue
            )
        }
    }
}
