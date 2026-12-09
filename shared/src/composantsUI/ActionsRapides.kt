package composantsUI

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Bloc d'icônes à droite (style Favoris / Alertes / Profil).
 */
@Composable
fun ActionsRapides(
    modifier: Modifier = Modifier,
    onFavorisClick: (() -> Unit)? = null,
    onAlertesClick: (() -> Unit)? = null,
    onProfilClick: (() -> Unit)? = null
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Button(
            onClick = { onAlertesClick?.invoke() },
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.dp, Color.BleuIroise.copy(alpha = 0.25f)),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White,
                contentColor = Color.Red,
                disabledContainerColor = Color.BleuIroise.copy(alpha = 0.45f),
                disabledContentColor = Color.White.copy(alpha = 0.7f)
            ),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 0.dp),
            modifier = Modifier.height(38.dp)
        ){
            Text(
                text = "♡",
                fontSize = 25.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                softWrap = false
            )

            Text(
                text = " Favoris",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                softWrap = false
            )
        }

        Button(
            onClick = { /* TODO: ouvrir modale / écran connexion */ },
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.dp, Color.BleuIroise.copy(alpha = 0.25f)),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.BleuIroise,
                contentColor = Color.White,
                disabledContainerColor = Color.BleuIroise.copy(alpha = 0.45f),
                disabledContentColor = Color.White.copy(alpha = 0.7f)
            ),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 0.dp),
            modifier = Modifier.height(38.dp)
        ) {
            Text(
                text = "  Inscription / Connexion  ",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                softWrap = false
            )
        }
    }
}
