package com.svault.phrasevault.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Background & Surface
val paper = Color(0xFFF9F7F4)        // Light paper texture background
val white = Color(0xFFFFFFFF)        // Card backgrounds

// Text
val ink = Color(0xFF1A1614)          // Primary text (dark brown-black)
val muted = Color(0xFF8B8680)        // Secondary text (gray-brown)

// Accent Colors
val accent = Color(0xFFC84B31)       // Primary accent (burnt orange/red)
val secondary = Color(0xFF346751)    // Secondary accent (forest green)

// Borders
val border = Color(0xFFD4CFC8)       // Subtle borders (light beige-gray)

// Category/Tag colors
val tagInspirational = Color(0xFFC84B31)  // Burnt orange (same as accent)
val tagProfound = Color(0xFF346751)       // Forest green (same as secondary)
val tagFunny = Color(0xFFE9A938)          // Warm yellow/gold

// Background gradient
val backgroundGradient = Brush.linearGradient(
    colors = listOf(
        Color(0xFFF9F7F4),  // paper
        Color(0xFFEDE8E1)   // slightly darker beige
    )
)