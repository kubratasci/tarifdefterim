package com.example.tarifdeftrerim.ui.sayfalar

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.tarifdeftrerim.R
import com.example.tarifdeftrerim.veri.VeriKaynagi
import com.example.tarifdeftrerim.veri.model.Tarif
import com.example.tarifdeftrerim.ui.tema.AnaRenk
import com.example.tarifdeftrerim.ui.tema.AcikRenk
import com.example.tarifdeftrerim.ui.bilesenler.TarifKarti

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AsistanEkrani(
    navController: NavController
) {
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    val referansMalzemeler = remember {
        VeriKaynagi.tarifler.flatMap { it.malzemeler }.distinct().sorted()
    }
    val secilenMalzemeler = remember { mutableStateListOf<String>() }
    var malzemeArama by remember { mutableStateOf("") }
    var oneriListesi by remember { mutableStateOf<List<Tarif>>(emptyList()) }
    var aramaYapildiMi by remember { mutableStateOf(false) }

    // --- ARAMA MANTIĞINI TEK YERDE TANIMLADIK ---
    // Böylece hem yukarıdaki hem aşağıdaki butonda aynı kodu kullanabiliriz
    val aramaIslemi = {
        aramaYapildiMi = true
        val uygunTarifler = VeriKaynagi.tarifler.filter { tarif ->
            var eslesenSayisi = 0
            tarif.malzemeler.forEach { tm ->
                if (secilenMalzemeler.any { sm -> tm.contains(sm, ignoreCase = true) }) eslesenSayisi++
            }
            val toplam = tarif.malzemeler.size
            if (toplam == 0) false else {
                val oran = (eslesenSayisi.toDouble() / toplam.toDouble()) * 100
                oran >= 50.0
            }
        }
        oneriListesi = uygunTarifler
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // --- BAŞLIK BÖLÜMÜ ---
        if (isLandscape) {
            // Yatay modda başlık daha da küçük olsun veya hiç olmasın
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 4.dp)) {
                Image(painter = painterResource(id = R.drawable.app_logo), contentDescription = null, modifier = Modifier.size(32.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Akıllı Asistan", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = AnaRenk)
            }
        } else {
            Image(painter = painterResource(id = R.drawable.app_logo3), contentDescription = null, modifier = Modifier.size(80.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text("Akıllı Asistan", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = AnaRenk)
            Text("Dolabındaki malzemeleri ekle, sana en uygun tarifleri bulayım.", color = Color.Gray, fontSize = 14.sp, textAlign = TextAlign.Center)
            Spacer(modifier = Modifier.height(24.dp))
        }

        // --- ARAMA VE BUTONLAR SATIRI ---
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            // 1. Arama Kutusu (Weight ile kalan alanı kaplar)
            OutlinedTextField(
                value = malzemeArama,
                onValueChange = {
                    malzemeArama = it
                    aramaYapildiMi = false
                },
                label = { Text(if(isLandscape) "Malzeme..." else "Malzeme yaz (Örn: Yumurta)") },
                modifier = Modifier.weight(1f),
                leadingIcon = { Icon(Icons.Default.Search, null, tint = AnaRenk) },
                trailingIcon = { if (malzemeArama.isNotEmpty()) IconButton(onClick = { malzemeArama = "" }) { Icon(Icons.Default.Clear, null) } },
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AnaRenk, focusedLabelColor = AnaRenk),
                singleLine = true
            )

            Spacer(modifier = Modifier.width(8.dp))

            // 2. Ekle Butonu (Her zaman var)
            FilledIconButton(
                onClick = {
                    if (malzemeArama.isNotBlank()) {
                        val eklenecek = malzemeArama.trim()
                        if (secilenMalzemeler.none { it.equals(eklenecek, ignoreCase = true) }) {
                            secilenMalzemeler.add(eklenecek)
                        }
                        malzemeArama = ""
                    }
                },
                enabled = malzemeArama.isNotBlank(),
                colors = IconButtonDefaults.filledIconButtonColors(containerColor = AnaRenk)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Ekle")
            }

            // 3. TARİF BUL BUTONU (Sadece YATAY modda buraya gelir)
            if (isLandscape) {
                Spacer(modifier = Modifier.width(8.dp))
                Button(
                    onClick = aramaIslemi,
                    enabled = secilenMalzemeler.isNotEmpty(),
                    colors = ButtonDefaults.buttonColors(containerColor = AnaRenk),
                    contentPadding = PaddingValues(horizontal = 16.dp)
                ) {
                    Text("Bul")
                }
            }
        }

        // --- AKILLI ÖNERİLER (Chipler) ---
        if (malzemeArama.isNotEmpty()) {
            val oneriler = referansMalzemeler.filter {
                it.contains(malzemeArama, ignoreCase = true) && secilenMalzemeler.none { secilen -> secilen.equals(it, ignoreCase = true) }
            }.take(3)

            if (oneriler.isNotEmpty()) {
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = 100.dp),
                    modifier = Modifier.fillMaxWidth().heightIn(max = 60.dp).padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(oneriler) { oneri ->
                        SuggestionChip(
                            onClick = { secilenMalzemeler.add(oneri); malzemeArama = "" },
                            label = { Text(oneri) },
                            colors = SuggestionChipDefaults.suggestionChipColors(containerColor = AcikRenk.copy(alpha = 0.5f))
                        )
                    }
                }
            }
        }

        // --- SEÇİLEN MALZEMELER ---
        if (secilenMalzemeler.isNotEmpty()) {
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 80.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    // Yatayda seçilenler listesini de küçültelim ki sonuçlara yer kalsın
                    .heightIn(max = if(isLandscape) 50.dp else 150.dp)
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                items(secilenMalzemeler) { secilen ->
                    InputChip(
                        selected = true,
                        onClick = { secilenMalzemeler.remove(secilen) },
                        label = { Text(secilen) },
                        trailingIcon = { Icon(Icons.Default.Clear, null, Modifier.size(12.dp), tint = Color.White) },
                        colors = InputChipDefaults.inputChipColors(
                            selectedContainerColor = AnaRenk,
                            selectedLabelColor = Color.White,
                            selectedTrailingIconColor = Color.White
                        ),
                        border = null
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // --- TARİF BUL BUTONU (Sadece DİKEY modda aşağıda kalır) ---
        if (!isLandscape) {
            Button(
                onClick = aramaIslemi,
                modifier = Modifier.fillMaxWidth().height(45.dp),
                enabled = secilenMalzemeler.isNotEmpty(),
                colors = ButtonDefaults.buttonColors(containerColor = AnaRenk)
            ) {
                Text("Tarif Bul", fontSize = 16.sp)
            }
        }

        // --- SONUÇ LİSTESİ ---
        if (aramaYapildiMi) {
            Spacer(modifier = Modifier.height(8.dp))
            if (oneriListesi.isEmpty()) {
                Text("Tarif bulunamadı 😔", color = Color.Gray, modifier = Modifier.padding(top=16.dp))
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f), // Kalan tüm alanı kapla
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 80.dp)
                ) {
                    items(oneriListesi) { tarif ->
                        val isFavori = VeriKaynagi.isFavori(tarif.id)
                        TarifKarti(
                            tarif = tarif,
                            isFavori = isFavori,
                            onClick = { navController.navigate("detay/${tarif.id}") },
                            onIslemClick = { VeriKaynagi.favoriDegistir(tarif.id) }
                        )
                    }
                }
            }
        }
    }
}
