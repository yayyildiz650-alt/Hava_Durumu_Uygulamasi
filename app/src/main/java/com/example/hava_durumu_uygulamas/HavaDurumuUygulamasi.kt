package com.example.hava_durumu_uygulamas

import android.app.Application

class HavaDurumuUygulamasi : Application() {
    val database by lazy { HavaDurumuVeritabani.veritabaniniGetir(this) }
    val repository by lazy { 
        HavaDurumuRepository(
            RetrofitClient().havaServisi, 
            database
        ) 
    }
}
