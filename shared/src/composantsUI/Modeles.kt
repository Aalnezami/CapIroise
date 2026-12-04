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

data class Parcours(
    val nom : String,
    val depart : String,
    val arrivee : String,
    val distanceKM : Double,
    val niveau : NiveauRando,
    val typeRando : TypeRando,
    val conseilRepli : String
)