package com.example.yenimobiluygulama.ui.theme

import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont
import androidx.compose.ui.unit.sp
import com.example.yenimobiluygulama.R
import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle


val provider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage = "com.google.android.gms",
    certificates = R.array.com_google_android_gms_fonts_certs
)

val OrbitronFont = FontFamily(
    Font(GoogleFont("Orbitron"), provider, FontWeight.Bold)
)

val ShareTechFont = FontFamily(
    Font(GoogleFont("Share Tech Mono"), provider, FontWeight.Normal)
)

val AppTypography = Typography(
    displayLarge = TextStyle(fontFamily = OrbitronFont, fontSize = 32.sp, fontWeight = FontWeight.Bold, color = TextPrimary),
    titleLarge = TextStyle(fontFamily = OrbitronFont, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = TextPrimary),
    bodyMedium = TextStyle(fontFamily = ShareTechFont, fontSize = 14.sp, color = TextSecondary),
    labelSmall = TextStyle(fontFamily = ShareTechFont, fontSize = 11.sp, color = TextDim)
)