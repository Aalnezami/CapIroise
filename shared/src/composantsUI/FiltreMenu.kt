package composantsUI

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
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
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties

/**
 * Filtre avec liste horizontale flottante.
 * S'affiche au clic, se ferme après sélection ou clic extérieur.
 */
@Composable
fun FiltreMenu(
    titre: String,
    texteActuel: String,
    options: List<String>,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier,
    maxLargeurChamp: Dp = 220.dp
) {
    // retient si le menu est déployé (true) ou fermé (false)
    // empêche Compose de remettre ouvert à false à chaque recomposition
    var ouvert by remember { mutableStateOf(false) }
    val forme = RoundedCornerShape(8.dp)

    Box(
        modifier = modifier
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterHorizontally),
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(min = 110.dp, max = maxLargeurChamp)
                .height(36.dp)
                .clip(forme)
                .background(if (ouvert) Color.FondDoux else Color.White, forme)
                .border(1.dp, if (ouvert || texteActuel != "Tous") Color.BleuIroise else Color(0xFFD0D7DE), forme)
                .clickable { ouvert = !ouvert }
                .padding(horizontal = 10.dp)
        ) {
            Text(
                text = "$titre :",
                style = MaterialTheme.typography.labelMedium,
                color = Color(0xFF64748B),
                maxLines = 1,
                softWrap = false
            )
            Text(
                text = texteActuel,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = Color.ArdoiseFoncee,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = if (ouvert) "▴" else "▾",
                style = MaterialTheme.typography.labelSmall,
                color = if (ouvert) Color.BleuIroise else Color(0xFF64748B),
                maxLines = 1,
                softWrap = false
            )
        }

        if (ouvert) {
            Popup(
                // une boîte de 42 pixels
                offset = IntOffset(x = 0, y = 42),
                // ferme automatiquement la liste si l'utilisateur clique ailleurs sur l'écran
                onDismissRequest = { ouvert = false },
                properties = PopupProperties(focusable = true)
            ) {
                Surface(
                    shape = forme,
                    color = Color.White,
                    shadowElevation = 4.dp,
                    border = BorderStroke(1.dp, Color(0xFFD0D7DE))
                ) {
                    Row(
                        modifier = Modifier
                            .widthIn(max = 520.dp)
                            .horizontalScroll(rememberScrollState())
                            .padding(horizontal = 8.dp, vertical = 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        options.forEach { option ->
                            val estActif = option == texteActuel
                            val chipShape = RoundedCornerShape(6.dp)

                            Box(
                                modifier = Modifier
                                    .clip(chipShape)
                                    .background(
                                        if (estActif) Color.BleuIroise else Color.FondDoux,
                                        chipShape
                                    )
                                    .border(
                                        width = 1.dp,
                                        color = if (estActif) Color.BleuIroise else Color(0xFFD8E2E8),
                                        shape = chipShape
                                    )
                                    .clickable {
                                        // informer le père de la valeur choisie et fermer la liste
                                        onSelect(option)
                                        ouvert = false
                                    }
                                    .padding(horizontal = 10.dp, vertical = 5.dp)
                            ) {
                                Text(
                                    text = option,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = if (estActif) FontWeight.SemiBold else FontWeight.Normal,
                                    color = if (estActif) Color.White else Color.ArdoiseFoncee,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}