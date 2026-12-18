package com.amrisha.note_room.util

import androidx.compose.ui.graphics.Color

object ColorUtil {
    private val colors = listOf(
        0xFFEF9A9A,
        0xFFA5D6A7,
        0xFF90CAF9,
        0xFFFFCC80,
        0xFFCE93D8,
        0xFFFFAB91,
        0xFFFFCDD2,
        0xFFC8E6C9,
        0xFFBBDEFB,
        0xFFFFE0B2,
        0xFFE1BEE7,
        0xFFFFCCBC
    )
    fun getRandomColor() : Long{ return colors.random()}
}