package com.example.hava_durumu_uygulamas

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class HavaDurumuViewModel(private val havaDurumuRepository: HavaDurumuRepository): ViewModel() {

    val havadurumuverisi= MutableLiveData<HavaDurumuYaniti>()

    val kayitliSehirler= MutableLiveData<List<RoomModel>>()

    val hataMesajı= MutableLiveData<String>()

    fun havaDurumuAl(sehir: String){ //Retrofit servisi ile hava durumu verilerini al ve LiveData'ya aktar
        viewModelScope.launch {
            try {
                val cevap= havaDurumuRepository.guncelHavaDurumunuGetir(sehir)
                 if (cevap.isSuccessful){
                     havadurumuverisi.value=cevap.body()
                 }
                else{
                     hataMesajı.postValue("Veri alınırken bir sorun oluştu: ${cevap.message()}")
                }
            }
            catch (e: Exception){
                hataMesajı.value=e.localizedMessage
            }
        }
    }
    fun kayitliSehirleriGetir(){ //Veritabanından kaydedilen şehirleri LiveData'ya aktar
        viewModelScope.launch {
            havaDurumuRepository.tumSehirleriGetir().collect{sehirler->
                kayitliSehirler.value=sehirler
            }
        }
    }

    fun sehirSil(sehir: RoomModel) { //Seçilen şehiri veritabanından sil
        viewModelScope.launch {
            havaDurumuRepository.sehirSil(sehir)
        }
    }
}
