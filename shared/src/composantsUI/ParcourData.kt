package composantsUI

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