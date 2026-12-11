package composantsUI

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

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
    var departActuel = filtreDepart ?: departInterne
    var arriveeActuelle = filtreArrivee ?: arriveeInterne

    /*
        une fonction nommée mettreAJourDepart
        qui prend le nouveau texte tapé dans le champ Départ (nouvelleValeur: String)
        et met à jour ce qu'il faut.
     */
    val mettreAJourDepart: (String) -> Unit = { nouvelleValeur ->
        if (filtreDepart == null) {
            departInterne = nouvelleValeur
        }
        onDepartChange?.invoke(nouvelleValeur)
    }

    val mettreAJourArrivee: (String) -> Unit = { nouvelleValeur ->
        if (filtreArrivee == null) {
            arriveeInterne = nouvelleValeur
        }
        onArriveeChange?.invoke(nouvelleValeur)
    }

    val inverserChamps: () -> Unit = {
        // si le parent a deja fourni sa propre fonction onInverserClick()
        // alors, utilise la
        // sinon, fait ce qui est dans le else
        if (onInverserClick != null) {
            onInverserClick()
        } else {
            val ancienDepart = departActuel
            val ancienneArrivee = arriveeActuelle
            if (filtreDepart == null) departInterne = ancienneArrivee
            if (filtreArrivee == null) arriveeInterne = ancienDepart
            onDepartChange?.invoke(ancienneArrivee)
            onArriveeChange?.invoke(ancienDepart)
        }
    }

    val gererReset: () -> Unit = {
        if (onResetClick != null) {
            onResetClick()
        } else {
            mettreAJourDepart("")
            mettreAJourArrivee("")
            onDepartChange?.invoke("")
            onArriveeChange?.invoke("")
        }
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color.BleuIroise),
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
                    depart = departActuel,
                    onDepartChange = mettreAJourDepart,
                    arrivee = arriveeActuelle,
                    onArriveeChange = mettreAJourArrivee,
                    onInverserClick = inverserChamps,
                    modifier = Modifier.weight(1f)
                )

                // icônes d'action rapide favoris, profil, notif ...
                ActionsRapides()
            }

            HorizontalDivider(
                thickness = 1.dp,
                color = Color.BleuIroise
            )

            FiltresBarCapIroise(
                onResetClick = gererReset
            )
        }
    }
}