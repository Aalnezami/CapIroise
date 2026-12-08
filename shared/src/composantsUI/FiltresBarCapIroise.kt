package composantsUI

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.handleCoroutineException

@Composable
fun FiltresBarCapIroise(
    modifier: Modifier = Modifier,
    onResetClick: (() -> Unit)? = null
){
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        var niveauSelectionne by remember { mutableStateOf<NiveauRando?>(null) }
        var typeSelectionne by remember { mutableStateOf<TypeRando?>(null) }
        var rayonSelectionne by remember { mutableStateOf<Rayons?>(null) }
        var departSelectionne by remember { mutableStateOf<DepartDe?>(null) }

        val optionsNiveau = listOf("Tous") + NiveauRando.entries.map { "${it.icone} ${it.label}" }
        val optionsType = listOf("Tous") + TypeRando.entries.map { "${it.icone} ${it.label}" }
        val optionsRayons = listOf("Tous") + Rayons.entries.map { "${it.perimetre} ${it.unite}" }
        val optionsDepart = listOf("Tous") + DepartDe.entries.map { "${it.icone} ${it.label}" }

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            FiltreMenu(
                titre = "Rayon",
                texteActuel = rayonSelectionne?.let { "${it.perimetre} ${it.unite}" } ?: "Tous",
                options = optionsRayons,
                onSelect = { choisi ->
                    rayonSelectionne = Rayons.entries.find { "${it.perimetre} ${it.unite}" == choisi }
                }
            )

            FiltreMenu(
                titre = "Niveau",
                texteActuel = niveauSelectionne?.let { "${it.icone} ${it.label}" } ?: "Tous",
                options = optionsNiveau,
                onSelect = { choisi ->
                    niveauSelectionne = NiveauRando.entries.find { "${it.icone} ${it.label}" == choisi }
                }
            )

            FiltreMenu(
                titre = "Type",
                texteActuel = typeSelectionne?.let { "${it.icone} ${it.label}" } ?: "Tous",
                options = optionsType,
                onSelect = { choisi ->
                    typeSelectionne = TypeRando.entries.find { "${it.icone} ${it.label}" == choisi }
                }
            )

            FiltreMenu(
                titre = "Départ",
                texteActuel = departSelectionne?.let { "${it.icone} ${it.label}" } ?: "Tous",
                options = optionsDepart,
                onSelect = { choisi ->
                    departSelectionne = DepartDe.entries.find { "${it.icone} ${it.label}" == choisi }
                }
            )

            FiltreMenu(
                titre = "Paysages",
                texteActuel = typeSelectionne?.let { "${it.icone} ${it.label}" } ?: "Tous",
                options = optionsType,
                onSelect = { choisi ->
                    typeSelectionne = TypeRando.entries.find { "${it.icone} ${it.label}" == choisi }
                }
            )

            // réinitialisation des filtres
            Button(
                onClick = {
                    niveauSelectionne = null
                    typeSelectionne = null
                    rayonSelectionne = null
                    departSelectionne = null
                    onResetClick?.invoke()
                },
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, Color(0xFFD8E2E8)),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = Color.BleuIroise
                ),
                modifier = Modifier.height(38.dp).padding(0.dp)
            ) {
                Text("Réinitialiser")
            }
        }
    }
}