package com.example.tarifdeftrerim.ui.sayfalar

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.tarifdeftrerim.ui.bilesenler.AramaVeFiltreBolumu
import com.example.tarifdeftrerim.ui.bilesenler.TarifKarti
import com.example.tarifdeftrerim.veri.VeriKaynagi
import com.example.tarifdeftrerim.veri.model.Tarif
import com.example.tarifdeftrerim.ui.tema.AnaRenk
import com.example.tarifdeftrerim.ui.bilesenler.EminMisinDialog

@Composable
fun AnaSayfaEkrani(
    isMisafir: Boolean,
    onTarifTikla: (Tarif) -> Unit
) {
    var aramaMetni by remember { mutableStateOf("") }
    var seciliKategori by remember { mutableStateOf("Tümü") }
    val context = LocalContext.current

    var favoridenCikarilacakTarif by remember { mutableStateOf<Tarif?>(null) }

    if (favoridenCikarilacakTarif != null) {
        EminMisinDialog(
            metin = "${favoridenCikarilacakTarif?.isim} favorilerden çıkarılsın mı?",
            onOnayla = {
                favoridenCikarilacakTarif?.let { VeriKaynagi.favoriDegistir(it.id) }
                favoridenCikarilacakTarif = null
            },
            onVazgec = { favoridenCikarilacakTarif = null }
        )
    }

    val filtrelenmisTarifler = VeriKaynagi.tarifler.filter { tarif ->
        val kategoriUygun = seciliKategori == "Tümü" || tarif.kategori == seciliKategori

        // --- DEĞİŞİKLİK BURADA: startsWith kullanıldı ---
        // contains yerine startsWith kullanarak sadece baş harfe göre arama yapıyoruz.
        val aramaUygun = if (aramaMetni.isEmpty()) true else tarif.isim.startsWith(aramaMetni, ignoreCase = true)

        kategoriUygun && aramaUygun
    }

    Scaffold(
        topBar = {
            AramaVeFiltreBolumu(
                aramaMetni = aramaMetni,
                onAramaDegisti = { aramaMetni = it },
                seciliKategori = seciliKategori,
                onKategoriSec = { seciliKategori = it }
            )
        }
    ) { padding ->
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(padding)
        ) {
            items(filtrelenmisTarifler) { tarif ->
                val isFavori = VeriKaynagi.isFavori(tarif.id)

                TarifKarti(
                    tarif = tarif,
                    isFavori = isFavori,
                    onClick = { onTarifTikla(tarif) },
                    onIslemClick = {
                        if (isMisafir) {
                            Toast.makeText(context, "Kaydetmek için giriş yapmalısınız.", Toast.LENGTH_SHORT).show()
                        } else {
                            if (isFavori) {
                                favoridenCikarilacakTarif = tarif
                            } else {
                                VeriKaynagi.favoriDegistir(tarif.id)
                            }
                        }
                    }
                )
            }
        }
    }
}