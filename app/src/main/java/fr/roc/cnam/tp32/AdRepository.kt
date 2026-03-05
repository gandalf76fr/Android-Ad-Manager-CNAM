package fr.roc.cnam.tp32

import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

/**
 * Repository gérant toutes les opérations de données pour les annonces.
 * Centralise les appels vers l'API REST et le parsing JSON.
 */
class AdRepository {

    private val apiUrl = "https://tp3-api-nu5a.onrender.com/ads"

    /**
     * Récupère la liste complète des annonces (GET)
     */
    fun fetchAds(): List<Ad>? {
        return try {
            val connection = URL(apiUrl).openConnection() as HttpURLConnection
            val text = connection.inputStream.bufferedReader().use { it.readText() }
            val jsonArray = JSONArray(text)
            val list = mutableListOf<Ad>()
            for (i in 0 until jsonArray.length()) {
                val item = jsonArray.getJSONObject(i)
                list.add(parseAd(item))
            }
            list
        } catch (e: Exception) {
            null
        }
    }

    /**
     * Ajoute une nouvelle annonce sur le serveur (POST)
     */
    fun addAd(ad: Ad): Boolean {
        return try {
            val connection = URL(apiUrl).openConnection() as HttpURLConnection
            connection.requestMethod = "POST"
            connection.doOutput = true
            connection.setRequestProperty("Content-Type", "application/json")

            val json = JSONObject().apply {
                put("title", ad.title)
                put("description", ad.description)
                put("price", ad.price.toDouble())
                put("location", ad.location)
                put("imageUrl", ad.imageUrl)
            }

            connection.outputStream.use { it.write(json.toString().toByteArray()) }
            val success = connection.responseCode in 200..201
            connection.disconnect()
            success
        } catch (e: Exception) {
            false
        }
    }

    /**
     * Supprime une annonce spécifique (DELETE)
     */
    fun deleteAd(adId: Int): Boolean {
        return try {
            val connection = URL("$apiUrl/$adId").openConnection() as HttpURLConnection
            connection.requestMethod = "DELETE"
            val success = connection.responseCode in 200..204
            connection.disconnect()
            success
        } catch (e: Exception) {
            false
        }
    }

    /**
     * Supprime toutes les annonces du serveur
     */
    fun clearAll(): Boolean {
        val currentAds = fetchAds() ?: return false
        var allDeleted = true
        currentAds.forEach { ad ->
            if (!deleteAd(ad.id)) allDeleted = false
        }
        return allDeleted
    }

    /**
     * Utilitaire privé pour transformer un JSONObject en objet Ad
     */
    private fun parseAd(item: JSONObject): Ad {
        return Ad(
            item.getInt("id"),
            item.getString("title"),
            item.getString("description"),
            item.getDouble("price").toFloat(),
            item.getString("location"),
            item.getString("imageUrl")
        )
    }
}