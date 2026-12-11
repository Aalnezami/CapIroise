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
    // État partagé entre la liste de gauche et la carte/fiche de droite :
    // null = aucun parcours ouvert ; non-null = parcours actuellement affiché sur la carte
    var parcoursSelectionne by remember { mutableStateOf<Parcours?>(null) }

    Row(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // =====================================================================
        // COLONNE DE GAUCHE (1/3 de la largeur) : Liste défilante des randonnées
        // =====================================================================
        Card(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, Color(0xFFD8E2E8)),
            shape = RoundedCornerShape(10.dp)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // En-tête affichant le compteur dynamique de résultats filtrés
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

                // Liste virtuelle des cartes de randonnées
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
                                // DÉCLENCHEUR : sélectionne ce parcours, ce qui provoque la recomposition
                                // de CarteCapIroise (à droite) et l'ouverture de la fiche détails
                                .clickable { parcoursSelectionne = parcours }
                                .padding(10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                // Miniatures photos du parcours
                                GalerieParcours(
                                    parcours.photos
                                )

                                // Titre de la randonnée
                                Text(
                                    text = parcours.nom,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = Color.ArdoiseFoncee
                                )

                                // Ligne de badges : Distance, Type de terrain, Niveau de difficulté
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    // Badge distance en km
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

                                    // Badge type de parcours (ex: Falaises, Littoral)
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

                                    // Badge niveau coloré selon la difficulté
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

                                // Résumé textuel du point de départ vers le point d'arrivée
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

        // =====================================================================
        // COLONNE DE DROITE (2/3 de la largeur) : Carte JXMapViewer2 + Fiche détails
        // =====================================================================
        Card(
            modifier = Modifier
                .weight(2f)
                .fillMaxHeight(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, Color(0xFFD8E2E8)),
            shape = RoundedCornerShape(10.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Vue cartographique",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = Color.ArdoiseFoncee
                )

                // 1. COMPOSANT CARTE (CarteCapIroise.kt) :
                // C'est à l'intérieur de ce composant que se font :
                // - Le calcul du centre géométrique (moyenne des latitudes/longitudes de pointsTrace)
                // - La conversion GPS -> pixels écran via tileFactory.geoToPixel() - viewportBounds
                // - Le dessin de la ligne bleue et des marqueurs départ (vert) / arrivée (rouge)
                CarteCapIroise(
                    listeParcours = listeParcours,
                    parcoursSelectionne = parcoursSelectionne,
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .clip(RoundedCornerShape(10.dp))
                        .border(1.dp, Color(0xFFD8E2E8), RoundedCornerShape(10.dp))
                )

                // 2. PANNEAU DE DÉTAILS (affiché uniquement lorsqu'un parcours est sélectionné)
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
                            // En-tête de la fiche avec pastille d'état, titre, difficulté et bouton de fermeture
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
                                    // Bouton fermer : remet parcoursSelectionne à null,
                                    // ce qui masque la fiche et recentre la carte sur la vue globale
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

                            // Ligne récapitulative de l'itinéraire et du type de randonnée
                            Text(
                                text = "Trajet : ${parcours.depart} → ${parcours.arrivee} (${parcours.typeRando.icone} ${parcours.typeRando.label})",
                                fontSize = 13.sp,
                                color = Color.DarkGray
                            )

                            // Section basse : Conseil de repli météo à gauche + Galerie photos de repli à droite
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