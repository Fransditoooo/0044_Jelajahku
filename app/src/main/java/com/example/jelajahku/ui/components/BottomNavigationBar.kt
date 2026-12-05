package com.example.jelajahku.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.TravelExplore
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun BottomNavigationBar(selectedIndex: Int, onItemSelected: (Int) -> Unit) {
    val labels = listOf("Beranda", "Jelajah", "Favorit", "Profil")
    val icons = listOf(Icons.Default.Home, Icons.Default.TravelExplore, Icons.Default.FavoriteBorder, Icons.Default.Person)
    NavigationBar { labels.forEachIndexed { index, label -> NavigationBarItem(selectedIndex == index, { onItemSelected(index) }, icon = { Icon(icons[index], label) }, label = { Text(label) }) } }
}


