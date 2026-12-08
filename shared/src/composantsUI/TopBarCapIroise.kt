package composantsUI

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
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

import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp


/**
 * Filtre sous forme de liste déroulante pour n'importe quelle liste d'options.
 * Permet de sélectionner une valeur ou de revenir à "Tous" (null).
 */
@Composable
fun FiltreMenu(
    titre: String,
    texteActuel: String,
    options: List<String>,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier,
    maxLargeurChamp : Dp = 220.dp
) {
    var ouvert by remember { mutableStateOf(false) }

    Box(
        modifier = modifier,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier
                .height(36.dp)
                .widthIn(min = 180.dp, max = maxLargeurChamp)
                .background(Color.White, RoundedCornerShape(8.dp))
                .border(1.dp, Color(0xFFD0D7DE), RoundedCornerShape(8.dp))
                .clickable { ouvert = true }
                .padding(horizontal = 10.dp)
                .fillMaxWidth()
        ) {
            Text(
                text = "$titre :",
                style = MaterialTheme.typography.labelMedium,
                color = Color(0xFF64748B)
            )
            Text(
                text = texteActuel,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = Color.ArdoiseFoncee
            )
            Text(
                text = if (ouvert) "▴" else "▾",
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFF64748B)
            )
        }

        DropdownMenu(
            expanded = ouvert,
            onDismissRequest = { ouvert = false },
            containerColor = Color.White
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = option,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.ArdoiseFoncee
                        )
                    },
                    onClick = {
                        onSelect(option)
                        ouvert = false
                    }
                )
            }
        }
    }
}

/**
 * Bandeau supérieur de CapIroise : identité visuelle, recherche départ/arrivée
 * et action de réinitialisation.
 *
 * Fonctionne en mode autonome (états internes par défaut) ou contrôlé depuis
 * l'extérieur via les paramètres optionnels.
 */
@Composable
fun TopBarCapIroise(
    modifier: Modifier = Modifier,
    filtreDepart: String? = null,
    onDepartChange: ((String) -> Unit)? = null,
    filtreArrivee: String? = null,
    onArriveeChange: ((String) -> Unit)? = null,
    onInverserClick: (() -> Unit)? = null,
    onResetClick: (() -> Unit)? = null
) {
    // États locaux utilisés uniquement si le parent ne fournit pas de contrôle externe
    var departInterne by remember { mutableStateOf("") }
    var arriveeInterne by remember { mutableStateOf("") }
    val departActuel = filtreDepart ?: departInterne
    val arriveeActuelle = filtreArrivee ?: arriveeInterne

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFD8E2E8)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(10.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // identité de l'application
                LogoCapIroise()

                // barre de recherche
                SearchBar(
                    modifier = Modifier.weight(1f),
                    filtreDepart = filtreDepart,
                    onDepartChange = onDepartChange,
                    filtreArrivee = filtreArrivee,
                    onArriveeChange = onArriveeChange,
                    onInverserClick = onInverserClick
                )

                // réinitialisation des filtres
                OutlinedButton(
                    onClick = {
                        if (onResetClick != null) {
                            onResetClick()
                        } else {
                            departInterne = ""
                            arriveeInterne = ""
                        }
                    },
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, Color(0xFFD8E2E8)),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color.BleuIroise
                    )
                ) {
                    Text("Réinitialiser")
                }

                // icônes d'action rapide favoris, profil, notif ...
                ActionsRapides()
            }

            HorizontalDivider(
                thickness = 1.dp,
                color = Color.BleuIroise
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ){
                var niveauSelectionne by remember { mutableStateOf<NiveauRando?>(null) }
                var typeSelectionne by remember { mutableStateOf<TypeRando?>(null) }
                var rayonSelectionne by remember { mutableStateOf<Rayons?>(null) }

                val optionsNiveau = listOf("Tous") + NiveauRando.entries.map { "${it.icone} ${it.label}" }
                val optionsType = listOf("Tous") + TypeRando.entries.map { "${it.icone} ${it.label}" }
                val optionsRayons = listOf("Tous") + Rayons.entries.map { "Dans un rayons de ${it.perimetre} ${it.unite}" }

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    FiltreMenu(
                        titre = "Rayon",
                        texteActuel = rayonSelectionne?.let { "Dans un rayon de ${it.perimetre} ${it.unite}" } ?: "Tous",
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
                }
            }
        }
    }
}