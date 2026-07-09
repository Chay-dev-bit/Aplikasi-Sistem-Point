package com.example.applicationsystempoint.UI.Switchgame

import android.text.Selection

enum class SwitchGameUIModel (
    val id: Int,
    val title: String,
    val description: String,
    var isSelection: Boolean,
) {
    GameBasket(1, "Bola Basket", "Hitung Pertandingan bola Basket", false),
    GameVolly(2, "Bola Volly", "Hitung Pertandingan bola Volly", false),
}