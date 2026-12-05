package com.example.jelajahku.data.repository

import com.example.jelajahku.data.model.Favorite
import com.example.jelajahku.data.remote.FavoriteRequest

class FavoriteRepository(private val api: BackendFavoriteRepository = BackendFavoriteRepository()) {
    suspend fun getAll(): List<Favorite> = api.getAll()
    suspend fun add(request: FavoriteRequest): Favorite? = api.add(request)
    suspend fun delete(destinationId: Int): Boolean = api.delete(destinationId)
}
