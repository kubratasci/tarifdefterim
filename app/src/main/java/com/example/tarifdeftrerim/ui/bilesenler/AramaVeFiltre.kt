package com.example.tarifdeftrerim.ui.bilesenler

import android.content.res.Configuration
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import com.example.tarifdeftrerim.veri.VeriKaynagi

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AramaVeFiltreBolumu(
    aramaMetni: String,
    onAramaDegisti: (String) -> Unit,
    seciliKategori: String = "Tümü",
    onKategoriSec: (String) -> Unit = {}
) {
    // Ekranın yönünü kontrol ediyoruz
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    // Ortak kullanılan Arama Kutusu (Kod tekrarı olmasın diye buraya aldık)
    val aramaKutusu: @Composable (Modifier) -> Unit = { modifier ->
        OutlinedTextField(
            value = aramaMetni,
            onValueChange = onAramaDegisti,
            label = { Text("Tarif Ara...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            modifier = modifier, // Modifier dışarıdan gelecek
            shape = MaterialTheme.shapes.medium,
            singleLine = true // Yatayda çok yer kaplamasın diye tek satır zorunluluğu
        )
    }

    // Ortak kullanılan Filtre Listesi
    val filtreListesi: @Composable (Modifier) -> Unit = { modifier ->
        LazyRow(
            modifier = modifier,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(horizontal = 4.dp) // Hafif boşluk
        ) {
            items(VeriKaynagi.KATEGORILER) { kategori ->
                FilterChip(
                    selected = (seciliKategori == kategori),
                    onClick = { onKategoriSec(kategori) },
                    label = { Text(kategori) }
                )
            }
        }
    }

    if (isLandscape) {
        // --- YATAY MOD (YAN YANA DİZİLİM) ---
        // Arama Solda, Filtreler Sağda -> Yükseklikten tasarruf!
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Arama kutusu ekranın %40'ını kaplasın
            aramaKutusu(Modifier.weight(0.4f))

            Spacer(modifier = Modifier.width(12.dp))

            // Filtreler kalan %60'ı kaplasın
            filtreListesi(Modifier.weight(0.6f))
        }
    } else {
        // --- DİKEY MOD (ALT ALTA DİZİLİM) ---
        // Eski hali gibi çalışır
        Column(modifier = Modifier.padding(16.dp)) {
            aramaKutusu(Modifier.fillMaxWidth())

            Spacer(modifier = Modifier.height(8.dp))

            filtreListesi(Modifier.fillMaxWidth())
        }
    }
}