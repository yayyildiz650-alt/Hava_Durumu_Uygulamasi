package com.example.hava_durumu_uygulamas

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface HavaServisi {

    @GET("current.json")
    suspend fun guncelHavaDurumunuGetir( //suspend = corutin kullanılır.
        @Query("key") anahtar: String = Sabitler.Sabitler.API_ANAHTARI,
        @Query("q") sehir: String, //Sorgulanacak şehir
        @Query("lang") dil: String = "tr" // dil
    ): Response<HavaDurumuYaniti> // Gelen yanıtı HavaDurumuYaniti modeline dnş.

    @GET("search.json")
    suspend fun sehirAra(
        @Query("key") anahtar: String = Sabitler.Sabitler.API_ANAHTARI,
        @Query("q") sorgu: String
    ): Response<List<KonumModeli>> // Gelen yanıtı List<KonumModeli> modeline dönüştür.
}