package com.example.hava_durumu_uygulamas

import com.google.gson.annotations.SerializedName

// Ana 3yanıt modeli
data class HavaDurumuYaniti(
    @SerializedName("location") val konum: KonumModeli,
    @SerializedName("current") val guncel: GuncelHavaModeli
)

// Şehir bilgileri
data class KonumModeli(
    @SerializedName("name") val isim: String,
    @SerializedName("country") val ulke: String
)

// Hava durumu detayları
data class GuncelHavaModeli(
    @SerializedName("temp_c") val sicaklikC: Double,
    @SerializedName("feelslike_c") val hissedilenSicaklikC: Double,
    @SerializedName("wind_kph") val ruzgarHizi: Double,
    @SerializedName("humidity") val nem: Int,
    @SerializedName("condition") val durum: DurumModeli
)

// İkon ve Hava Durumu Metni
data class DurumModeli(
    @SerializedName("text") val metin: String,
    @SerializedName("icon") val ikonUrl: String
)