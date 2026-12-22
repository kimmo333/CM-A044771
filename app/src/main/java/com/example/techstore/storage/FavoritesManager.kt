package com.example.techstore.storage

import android.content.Context

class FavoritesManager(context: Context) {

    private val prefs = context.getSharedPreferences("techstore_prefs", Context.MODE_PRIVATE)
    private val keyFavorites = "favorite_ids"

    fun isFavorite(productId: Int): Boolean {
        val favorites = prefs.getStringSet(keyFavorites, emptySet()) ?: emptySet()
        return favorites.contains(productId.toString())
    }

    fun toggleFavorite(productId: Int): Boolean {
        val favorites = (prefs.getStringSet(keyFavorites, emptySet()) ?: emptySet()).toMutableSet()
        val idStr = productId.toString()

        val isNowFavorite = if (favorites.contains(idStr)) {
            favorites.remove(idStr)
            false
        } else {
            favorites.add(idStr)
            true
        }

        prefs.edit().putStringSet(keyFavorites, favorites).apply()
        return isNowFavorite
    }
}