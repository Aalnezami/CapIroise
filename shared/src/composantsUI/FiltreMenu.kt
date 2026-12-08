package composantsUI

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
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