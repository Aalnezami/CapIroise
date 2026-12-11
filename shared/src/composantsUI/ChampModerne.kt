package composantsUI

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Champ compact moderne (icône + texte/placeholder) sans hauteur imposée excessive.
 */
@Composable
fun ChampModerne(
    valeur: String,
    onValeurChange: (String) -> Unit,
    placeholder: String,
    iconeGauche: String,
    modifier: Modifier = Modifier,
    hauteur: Dp = 38.dp
) {
    BasicTextField(
        value = valeur,
        onValueChange = onValeurChange,
        singleLine = true,
        textStyle = MaterialTheme.typography.bodySmall.copy(color = Color.ArdoiseFoncee),
        cursorBrush = SolidColor(Color.BleuIroise),
        modifier = modifier.height(hauteur),

        decorationBox = { innerTextField ->
            Row(
                modifier = Modifier
                    .background(Color.White, RoundedCornerShape(8.dp))
                    .border(1.dp, Color(0xFFD0D7DE), RoundedCornerShape(8.dp))
                    .padding(horizontal = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = iconeGauche,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF64748B)
                )
                Box(
                    modifier = Modifier.weight(1f),
                    contentAlignment = Alignment.CenterStart
                ) {
                    if (valeur.isEmpty()) {
                        Text(
                            text = placeholder,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF8C959F),
                            maxLines = 1
                        )
                    }
                    innerTextField()
                }
            }
        }
    )
}