package com.example.jelajahku.data.repository

import com.example.jelajahku.data.model.Destination
import com.example.jelajahku.data.remote.DestinationRequest

/** Repository destinasi yang dipakai ViewModel; sumber datanya backend REST. */
class DestinationRepository(private val api: BackendDestinationRepository = BackendDestinationRepository()) {
    suspend fun getAll(query: String = ""): List<Destination> = api.getAll(query)
    suspend fun create(request: DestinationRequest): Destination = api.create(request)
    suspend fun update(id: Int, request: DestinationRequest): Destination = api.update(id, request)
    suspend fun delete(id: Int): Boolean = api.delete(id)
}
