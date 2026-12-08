package composantsUI

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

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
        ItemAction(icone = "♡", libelle = "Favoris", onClick = { onFavorisClick?.invoke() })
        ItemAction(icone = "🔔", libelle = "Alertes", onClick = { onAlertesClick?.invoke() })
        ItemAction(icone = "👤", libelle = "Profil", onClick = { onProfilClick?.invoke() })
    }
}
