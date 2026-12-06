package com.example.capiroise

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import composantsUI.*

@Composable
fun App() {
    // 1. États pour mémoriser les choix faits dans TopBarCapIroise
    var filtreDepart by remember { mutableStateOf("") }
    var filtreArrivee by remember { mutableStateOf("") }
    var niveauSelectionne by remember { mutableStateOf<NiveauRando?>(null) }
    var typeSelectionne by remember { mutableStateOf<TypeRando?>(null) }

    // 2. Filtrage dynamique de la liste selon les états ci-dessus
    val parcoursFiltres = remember(
        filtreDepart,
        filtreArrivee,
        niveauSelectionne,
        typeSelectionne
    ) {
        listeParcoursFictifs.filter { parcours ->
            val matchDepart = filtreDepart.isBlank() ||
                    parcours.depart.contains(filtreDepart.trim(), ignoreCase = true)
            val matchArrivee = filtreArrivee.isBlank() ||
                    parcours.arrivee.contains(filtreArrivee.trim(), ignoreCase = true)
            val matchNiveau = niveauSelectionne == null ||
                    parcours.niveau == niveauSelectionne
            val matchType = typeSelectionne == null ||
                    parcours.typeRando == typeSelectionne

            matchDepart && matchArrivee && matchNiveau && matchType
        }
    }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.FondDoux)
        ) {
            // 3. Barre du haut connectée aux états
            TopBarCapIroise(
                filtreDepart = filtreDepart,
                onDepartChange = { filtreDepart = it },
                filtreArrivee = filtreArrivee,
                onArriveeChange = { filtreArrivee = it },
                onInverserClick = {
                    val temp = filtreDepart
                    filtreDepart = filtreArrivee
                    filtreArrivee = temp
                },
                onResetClick = {
                    filtreDepart = ""
                    filtreArrivee = ""
                    niveauSelectionne = null
                    typeSelectionne = null
                },
                niveauSelectionne = niveauSelectionne,
                onNiveauClick = { niveau ->
                    niveauSelectionne = if (niveauSelectionne == niveau) null else niveau
                },
                typeSelectionne = typeSelectionne,
                onTypeClick = { type ->
                    typeSelectionne = if (typeSelectionne == type) null else type
                }
            )

            // 4. Zone principale placée juste en dessous grâce à weight(1f)
            Zonebase(
                listeParcours = parcoursFiltres,
                modifier = Modifier.weight(1f)
            )
        }
    }
}