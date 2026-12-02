package com.example.activitatparla

import android.os.Bundle
import android.speech.tts.TextToSpeech
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale

class MainActivity : ComponentActivity(), TextToSpeech.OnInitListener {

    private lateinit var tts: TextToSpeech

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        tts = TextToSpeech(this, this)

        setContent {
            ParlaFacilTheme {
                App(dir = { text -> dir(text) })
            }
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            tts.language = Locale.forLanguageTag("ca-ES")
        }
    }

    private fun dir(text: String) {
        tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "parla-facil")
    }

    override fun onDestroy() {
        tts.stop()
        tts.shutdown()
        super.onDestroy()
    }
}

@Composable
fun App(dir: (String) -> Unit) {
    var pestanya by rememberSaveable { mutableIntStateOf(0) }            // 0 = Parlar, 1 = Frases
    val paraules = remember { mutableStateListOf<String>() }            // frase que s'està construint
    val snackbar = remember { SnackbarHostState() }

    // TODO: aquí aniria la pantalla "Mostrar en gran" la frase a pantalla completa
    // per ensenyar-la a l'altra persona. No hem pogut fer-la, així que el botó "Gran"
    // es manté però de moment no fa res.
    val obrirGran: (String) -> Unit = { _ -> }

    Scaffold(
        containerColor = Fons,
        snackbarHost = {
            SnackbarHost(snackbar) { data ->
                Snackbar(
                    snackbarData = data,
                    shape = RoundedCornerShape(12.dp),
                    containerColor = FonsFosc,
                    contentColor = Color.White,
                    actionColor = LilaClar
                )
            }
        }
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            SelectorPestanyes(pestanya, onCanvi = { pestanya = it })
            Spacer(Modifier.height(12.dp))

            if (pestanya == 0) {
                PantallaParlar(paraules, snackbar, onDir = dir, onGran = obrirGran)   // P1
            } else {
                PantallaFrases(onDir = dir, onGran = obrirGran)                       // P2
            }
        }
    }
}

// Selector "Parlar | Frases" de dalt
@Composable
fun SelectorPestanyes(seleccionada: Int, onCanvi: (Int) -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(FonsPestanyes)
            .padding(4.dp)
    ) {
        listOf("Parlar", "Frases").forEachIndexed { i, nom ->
            val actiu = i == seleccionada
            Box(
                Modifier
                    .weight(1f)
                    .height(44.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(if (actiu) Color.White else Color.Transparent)
                    .clickable { onCanvi(i) },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    nom,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (actiu) Lila else TextGris
                )
            }
        }
    }
}
