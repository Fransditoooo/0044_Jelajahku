package com.example.jelajahku.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jelajahku.data.model.Favorite
import com.example.jelajahku.data.remote.FavoriteRequest
import com.example.jelajahku.data.repository.FavoriteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FavoriteViewModel(private val repository: FavoriteRepository = FavoriteRepository()) : ViewModel() {
    private val _favorites = MutableStateFlow<List<Favorite>>(emptyList())
    val favorites: StateFlow<List<Favorite>> = _favorites
    private val _message = MutableStateFlow("")
    val message: StateFlow<String> = _message
    fun load() = viewModelScope.launch { runCatching { repository.getAll() }.onSuccess { _favorites.value = it }.onFailure { _message.value = it.message ?: "Gagal memuat favorit" } }
    fun add(destinationId: Int, note: String? = null) = viewModelScope.launch { runCatching { repository.add(FavoriteRequest(destinationId, note)) }.onSuccess { if (it != null) _favorites.value = listOf(it) + _favorites.value }.onFailure { _message.value = it.message ?: "Gagal menambah favorit" } }
    fun delete(destinationId: Int) = viewModelScope.launch { runCatching { repository.delete(destinationId) }.onSuccess { if (it) _favorites.value = _favorites.value.filterNot { favorite -> favorite.destinationId == destinationId } }.onFailure { _message.value = it.message ?: "Gagal menghapus favorit" } }
}
