package com.example.tarifdeftrerim.veri.model

data class Tarif(
    val id: Int,
    val isim: String,
    val aciklama: String,
    val malzemeler: List<String>,
    val resimId: Int,
    val kategori: String,
    val isKullaniciYapimi: Boolean = false,
    val resimUri: String? = null // YENİ: Kullanıcının eklediği fotoğrafın yolu
)