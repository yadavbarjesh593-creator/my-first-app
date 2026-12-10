package com.pixprompt.free.data

import androidx.compose.ui.graphics.Color

/**
 * One ready-to-use AI photo prompt. Everything is bundled with the app,
 * so it works offline and there is nothing to buy.
 */
data class Prompt(
    val id: String,
    val title: String,
    val text: String,
    val category: String,
    val tags: List<String>,
    val gradient: List<Color>
)
