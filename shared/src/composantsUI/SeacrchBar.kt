package composantsUI

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Barre de recherche Départ / Arrivée avec bouton carré d'inversion.
 */
@Composable
fun SearchBar(
    modifier: Modifier = Modifier,
    filtreDepart: String? = null,
    onDepartChange: ((String) -> Unit)? = null,
    filtreArrivee: String? = null,
    onArriveeChange: ((String) -> Unit)? = null,
    onInverserClick: (() -> Unit)? = null,
    maxLargeurChamp: Dp = 380.dp
) {
    var departInterne by remember { mutableStateOf("") }
    var arriveeInterne by remember { mutableStateOf("") }

    val departActuel = filtreDepart ?: departInterne
    val arriveeActuelle = filtreArrivee ?: arriveeInterne

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ChampModerne(
            valeur = departActuel,
            onValeurChange = { nouvelleValeur ->
                onDepartChange?.invoke(nouvelleValeur) ?: run { departInterne = nouvelleValeur }
            },
            placeholder = "Départ...",
            iconeGauche = "🔍",
            modifier = Modifier
                .weight(1f, fill = false)
                .widthIn(min = 120.dp, max = maxLargeurChamp)
        )

        Button(
            onClick = {
                if (onInverserClick != null) {
                    onInverserClick()
                } else {
                    val temp = departInterne
                    departInterne = arriveeInterne
                    arriveeInterne = temp
                }
            },
            shape = RoundedCornerShape(8.dp),
            contentPadding = PaddingValues(0.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.FondDoux,
                contentColor = Color.ArdoiseFoncee
            ),
            border = BorderStroke(1.dp, Color(0xFFD0D7DE)),
            modifier = Modifier.size(38.dp)
        ) {
            Text("⇄", style = MaterialTheme.typography.bodyMedium)
        }

        ChampModerne(
            valeur = arriveeActuelle,
            onValeurChange = { nouvelleValeur ->
                onArriveeChange?.invoke(nouvelleValeur) ?: run { arriveeInterne = nouvelleValeur }
            },
            placeholder = "Arrivée...",
            iconeGauche = "📍",
            modifier = Modifier
                .weight(1f, fill = false)
                .widthIn(min = 120.dp, max = maxLargeurChamp)
        )
    }
}