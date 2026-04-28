package com.example.hava_durumu_uygulamas

import kotlinx.coroutines.flow.Flow
import retrofit2.Response

// Bu sınıfta Verileri çekme ,yazma güncelleme ,silme gibi fonksiyonların tamamı yazılmıştır (ayrı bir sınıfta yazılması daha iyidir.----)
//---------------------------------------------------------------------------------------------------------------------------------------
class HavaDurumuRepository (
    private val havaServisi: HavaServisi,
    private val havaDurumuDatabase: HavaDurumuVeritabani

) {

    // Retrofit servisi ile hava durumu verilerini al

    //Hava durumu verilerinin tümünü al
    suspend fun guncelHavaDurumunuGetir(sehir: String): Response<HavaDurumuYaniti> {
        return havaServisi.guncelHavaDurumunuGetir(sehir = sehir)
    }

    // Retrofit ile arama işlemi
    suspend fun sehirAra(sorgu: String): Response<List<KonumModeli>> {
        return havaServisi.sehirAra(sorgu = sorgu)
    }

    // Şehir kaydet veya güncelle
    suspend fun sehirKaydetVeyaGuncelle(sehir: RoomModel) {
        havaDurumuDatabase.Database().sehirKaydetVeyaGuncelle(sehir)
    }

    // Tüm şehirleri getir
    fun tumSehirleriGetir(): Flow<List<RoomModel>> {
        return havaDurumuDatabase.Database().tumSehirleriGetir()
    }

    // Şehir bul
    suspend fun sehirSil(sehir: RoomModel) {
        havaDurumuDatabase.Database().sehirSil(sehir)
    }
}