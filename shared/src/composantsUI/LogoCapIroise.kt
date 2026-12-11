package composantsUI

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

val Color.Companion.BleuIroise: Color
    get() = Color(0xFF1A7586)

val Color.Companion.ArdoiseFoncee: Color
    get() = Color(0xFF0F2C3E)

val Color.Companion.FondDoux: Color
    get() = Color(0xFFF4F7F9)

@Composable
fun LogoCapIroise(
    modifier: Modifier = Modifier,
    largeurChamp: Dp = 226.dp
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier = modifier
            .width(largeurChamp)
            .padding(end = 8.dp)
    ) {
        //fixe une boîte carrée de 32.dp de large par 32.dp de haut
        Canvas(
            modifier = Modifier.size(32.dp)
        ) {
            drawCircle(color = Color.BleuIroise)
            val aiguille = Path().apply {
                //Place le point de départ en haut au centre
                moveTo(size.width * 0.5f, size.height * 0.18f)
                // Trace une ligne vers en bas à droite
                lineTo(size.width * 0.72f, size.height * 0.72f)
                // Remonte légèrement vers le centre
                lineTo(size.width * 0.5f, size.height * 0.58f)
                // Descend vers en bas à gauche
                lineTo(size.width * 0.28f, size.height * 0.72f)
                // Relie le dernier point au point initial
                close()
            }
            drawPath(path = aiguille, color = Color.White)
        }
        Text(
            text = "CapIroise",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = Color.ArdoiseFoncee,
            maxLines = 1,
            softWrap = false
        )
    }
}