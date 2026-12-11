package composantsUI

import androidx.compose.ui.graphics.Color

enum class NiveauRando(
    val label: String,
    val icone : String,
    val couleurAccent: Color
) {
    FACILE("Facile", "🟢", Color(0xFF2E7D32)),
    MODERE("Modéré", "🟡", Color(0xFFD97706)),
    DIFFICILE("Difficile", "🟠", Color(0xFFEA580C)),
    EXPERT("Expert", "🔴", Color(0xFFDC2626))
}

enum class TypeRando(
    val label : String,
    val icone : String
){
    VUE_PANORAMIQUE("Vue panoramique", "⛰️"),
    PLAGES("Plages", "🏖️"),
    FALAISES("Falaises", "🪨"),
    LITTORAL("Littoral", "🌊"),
    SITES_HISTORIQUES("Sites historiques", "🏰"),
    VOIES_VERTES("Voies vertes", "🌿"),
    FAUNE("Faune", "🦅")
}

enum class Rayons(
    val perimetre : Int,
    val unite : String
){
    R5(5, "KM"),
    R10(10, "KM"),
    R20(20, "KM"),
    R30(30, "KM"),
    R40(40, "KM"),
    R50(50, "KM"),
    R100(100, "KM"),
    R500(500, "KM")
}

enum class DepartDe(
    val label: String,
    val icone: String
) {
    NIMPORTOU("N'importe où", "🧭"),
    ARRETBUS("Arrêt de bus", "🚌"),
    PARKING("Parking", "🅿️"),
    GARE("Gare", "🚉")
}

enum class Paysages(
    val label: String,
    val icone: String
) {
    LACS_ET_RIVIERES(label = "Lacs et rivières", icone = "🏞️"),
    FORETS(label = "Forêts", icone = "🌲"),
    COTE(label = "Côte", icone = "🌊"),
    PARCS(label = "Parcs", icone = "🌳"),
    GROTTES(label = "Grottes", icone = "🕳️"),
    SOMMETS(label = "Sommets", icone = "⛰️")
}

data class Parcours(
    val nom : String,
    val depart : String,
    val arrivee : String,
    val distanceKM : Double,
    val niveau : NiveauRando,
    val typeRando : TypeRando,
    val conseilRepli : String,
    val pointsTrace: List<Pair<Double, Double>>,
    val photos: List<String>
)