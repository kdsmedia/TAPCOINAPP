package com.altomedia.altotap.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.altomedia.altotap.R
import com.altomedia.altotap.ui.theme.GameGoldDark
import com.altomedia.altotap.ui.theme.GameGoldPrimary
import com.altomedia.altotap.ui.theme.GameGreenCardDark

@Composable
fun BottomNavBar(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 8.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        NavIconButton(
            iconRes = R.drawable.img_tab_home,
            contentDescription = "Beranda",
            isSelected = selectedTab == 0,
            onClick = { onTabSelected(0) }
        )

        NavIconButton(
            iconRes = R.drawable.img_tab_tasks,
            contentDescription = "Tugas",
            isSelected = selectedTab == 1,
            onClick = { onTabSelected(1) }
        )

        // Center Upgrade Button
        NavIconButton(
            iconRes = R.drawable.img_tab_upgrade,
            contentDescription = "Upgrade",
            isSelected = selectedTab == 2,
            isCenterBig = true,
            onClick = { onTabSelected(2) }
        )

        NavIconButton(
            iconRes = R.drawable.img_tab_referral,
            contentDescription = "Referral",
            isSelected = selectedTab == 3,
            onClick = { onTabSelected(3) }
        )

        NavIconButton(
            iconRes = R.drawable.img_tab_profile,
            contentDescription = "Profil",
            isSelected = selectedTab == 4,
            onClick = { onTabSelected(4) }
        )
    }
}

@Composable
private fun NavIconButton(
    iconRes: Int,
    contentDescription: String,
    isSelected: Boolean,
    isCenterBig: Boolean = false,
    onClick: () -> Unit
) {
    val sizeDp = if (isCenterBig) 62.dp else 52.dp
    val yOffset = if (isCenterBig) (-8).dp else 0.dp

    val backgroundBrush = if (isCenterBig) {
        Brush.verticalGradient(
            listOf(Color(0xFF88C236), Color(0xFF0C4D19))
        )
    } else {
        Brush.verticalGradient(
            listOf(GameGoldPrimary, GameGoldDark)
        )
    }

    Box(
        modifier = Modifier
            .offset(y = yOffset)
            .size(sizeDp)
            .shadow(if (isSelected) 10.dp else 4.dp, CircleShape)
            .clip(CircleShape)
            .background(backgroundBrush)
            .border(
                width = if (isSelected || isCenterBig) 3.dp else 1.5.dp,
                color = if (isSelected) Color.White else GameGoldPrimary,
                shape = CircleShape
            )
            .clickable { onClick() }
            .padding(3.dp),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = iconRes),
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(sizeDp - 8.dp)
                .clip(CircleShape)
        )
    }
}

