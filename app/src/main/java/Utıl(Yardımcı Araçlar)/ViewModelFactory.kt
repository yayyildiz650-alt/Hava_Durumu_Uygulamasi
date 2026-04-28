package com.example.hava_durumu_uygulamas

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class ViewModelFactory(private val repository: HavaDurumuRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(HavaDurumuViewModel::class.java) -> {
                HavaDurumuViewModel(repository) as T
            }
            modelClass.isAssignableFrom(AramaEkranıViewModel::class.java) -> {
                AramaEkranıViewModel(repository) as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
