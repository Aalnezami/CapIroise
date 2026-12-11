package composantsUI

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FiltresBarCapIroise(
    modifier: Modifier = Modifier,
    onResetClick: (() -> Unit)? = null
) {
    var niveauSelectionne by remember { mutableStateOf<NiveauRando?>(null) }
    var typeSelectionne by remember { mutableStateOf<TypeRando?>(null) }
    var rayonSelectionne by remember { mutableStateOf<Rayons?>(null) }
    var departSelectionne by remember { mutableStateOf<DepartDe?>(null) }
    var paysageSelectionne by remember { mutableStateOf<Paysages?>(null) }

    val optionsNiveau = listOf("Tous") + NiveauRando.entries.map { "${it.icone} ${it.label}" }
    val optionsType = listOf("Tous") + TypeRando.entries.map { "${it.icone} ${it.label}" }
    val optionsRayons = listOf("Tous") + Rayons.entries.map { "${it.perimetre} ${it.unite}" }
    val optionsDepart = listOf("Tous") + DepartDe.entries.map { "${it.icone} ${it.label}" }
    val optionsPaysages = listOf("Tous") + Paysages.entries.map { "${it.icone} ${it.label}" }

    val orangeIroise = Color(0xFFEA580C)

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        FiltreMenu(
            titre = "Rayon",
            texteActuel = rayonSelectionne?.let { "${it.perimetre} ${it.unite}" } ?: "Tous",
            options = optionsRayons,
            onSelect = { choisi ->
                rayonSelectionne = Rayons.entries.find { "${it.perimetre} ${it.unite}" == choisi }
            },
            modifier = Modifier.weight(1f)
        )

        FiltreMenu(
            titre = "Niveau",
            texteActuel = niveauSelectionne?.let { "${it.icone} ${it.label}" } ?: "Tous",
            options = optionsNiveau,
            onSelect = { choisi ->
                niveauSelectionne = NiveauRando.entries.find { "${it.icone} ${it.label}" == choisi }
            },
            modifier = Modifier.weight(1f)
        )

        FiltreMenu(
            titre = "Type",
            texteActuel = typeSelectionne?.let { "${it.icone} ${it.label}" } ?: "Tous",
            options = optionsType,
            onSelect = { choisi ->
                typeSelectionne = TypeRando.entries.find { "${it.icone} ${it.label}" == choisi }
            },
            modifier = Modifier.weight(1f)
        )

        FiltreMenu(
            titre = "Départ",
            texteActuel = departSelectionne?.let { "${it.icone} ${it.label}" } ?: "Tous",
            options = optionsDepart,
            onSelect = { choisi ->
                departSelectionne = DepartDe.entries.find { "${it.icone} ${it.label}" == choisi }
            },
            modifier = Modifier.weight(1f)
        )

        FiltreMenu(
            titre = "Paysages",
            texteActuel = paysageSelectionne?.let { "${it.icone} ${it.label}" } ?: "Tous",
            options = optionsPaysages,
            onSelect = { choisi ->
                paysageSelectionne = Paysages.entries.find { "${it.icone} ${it.label}" == choisi }
            },
            modifier = Modifier.weight(1f)
        )

        Button(
            onClick = {
                niveauSelectionne = null
                typeSelectionne = null
                rayonSelectionne = null
                departSelectionne = null
                paysageSelectionne = null
                onResetClick?.invoke()
            },
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.dp, Color(0xFFD8E2E8)),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Color.BleuIroise
            ),
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
            modifier = Modifier.height(38.dp)
        ) {
            Text(
                text = "Réinitialiser",
                maxLines = 1,
                softWrap = false
            )
        }

        Button(
            onClick = { /* TODO */ },
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.dp, orangeIroise.copy(alpha = 0.85f)),
            colors = ButtonDefaults.buttonColors(
                containerColor = orangeIroise,
                contentColor = Color.White,
                disabledContainerColor = orangeIroise.copy(alpha = 0.4f),
                disabledContentColor = Color.White.copy(alpha = 0.75f)
            ),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 0.dp),
            modifier = Modifier.height(38.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(Color.White.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "+",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        lineHeight = 14.sp
                    )
                }

                Text(
                    text = "Planifier un itinéraire",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    softWrap = false
                )
            }
        }
    }
}