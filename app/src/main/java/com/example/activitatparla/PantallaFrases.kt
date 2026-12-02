package com.example.activitatparla

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.VolumeUp
import androidx.compose.material.icons.outlined.Fullscreen
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PantallaFrases(onDir: (String) -> Unit, onGran: (String) -> Unit) {
    var grup by rememberSaveable { mutableStateOf("Preferides") }

    Column(Modifier.fillMaxSize()) {
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            grupsFrases.keys.forEach { nom ->
                val actiu = nom == grup
                Box(
                    Modifier
                        .clip(RoundedCornerShape(50))
                        .background(if (actiu) FonsFosc else Color.White)
                        .border(1.dp, if (actiu) FonsFosc else Vora, RoundedCornerShape(50))
                        .clickable { grup = nom }
                        .padding(horizontal = 16.dp, vertical = 10.dp)
                ) {
                    Text(
                        nom,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (actiu) Color.White else TextFosc
                    )
                }
            }
        }

        Spacer(Modifier.height(12.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(grupsFrases[grup].orEmpty()) { frase ->
                FilaFrase(frase, onDir = { onDir(frase) }, onGran = { onGran(frase) })
            }
        }
    }
}

@Composable
fun FilaFrase(frase: String, onDir: () -> Unit, onGran: () -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            Modifier
                .weight(1f)
                .heightIn(min = 56.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(Color.White)
                .border(1.dp, Vora, RoundedCornerShape(14.dp))
                .clickable(onClick = onDir)
                .padding(start = 14.dp, end = 10.dp, top = 8.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                frase,
                modifier = Modifier.weight(1f),
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = TextFosc
            )
            Box(
                Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(LilaSuau),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.AutoMirrored.Outlined.VolumeUp, contentDescription = "Dir", tint = Lila)
            }
        }

        Column(
            Modifier
                .width(52.dp)
                .fillMaxHeight()
                .clip(RoundedCornerShape(14.dp))
                .border(1.5.dp, Lila, RoundedCornerShape(14.dp))
                .clickable(onClick = onGran),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(Icons.Outlined.Fullscreen, contentDescription = null, modifier = Modifier.size(20.dp), tint = Lila)
        }
    }
}
