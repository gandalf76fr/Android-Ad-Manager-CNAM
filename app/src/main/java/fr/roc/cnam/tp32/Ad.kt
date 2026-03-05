package fr.roc.cnam.tp32

// IMPORTATION CRUCIALE
import java.io.Serializable

data class Ad (
    val id: Int,
    val title: String,
    val description: String,
    val price: Float,
    val location: String,
    val imageUrl: String
) : Serializable // L'interface doit être attachée ici