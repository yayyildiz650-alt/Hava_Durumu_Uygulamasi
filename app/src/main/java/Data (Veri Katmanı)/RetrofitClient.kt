package com.example.hava_durumu_uygulamas


import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class RetrofitClient {

    private  val retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(Sabitler.Sabitler.TEMEL_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
    val havaServisi: HavaServisi by lazy {
        retrofit.create(HavaServisi::class.java)
    }

    }