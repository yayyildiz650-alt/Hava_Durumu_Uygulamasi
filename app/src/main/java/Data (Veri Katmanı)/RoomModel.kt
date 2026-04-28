package com.example.hava_durumu_uygulamas

import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "kayitli_sehirler")
data class RoomModel(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val sehirIsmi: String,
    val ulke: String,
    val sicaklik: Double,
    val ikonUrl: String,
    val sonGuncelleme: Long, // Verinin ne kadar eski olduğunu anlamak için
    val durumMetni: String
)