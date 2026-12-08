package composantsUI

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Zonebase(
    listeParcours: List<Parcours> = listeParcoursFictifs,
    modifier: Modifier = Modifier
) {
    var parcoursSelectionne by remember { mutableStateOf<Parcours?>(null) }

    Row(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // COLONNE DE GAUCHE : Liste des parcours
        Card(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, Color(0xFFD8E2E8)),
            shape = RoundedCornerShape(10.dp)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(width = 1.dp, color = Color(0xFFD8E2E8))
                        .padding(13.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Text(
                        text = "Itinéraires trouvés (${listeParcours.size})",
                        fontWeight = FontWeight.Bold,
                        color = Color.ArdoiseFoncee
                    )
                }

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(listeParcours) { parcours ->
                        val itemShape = RoundedCornerShape(12.dp)
                        val estSelectionne = parcoursSelectionne == parcours

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(itemShape)
                                .background(if (estSelectionne) Color.FondDoux else Color.White)
                                .border(
                                    width = if (estSelectionne) 2.dp else 1.dp,
                                    color = if (estSelectionne) Color.BleuIroise else Color(0xFFCBD5E1),
                                    shape = itemShape
                                )
                                .clickable { parcoursSelectionne = parcours }
                                .padding(10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                GalerieParcours(
                                    parcours.photos
                                )

                                Text(
                                    text = parcours.nom,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = Color.ArdoiseFoncee
                                )

                                // Badges Distance & Type de rando
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .border(1.dp, Color(0xFFCBD5E1), shape = itemShape)
                                            .padding(horizontal = 10.dp, vertical = 2.dp)
                                    ) {
                                        Text(
                                            text = "${parcours.distanceKM} km",
                                            fontSize = 12.sp,
                                            color = Color.ArdoiseFoncee
                                        )
                                    }

                                    Box(
                                        modifier = Modifier
                                            .border(1.dp, Color(0xFFCBD5E1), shape = itemShape)
                                            .padding(horizontal = 10.dp, vertical = 2.dp)
                                    ) {
                                        Text(
                                            text = "${parcours.typeRando.icone} ${parcours.typeRando.label}",
                                            fontSize = 12.sp,
                                            color = Color.ArdoiseFoncee
                                        )
                                    }

                                    // Badge NiveauRando
                                    Box(
                                        modifier = Modifier
                                            .background(
                                                color = parcours.niveau.couleurAccent.copy(alpha = 0.15f),
                                                shape = itemShape
                                            )
                                            .border(
                                                width = 1.dp,
                                                color = parcours.niveau.couleurAccent,
                                                shape = itemShape
                                            )
                                            .padding(horizontal = 10.dp, vertical = 2.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = "${parcours.niveau.icone} ${parcours.niveau.label}",
                                            color = parcours.niveau.couleurAccent,
                                            lineHeight = 13.sp,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                }

                                // Trajet Départ -> Arrivée
                                Text(
                                    text = "${parcours.depart} → ${parcours.arrivee}",
                                    fontSize = 12.sp,
                                    color = Color.DarkGray
                                )
                            }
                        }
                    }
                }
            }
        }

        // COLONNE DE DROITE : Carte interactive + Détails du parcours sélectionné
        Card(
            modifier = Modifier
                .weight(2f)
                .fillMaxHeight(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, Color(0xFFD8E2E8)),
            shape = RoundedCornerShape(10.dp)
        ) {
            // Exemple d'ajustement dans la colonne de droite de Zonebase :
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // 1. Carte qui s'adapte à la hauteur restante
                CarteCapIroise(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .clip(RoundedCornerShape(10.dp))
                        .border(1.dp, Color(0xFFD8E2E8), RoundedCornerShape(10.dp))
                )

                // 2. Fiche du parcours ouvert
                val parcours = parcoursSelectionne
                if (parcours != null) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White,
                        border = BorderStroke(1.5.dp, Color.BleuIroise.copy(alpha = 0.45f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            // Bandeau indiquant clairement que la fiche est ouverte + bouton fermer
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(50))
                                            .background(Color.BleuIroise.copy(alpha = 0.12f))
                                            .padding(horizontal = 8.dp, vertical = 3.dp)
                                    ) {
                                        Text(
                                            text = "● Détails ouverts",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = Color.BleuIroise
                                        )
                                    }
                                    Text(
                                        text = parcours.nom,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.ArdoiseFoncee
                                    )
                                }

                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "${parcours.niveau.icone} ${parcours.niveau.label} • ${parcours.distanceKM} km",
                                        fontSize = 13.sp,
                                        color = parcours.niveau.couleurAccent,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(6.dp))
                                            .background(Color.FondDoux)
                                            .clickable { parcoursSelectionne = null }
                                            .padding(horizontal = 8.dp, vertical = 4.dp)
                                    ) {
                                        Text(
                                            text = "✕",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.ArdoiseFoncee
                                        )
                                    }
                                }
                            }

                            Text(
                                text = "Trajet : ${parcours.depart} → ${parcours.arrivee} (${parcours.typeRando.icone} ${parcours.typeRando.label})",
                                fontSize = 13.sp,
                                color = Color.DarkGray
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = Color.FondDoux,
                                    border = BorderStroke(1.dp, Color(0xFFD8E2E8)),
                                    modifier = Modifier.weight(1.15f)
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(12.dp),
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Text(
                                            text = "Conseil de repli",
                                            fontWeight = FontWeight.Bold,
                                            color = Color.BleuIroise,
                                            fontSize = 13.sp
                                        )
                                        Text(
                                            text = parcours.conseilRepli,
                                            color = Color.ArdoiseFoncee,
                                            fontSize = 13.sp
                                        )
                                    }
                                }

                                GalerieRepliParcours(
                                    photos = parcours.photos,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
val listeParcoursFictifs = listOf(
    Parcours(
        nom = "Sentier des Douaniers",
        depart = "Le Conquet",
        arrivee = "Pointe Saint-Mathieu",
        distanceKM = 12.5,
        niveau = NiveauRando.MODERE,
        typeRando = TypeRando.FALAISES,
        conseilRepli = "Repli possible par la route côtière D85 en cas de vent fort.",
        pointsTrace = listOf(
            48.3605 to -4.7736,
            48.3450 to -4.7710,
            48.3304 to -4.7738
        ),
        photos = listOf("douaniers_1", "douaniers_2", "douaniers_3")
    ),
    Parcours(
        nom = "Boucle du Moulin Blanc",
        depart = "Brest",
        arrivee = "Brest",
        distanceKM = 6.2,
        niveau = NiveauRando.FACILE,
        typeRando = TypeRando.LITTORAL,
        conseilRepli = "Passage abrité par le vallon du Stang-Alar.",
        pointsTrace = listOf(
            48.3935 to -4.4430,
            48.3870 to -4.4320,
            48.3935 to -4.4430
        ),
        photos = listOf("moulin_1", "moulin_2")
    ),
    Parcours(
        nom = "Cap de la Chèvre",
        depart = "Morgat",
        arrivee = "Cap de la Chèvre",
        distanceKM = 14.0,
        niveau = NiveauRando.DIFFICILE,
        typeRando = TypeRando.VUE_PANORAMIQUE,
        conseilRepli = "Sentier intérieur boisé vers Saint-Hernot.",
        pointsTrace = listOf(
            48.2275 to -4.5440,
            48.2050 to -4.5520,
            48.1835 to -4.5585
        ),
        photos = listOf("chevre_1", "chevre_2", "chevre_3", "chevre_4")
    )
)