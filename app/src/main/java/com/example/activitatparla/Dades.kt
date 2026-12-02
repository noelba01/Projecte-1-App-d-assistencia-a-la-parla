package com.example.activitatparla

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Work
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class Categoria(
    val nom: String,
    val icona: ImageVector,
    val color: Color,
    val paraules: List<String>
)

val categories = listOf(
    Categoria(
        "Persones", Icons.Outlined.Person, Groc,
        listOf(
            "Jo", "Tu", "Ell", "Ella", "Nosaltres", "Vosaltres", "Ells",
            "el client", "la clienta", "els clients", "el propietari", "la propietària", "el llogater",
            "el meu fill", "la meva filla", "el meu marit", "la meva mare", "el meu pare", "la família", "un amic", "una amiga",
            "la logopeda", "el metge", "la metgessa", "la infermera", "el notari", "el gestor", "el banc",
            "el company", "la companya", "el cap", "el veí", "la veïna"
        )
    ),
    Categoria(
        "Accions", Icons.AutoMirrored.Outlined.ArrowForward, Verd,
        listOf(
            "Vull", "No vull", "Necessito", "Puc", "No puc", "M'agrada", "No m'agrada", "Tinc", "Sóc", "Estic",
            "visitar", "trucar", "anar", "venir", "esperar", "ajudar", "signar", "enviar", "rebre",
            "parlar", "escriure", "llegir", "escoltar", "repetir", "entendre", "explicar", "preguntar",
            "comprar", "vendre", "llogar", "pagar", "ensenyar", "obrir", "tancar", "buscar", "trobar",
            "menjar", "beure", "descansar", "dormir", "tornar", "quedar", "canviar", "pensar"
        )
    ),
    Categoria(
        "Coses", Icons.Outlined.Inventory2, Taronja,
        listOf(
            "el pis", "la casa", "l'àtic", "el local", "el pàrquing", "el traster",
            "les claus", "el contracte", "els papers", "el DNI", "la fiança", "la factura", "el rebut",
            "el telèfon", "el mòbil", "el correu", "l'ordinador", "el bolígraf", "la llibreta",
            "el cotxe", "la cartera", "els diners", "la targeta", "la bossa", "les ulleres",
            "aigua", "cafè", "menjar", "la medicació",
            "l'habitació", "el bany", "la cuina", "el menjador", "la terrassa", "el balcó", "l'ascensor"
        )
    ),
    Categoria(
        "Llocs", Icons.Outlined.Place, Lavanda,
        listOf(
            "a casa", "a l'oficina", "al pis", "al banc", "al notari", "al metge", "a l'hospital",
            "a la farmàcia", "a la logopeda", "al supermercat", "al carrer", "a l'escola", "al parc",
            "a la cafeteria", "a l'ajuntament", "al pàrquing", "a la porta", "aquí", "allà", "a prop", "lluny"
        )
    ),
    Categoria(
        "Temps", Icons.Outlined.Schedule, Blau,
        listOf(
            "avui", "demà", "ahir", "ara", "abans", "després", "més tard", "aviat", "sempre", "mai",
            "aquest matí", "aquest migdia", "aquesta tarda", "aquest vespre", "aquesta nit",
            "dilluns", "dimarts", "dimecres", "dijous", "divendres", "dissabte", "diumenge",
            "aquesta setmana", "la setmana que ve", "aquest mes", "el mes que ve",
            "a les nou", "a les deu", "a les dotze", "a les cinc", "en cinc minuts", "en una hora"
        )
    ),
    Categoria(
        "Feina", Icons.Outlined.Work, Rosa,
        listOf(
            "una visita", "una cita", "una reunió", "el preu", "en venda", "de lloguer", "venut", "llogat",
            "metres quadrats", "habitacions", "banys", "exterior", "assolellat", "reformat", "per reformar",
            "amb ascensor", "amb terrassa", "amb pàrquing",
            "la hipoteca", "una oferta", "una contraoferta", "l'escriptura", "les arres", "la comissió",
            "la nota simple", "el certificat energètic", "la cèdula", "l'IBI", "la comunitat", "les despeses",
            "negociable", "disponible", "reservat", "un descompte"
        )
    )
)

// Grups de frases ràpides de la pantalla Frases
val grupsFrases: Map<String, List<String>> = linkedMapOf()
