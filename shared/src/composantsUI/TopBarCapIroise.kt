package composantsUI

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun TopBarCapIroise(
    modifier: Modifier = Modifier,
    filtreDepart: String? = null,
    onDepartChange: ((String) -> Unit)? = null,
    filtreArrivee: String? = null,
    onArriveeChange: ((String) -> Unit)? = null,
    onInverserClick: (() -> Unit)? = null,
    onResetClick: (() -> Unit)? = null,
    niveauSelectionne: NiveauRando? = null,
    onNiveauClick: ((NiveauRando) -> Unit)? = null,
    typeSelectionne: TypeRando? = null,
    onTypeClick: ((TypeRando) -> Unit)? = null
) {
    var departInterne by remember { mutableStateOf("") }
    var arriveeInterne by remember { mutableStateOf("") }
    var niveauInterne by remember { mutableStateOf<NiveauRando?>(null) }
    var typeInterne by remember { mutableStateOf<TypeRando?>(null) }

    val departActuel = filtreDepart ?: departInterne
    val arriveeActuelle = filtreArrivee ?: arriveeInterne
    val niveauActuel = if (onNiveauClick != null) niveauSelectionne else niveauInterne
    val typeActuel = if (onTypeClick != null) typeSelectionne else typeInterne

    Card(
        modifier = modifier.fillMaxWidth().padding(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFD8E2E8)),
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
                LogoCapIroise()

                OutlinedTextField(
                    value = departActuel,
                    onValueChange = { onDepartChange?.invoke(it) ?: run { departInterne = it } },
                    label = { Text("Départ (ex. Brest)") },
                    singleLine = true,
                    modifier = Modifier.weight(1f)
                )

                OutlinedTextField(
                    value = arriveeActuelle,
                    onValueChange = { onArriveeChange?.invoke(it) ?: run { arriveeInterne = it } },
                    label = { Text("Arrivée (ex. Le Conquet)") },
                    singleLine = true,
                    modifier = Modifier.weight(1f)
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
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.FondDoux,
                        contentColor = Color.ArdoiseFoncee
                    )
                ) {
                    Text("⇄ Inverser")
                }

                TextButton(
                    onClick = {
                        if (onResetClick != null) {
                            onResetClick()
                        } else {
                            departInterne = ""
                            arriveeInterne = ""
                            niveauInterne = null
                            typeInterne = null
                        }
                    }
                ) {
                    Text("Réinitialiser", color = Color.BleuIroise)
                }
            }

            // Niveaux avec icône + couleurAccent
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Niveau :", fontWeight = FontWeight.SemiBold, color = Color.ArdoiseFoncee)
                NiveauRando.entries.forEach { niveau ->
                    val actif = niveauActuel == niveau
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = if (actif) niveau.couleurAccent else Color.FondDoux,
                        border = BorderStroke(
                            1.dp,
                            if (actif) niveau.couleurAccent else Color(0xFFCBD5E1)
                        ),
                        modifier = Modifier.clickable {
                            if (onNiveauClick != null) {
                                onNiveauClick(niveau)
                            } else {
                                niveauInterne = if (niveauInterne == niveau) null else niveau
                            }
                        }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(text = niveau.icone, style = MaterialTheme.typography.labelSmall)
                            Text(
                                text = niveau.label,
                                color = if (actif) Color.White else Color.ArdoiseFoncee,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }

            // Types de rando depuis TypeRando.entries (icône + label)
            @OptIn(ExperimentalLayoutApi::class)
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "Type :",
                    fontWeight = FontWeight.SemiBold,
                    color = Color.ArdoiseFoncee,
                    modifier = Modifier.align(Alignment.CenterVertically)
                )
                TypeRando.entries.forEach { type ->
                    val actif = typeActuel == type
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (actif) Color.BleuIroise else Color(0xFFF3F4F6),
                        border = BorderStroke(
                            1.dp,
                            if (actif) Color.BleuIroise else Color(0xFFE5E7EB)
                        ),
                        modifier = Modifier.clickable {
                            if (onTypeClick != null) {
                                onTypeClick(type)
                            } else {
                                typeInterne = if (typeInterne == type) null else type
                            }
                        }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(text = type.icone, style = MaterialTheme.typography.labelSmall)
                            Text(
                                text = type.label,
                                color = if (actif) Color.White else Color.ArdoiseFoncee,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (actif) FontWeight.SemiBold else FontWeight.Normal
                            )
                        }
                    }
                }
            }
        }
    }
}