package com.example.tarifdeftrerim.veri

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateListOf
import com.example.tarifdeftrerim.veri.model.Tarif
import com.example.tarifdeftrerim.R

// DÜZELTİLDİ: Kullanici sınıfı Object'in DIŞINDA tanımlanmalı
data class Kullanici(
    val eposta: String,
    val sifre: String
)

object VeriKaynagi {

    var mevcutKullaniciMisafirMi by mutableStateOf(true)

    // --- YENİ: KARANLIK MOD DURUMU ---
    // Varsayılan olarak kapalı (Aydınlık mod)
    var karanlikModuAcikMi by mutableStateOf(false)

    // KAYITLI KULLANICILAR LİSTESİ
    val kullanicilar = mutableStateListOf<Kullanici>(
        Kullanici("test@gmail.com", "sifre123")
    )

    val KATEGORILER = listOf("Tümü", "Çorba", "Ana Yemek", "Salata", "Tatlı", "Hamur İşi", "İçecek", "Fast Food")

    // --- FOTOĞRAFLI TARİF LİSTESİ ---
    val tarifler = mutableStateListOf<Tarif>(
        Tarif(
            id = 1,
            isim = "Karnıyarık",
            aciklama = "Patlıcanları alacalı soyup kızartın. Kıymalı harcı hazırlayıp içine doldurun. Soslayıp fırına verin.",
            malzemeler = listOf("Patlıcan", "Kıyma", "Domates", "Biber"),
            resimId = R.drawable.karniyarik,
            kategori = "Ana Yemek"
        ),
        Tarif(
            id = 2,
            isim = "Mercimek Çorbası",
            aciklama = "Mercimek, soğan, patates ve havucu düdüklüde haşlayın. Blenderdan geçirip tereyağlı sos ekleyin.",
            malzemeler = listOf("Mercimek", "Soğan", "Havuç", "Tereyağı"),
            resimId = R.drawable.mercimek_corbasi,
            kategori = "Çorba"
        ),
        Tarif(
            id = 3,
            isim = "Fırın Sütlaç",
            aciklama = "Süt, pirinç ve şekeri kaynatın. Güveç kaplarına koyup fırında üzeri kızarana kadar pişirin.",
            malzemeler = listOf("Süt", "Pirinç", "Şeker", "Nişasta"),
            resimId = R.drawable.sutlac,
            kategori = "Tatlı"
        ),
        Tarif(
            id = 4,
            isim = "Çoban Salata",
            aciklama = "Tüm sebzeleri küçük küpler halinde doğrayın. Zeytinyağı, limon ve tuz ile harmanlayın.",
            malzemeler = listOf("Domates", "Salatalık", "Biber", "Maydanoz"),
            resimId = R.drawable.coban_salata,
            kategori = "Salata"
        ),
        Tarif(
            id = 5,
            isim = "Ev Yapımı Burger",
            aciklama = "Kıymayı sadece tuz ve karabiberle yoğurun. Yüksek ateşte pişirip karamelize soğan ile servis edin.",
            malzemeler = listOf("Kıyma", "Hamburger Ekmeği", "Cheddar", "Soğan"),
            resimId = R.drawable.burger,
            kategori = "Fast Food"
        ),
        Tarif(
            id = 6,
            isim = "Pizza Margherita",
            aciklama = "Mayalı hamuru açın. Üzerine domates sosu ve bol mozzarella peyniri ekleyip yüksek ısıda pişirin.",
            malzemeler = listOf("Un", "Mozzarella", "Domates Sosu", "Fesleğen"),
            resimId = R.drawable.pizza,
            kategori = "Hamur İşi"
        ),
        Tarif(
            id = 7,
            isim = "Limonata",
            aciklama = "Limon kabuklarını şekerle ovun. Suyu ekleyip süzün. Bol buz ve nane ile servis yapın.",
            malzemeler = listOf("Limon", "Şeker", "Su", "Nane"),
            resimId = R.drawable.limonata,
            kategori = "İçecek"
        ),
        Tarif(
            id = 8,
            isim = "İzmir Köfte",
            aciklama = "Köfteleri ve patatesleri hafif kızartın. Tepsiye dizip salçalı su ile fırınlayın.",
            malzemeler = listOf("Kıyma", "Patates", "Biber", "Salça"),
            resimId = R.drawable.izmir_kofte,
            kategori = "Ana Yemek"
        ),
        Tarif(
            id = 9,
            isim = "Revani",
            aciklama = "Keki pişirin. Şerbetini soğuk dökün. Üzerine hindistan cevizi serpip servis yapın.",
            malzemeler = listOf("İrmik", "Yoğurt", "Un", "Şeker"),
            resimId = R.drawable.revani,
            kategori = "Tatlı"
        ),
        Tarif(
            id = 10,
            isim = "Yayla Çorbası",
            aciklama = "Pirinçleri haşlayın. Yoğurtlu terbiyeyi yavaşça ekleyin. Üzerine naneli yağ yakın.",
            malzemeler = listOf("Yoğurt", "Pirinç", "Nane", "Yumurta"),
            resimId = R.drawable.yayla_corbasi,
            kategori = "Çorba"
        ),
        Tarif(
            id = 11,
            isim = "Mantı",
            aciklama = "Hamuru açıp içine kıyma koyun ve kapatın. Haşlayıp üzerine sarımsaklı yoğurt dökün.",
            malzemeler = listOf("Un", "Kıyma", "Yoğurt", "Sarımsak"),
            resimId = R.drawable.manti,
            kategori = "Hamur İşi"
        )
    )

    val favoriTarifIdleri = mutableStateListOf<Int>()

    fun tarifEkle(isim: String, icindekiler: String, yapilis: String, kategori: String, resimUri: String?) {
        val yeniId = (tarifler.maxOfOrNull { it.id } ?: 0) + 1
        val yeniTarif = Tarif(
            id = yeniId,
            isim = isim,
            aciklama = yapilis,
            malzemeler = icindekiler.split(",").map { it.trim() },
            resimId = android.R.drawable.ic_menu_gallery,
            kategori = kategori,
            isKullaniciYapimi = true,
            resimUri = resimUri
        )
        tarifler.add(yeniTarif)
    }

    fun tarifSil(tarif: Tarif) {
        tarifler.remove(tarif)
        favoriTarifIdleri.remove(tarif.id)
    }

    fun favoriDegistir(tarifId: Int) {
        if (favoriTarifIdleri.contains(tarifId)) {
            favoriTarifIdleri.remove(tarifId)
        } else {
            favoriTarifIdleri.add(tarifId)
        }
    }

    fun isFavori(tarifId: Int): Boolean {
        return favoriTarifIdleri.contains(tarifId)
    }

    // --- YENİ: ÇIKIŞ YAPINCA VERİLERİ TEMİZLE ---
    fun verileriSifirla() {
        favoriTarifIdleri.clear() // Favorileri boşalt
        mevcutKullaniciMisafirMi = true // Varsayılan olarak misafir moduna al
    }

    // --- YENİ: TEMA DEĞİŞTİRME ---
    fun temaDegistir() {
        karanlikModuAcikMi = !karanlikModuAcikMi
    }
}