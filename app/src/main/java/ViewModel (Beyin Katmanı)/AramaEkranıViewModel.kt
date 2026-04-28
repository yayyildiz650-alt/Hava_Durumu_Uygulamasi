package com.example.hava_durumu_uygulamas

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class AramaEkranıViewModel(private val havaDurumuRepository: HavaDurumuRepository) : ViewModel() {

    val aramasonuclari = MutableLiveData<List<KonumModeli>>()
    val yukleniyor = MutableLiveData<Boolean>()

    fun sehirAra(sehir: String) {
        viewModelScope.launch {
            yukleniyor.value = true
            try {
                val gelencevap = havaDurumuRepository.sehirAra(sehir)
                if (gelencevap.isSuccessful) {
                    aramasonuclari.value = gelencevap.body()
                }
            } catch (e: Exception) {
                // Hata yönetimi buraya eklenebilir
            } finally {
                yukleniyor.value = false
            }
        }
    }

    fun sehirSecildi(sehir: KonumModeli) {
        viewModelScope.launch {
            try {
                val cevap = havaDurumuRepository.guncelHavaDurumunuGetir(sehir.isim)
                if (cevap.isSuccessful) {
                    cevap.body()?.let { havaDurumuYaniti ->
                        sehriKaydet(sehir, havaDurumuYaniti)
                    }
                }
            } catch (e: Exception) {
                // Hata yönetimi
            }
        }
    }

    private fun sehriKaydet(sehir: KonumModeli, havaDurumuYaniti: HavaDurumuYaniti) {
        viewModelScope.launch {
             val yenisehir= RoomModel(
                 sehirIsmi = sehir.isim,
                 ulke = sehir.ulke,
                 sicaklik = havaDurumuYaniti.guncel.sicaklikC,
                 durumMetni = havaDurumuYaniti.guncel.durum.metin,
                 ikonUrl = havaDurumuYaniti.guncel.durum.ikonUrl,
                 sonGuncelleme = System.currentTimeMillis())

            havaDurumuRepository.sehirKaydetVeyaGuncelle(yenisehir)
        }
    }
}
