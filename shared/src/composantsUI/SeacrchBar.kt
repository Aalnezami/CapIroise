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
    depart: String,
    onDepartChange: (String) -> Unit,
    arrivee: String,
    onArriveeChange: (String) -> Unit,
    onInverserClick: () -> Unit,
    modifier: Modifier = Modifier,
    maxLargeurChamp: Dp = 328.dp
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ChampModerne(
            valeur = depart,
            onValeurChange = onDepartChange,
            placeholder = "Départ...",
            iconeGauche = "🔍",
            modifier = Modifier
                .weight(1f, fill = false)
                .widthIn(min = 120.dp, max = maxLargeurChamp)
        )

        Button(
            onClick = onInverserClick,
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
            valeur = arrivee,
            onValeurChange = onArriveeChange,
            placeholder = "Arrivée...",
            iconeGauche = "📍",
            modifier = Modifier
                .weight(1f, fill = false)
                .widthIn(min = 120.dp, max = maxLargeurChamp)
        )
    }
}