package com.altomedia.altotap.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.altomedia.altotap.ui.theme.GameGoldPrimary
import com.altomedia.altotap.ui.theme.GameGreenCard
import com.altomedia.altotap.ui.theme.GameGreenCardDark
import com.altomedia.altotap.ui.theme.GameTextDark
import kotlinx.coroutines.delay

data class AdItem(val title: String, val subtitle: String)

@Composable
fun BannerAdView(
    onAdClick: (AdItem) -> Unit,
    modifier: Modifier = Modifier
) {
    val ads = remember {
        listOf(
            AdItem("🎬 NONTON DAPAT CUAN", "+1.500 KOIN + 1 SPIN GRATIS"),
            AdItem("💰 BONUS ENERGI", "+100 Energi Gratis Sekarang!"),
            AdItem("🎁 TONTON & MENANG", "Dapatkan Hadiah Eksklusif!")
        )
    }

    var currentAdIndex by remember { mutableStateOf(0) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(4000L)
            currentAdIndex = (currentAdIndex + 1) % ads.size
        }
    }

    val currentAd = ads[currentAdIndex]

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(44.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(
                Brush.horizontalGradient(
                    listOf(GameGreenCardDark, Color(0xFF0E5A1D), GameGreenCardDark)
                )
            )
            .border(1.5.dp, GameGoldPrimary.copy(alpha = 0.6f), RoundedCornerShape(12.dp))
            .clickable { onAdClick(currentAd) },
        contentAlignment = Alignment.Center
    ) {
        androidx.compose.foundation.layout.Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.Center
        ) {
            Text(
                text = currentAd.title,
                fontSize = 12.sp,
                fontWeight = FontWeight.Black,
                color = GameGoldPrimary
            )
            Text(
                text = "  |  ",
                fontSize = 11.sp,
                color = Color.White.copy(alpha = 0.4f)
            )
            Text(
                text = currentAd.subtitle,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}
