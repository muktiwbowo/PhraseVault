package com.svault.phrasevault.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.outlined.Face
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.svault.phrasevault.data.Phrase
import com.svault.phrasevault.data.PhraseCategory
import com.svault.phrasevault.ui.components.InfoCard
import com.svault.phrasevault.ui.theme.PhraseVaultTheme
import com.svault.phrasevault.ui.theme.accent
import com.svault.phrasevault.ui.theme.border
import com.svault.phrasevault.ui.theme.paper
import java.io.File

@Composable
fun DetailPhraseScreen(
    phrase: Phrase,
    onBack: () -> Unit,
    onDelete: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF6F1EB))
            .statusBarsPadding()
    ) {

        // Top Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .size(40.dp)
                    .border(1.dp, Color(0xFFD0C6BC), RoundedCornerShape(10.dp))
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                    contentDescription = "Back"
                )
            }

            TextButton(
                onClick = onDelete,
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(2.dp, Color(0xFFE53935))
            ) {
                Text(
                    text = "DELETE",
                    color = Color(0xFFE53935),
                    fontWeight = FontWeight.Normal
                )
            }
        }

        HorizontalDivider(
            modifier = Modifier.height(24.dp),
            color = border,
            thickness = 2.dp
        )

        Box(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .height(220.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            Color(0xFF6A6EE3),
                            Color(0xFF7B4CA0)
                        )
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            // Display image if available, otherwise show placeholder icon
            if (phrase.imagePath != null && File(phrase.imagePath).exists()) {
                AsyncImage(
                    model = File(phrase.imagePath),
                    contentDescription = "Phrase source image",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            } else {
                Icon(
                    imageVector = Icons.Outlined.Face,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(48.dp)
                )
            }

            // Show file name label if image exists
            if (phrase.imagePath != null && File(phrase.imagePath).exists()) {
                val fileName = File(phrase.imagePath).name
                val displayName = if (fileName.length > 24) {
                    fileName.take(24)
                } else {
                    fileName
                }

                Row(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(12.dp)
                        .background(
                            Color.Black.copy(alpha = 0.7f),
                            RoundedCornerShape(8.dp)
                        )
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Face,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = displayName,
                        color = Color.White,
                        fontSize = 12.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(paper)
                .height(IntrinsicSize.Min)
        ) {

            Box(
                modifier = Modifier
                    .width(4.dp)
                    .fillMaxHeight()
                    .background(color = accent)
            )

            Text(
                text = "\"${phrase.quote}\"",
                modifier = Modifier.padding(16.dp),
                fontSize = 18.sp,
                fontStyle = FontStyle.Italic,
                color = Color(0xFF3A3A3A)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            InfoCard(
                title = "CATEGORY",
                value = when (phrase.category) {
                    PhraseCategory.INSPIRATIONAL -> "INSPIRATIONAL"
                    PhraseCategory.PROFOUND -> "PROFOUND"
                    PhraseCategory.FUNNY -> "FUNNY"
                },
                modifier = Modifier.weight(1f)
            )

            InfoCard(
                title = "DATE ADDED",
                value = phrase.dateAdded,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DetailPhraseScreenPreview() {
    PhraseVaultTheme {
        DetailPhraseScreen(
            phrase = Phrase(
                id = 1,
                quote = "Carpe Diem Seize the day",
                category = PhraseCategory.INSPIRATIONAL,
                dateAdded = "Dec 16, 2025"
            ),
            onBack = {},
            onDelete = {}
        )
    }
}