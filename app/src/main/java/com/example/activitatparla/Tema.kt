package com.example.activitatparla

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Colors generals (tret del disseny de Figma)
val Fons = Color(0xFFF6F4FA)
val FonsPestanyes = Color(0xFFE8E4F0)
val FonsFosc = Color(0xFF1C1428)
val TextFosc = Color(0xFF1C1428)
val TextGris = Color(0xFF5E5868)
val Lila = Color(0xFF5B3F8C)
val LilaClar = Color(0xFFC7B3EE)
val LilaSuau = Color(0xFFE3DDF2)
val Vora = Color(0xFFD9D3E3)
val Vermell = Color(0xFFB3261E)

// Colors de categoria
val Groc = Color(0xFFFCEBA9)
val Verd = Color(0xFFD5EBD0)
val Taronja = Color(0xFFF9D9C2)
val Lavanda = Color(0xFFE3D9F5)
val Blau = Color(0xFFD3E4F5)
val Rosa = Color(0xFFF5D3DF)

@Composable
fun ParlaFacilTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Lila,
            background = Fons,
            surface = Color.White,
            onSurface = TextFosc
        ),
        content = content
    )
}
