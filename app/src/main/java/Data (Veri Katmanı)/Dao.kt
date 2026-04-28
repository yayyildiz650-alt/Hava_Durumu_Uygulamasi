package com.example.hava_durumu_uygulamas

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface Dao {

    //Bütün bu fonksiyonlar repository sınfında yazılmıştır.----- Kalıtım alınarak kullanılmıştır----
    // Tüm şehirleri getir (Flow kullanarak veriler değiştikçe UI otomatik güncellenir)
    @Query("SELECT * FROM kayitli_sehirler ORDER BY id DESC")
    fun tumSehirleriGetir(): Flow<List<RoomModel>>

    // Şehri kaydet veya varsa üzerine yaz (Upsert mantığı)
    @Upsert
    suspend fun sehirKaydetVeyaGuncelle(sehir: RoomModel)

    // Şehri sil
    @Delete
    suspend fun sehirSil(sehir: RoomModel)

    // Belirli bir şehri ismine göre getir (Kontrol için)
    @Query("SELECT * FROM kayitli_sehirler WHERE sehirIsmi = :isim LIMIT 1")
    suspend fun sehirBul(isim: String): RoomModel?
}