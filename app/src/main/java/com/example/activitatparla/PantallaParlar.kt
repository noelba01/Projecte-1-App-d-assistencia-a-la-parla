package com.example.activitatparla

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Backspace
import androidx.compose.material.icons.automirrored.outlined.VolumeUp
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Fullscreen
import androidx.compose.material3.Icon
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch



@Composable
fun PantallaParlar(
    paraules: SnapshotStateList<String>,
    snackbar: SnackbarHostState,
    onDir: (String) -> Unit,
    onGran: (String) -> Unit
) {
    var categoriaActual by rememberSaveable { mutableIntStateOf(1) } // comença a "Accions"
    val scope = rememberCoroutineScope()
    val frase = paraules.joinToString(" ").replaceFirstChar { it.uppercase() }
    val categoria = categories[categoriaActual]

    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(10.dp)) {

        // 1. Quadre de la frase + esborrar
        Row(
            Modifier
                .fillMaxWidth()
                .heightIn(min = 110.dp)
                .background(Color.White, RoundedCornerShape(16.dp))
                .border(1.dp, Vora, RoundedCornerShape(16.dp))
                .padding(12.dp)
        ) {
            Text(
                text = frase.ifEmpty { "Toca paraules per començar" },
                modifier = Modifier.weight(1f),
                fontSize = if (frase.isEmpty()) 15.sp else 24.sp,
                fontWeight = if (frase.isEmpty()) FontWeight.Normal else FontWeight.Bold,
                color = if (frase.isEmpty()) TextGris else TextFosc
            )
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                BotoIcona(Icons.AutoMirrored.Outlined.Backspace, "Esborrar l'última paraula", Lila) {
                    if (paraules.isNotEmpty()) paraules.removeAt(paraules.lastIndex)
                }
                BotoIcona(Icons.Outlined.Delete, "Esborrar la frase", Vermell) {
                    if (paraules.isNotEmpty()) {
                        val copia = paraules.toList()
                        paraules.clear()
                        scope.launch {
                            val resultat = snackbar.showSnackbar(
                                message = "Frase esborrada",
                                actionLabel = "Desfer",
                                duration = SnackbarDuration.Short
                            )
                            if (resultat == SnackbarResult.ActionPerformed) {
                                paraules.clear()
                                paraules.addAll(copia)
                            }
                        }
                    }
                }
            }
        }

        // 2. Dir / Gran (només quan hi ha frase)
        if (frase.isNotEmpty()) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                BotoAccio("", Icons.AutoMirrored.Outlined.VolumeUp, LilaClar, Modifier.weight(1f)) { onDir(frase) }
                BotoAccio("", Icons.Outlined.Fullscreen, Color.White, Modifier.weight(1f)) { onGran(frase) }
            }
        }

        // 3. Categories (2 files de 3)
        categories.chunked(3).forEachIndexed { fila, grup ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                grup.forEachIndexed { col, cat ->
                    val index = fila * 3 + col
                    BotoCategoria(cat, index == categoriaActual, Modifier.weight(1f)) {
                        categoriaActual = index
                    }
                }
            }
        }

        // 4. Paraules de la categoria triada
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(categoria.paraules) { paraula ->
                Box(
                    Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(categoria.color)
                        .clickable { paraules.add(paraula) },
                    contentAlignment = Alignment.Center
                ) {
                    Text(paraula, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = TextFosc)
                }
            }
        }
    }
}

@Composable
fun BotoIcona(icona: ImageVector, descripcio: String, color: Color, onClick: () -> Unit) {
    Box(
        Modifier
            .size(width = 56.dp, height = 40.dp)
            .clip(RoundedCornerShape(10.dp))
            .border(1.5.dp, color, RoundedCornerShape(10.dp))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(icona, contentDescription = descripcio, tint = color)
    }
}

@Composable
fun BotoAccio(text: String, icona: ImageVector, fons: Color, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Row(
        modifier
            .height(52.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(fons)
            .border(1.5.dp, Lila, RoundedCornerShape(12.dp))
            .clickable(onClick = onClick),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icona, contentDescription = null, tint = TextFosc)
        Spacer(Modifier.width(8.dp))
        Text(text, fontSize = 17.sp, fontWeight = FontWeight.Bold, color = TextFosc)
    }
}

@Composable
fun BotoCategoria(cat: Categoria, seleccionada: Boolean, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Column(
        modifier
            .height(50.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(cat.color)
            .then(if (seleccionada) Modifier.border(2.dp, TextFosc, RoundedCornerShape(10.dp)) else Modifier)
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(cat.icona, contentDescription = null, modifier = Modifier.size(18.dp), tint = TextFosc)
        Text(cat.nom, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextFosc)
    }
}
