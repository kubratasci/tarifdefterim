package com.example.tarifdeftrerim.ui.sayfalar

import android.content.res.Configuration
import android.net.Uri
import android.widget.Toast // Toast mesajı için gerekli
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import coil.compose.AsyncImage
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext // Context için gerekli
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tarifdeftrerim.ui.bilesenler.TarifKarti
import com.example.tarifdeftrerim.veri.VeriKaynagi
import com.example.tarifdeftrerim.veri.model.Tarif
import com.example.tarifdeftrerim.ui.bilesenler.BosListeMesaji
import com.example.tarifdeftrerim.ui.bilesenler.EminMisinDialog
import com.example.tarifdeftrerim.ui.tema.AnaRenk
import com.example.tarifdeftrerim.ui.tema.AcikRenk

// --- 1. KAYDETTİKLERİM EKRANI ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KaydettiklerimEkrani(
    onGeriDon: () -> Unit,
    onEkleTikla: () -> Unit,
    onTarifTikla: (Tarif) -> Unit
) {
    var silinecekTarif by remember { mutableStateOf<Tarif?>(null) }

    if (silinecekTarif != null) {
        EminMisinDialog(
            metin = "${silinecekTarif?.isim} favorilerden çıkarılsın mı?",
            onOnayla = {
                silinecekTarif?.let { VeriKaynagi.favoriDegistir(it.id) }
                silinecekTarif = null
            },
            onVazgec = { silinecekTarif = null }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Kaydettiklerim", fontWeight = FontWeight.Bold, color = AnaRenk) },
                navigationIcon = {
                    IconButton(onClick = onGeriDon) { // Geri butonu
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Geri", tint = AnaRenk)
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onEkleTikla, containerColor = AnaRenk, contentColor = Color.White) {
                Icon(Icons.Default.Add, "Ekle")
            }
        }
    ) { padding ->
        val favoriTarifler = VeriKaynagi.tarifler.filter { VeriKaynagi.isFavori(it.id) }

        if (favoriTarifler.isEmpty()) {
            BosListeMesaji(mesaj = "Henüz favori tarifin yok.\nBeğendiğin lezzetleri kalple, burada saklayalım! ❤️", ikon = Icons.Default.Star)
        } else {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.padding(padding)
            ) {
                items(favoriTarifler) { tarif ->
                    TarifKarti(
                        tarif = tarif,
                        isFavori = true,
                        onClick = { onTarifTikla(tarif) },
                        onIslemClick = { silinecekTarif = tarif }
                    )
                }
            }
        }
    }
}

// --- 2. KENDİ TARİFLERİM EKRANI ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KendiTariflerimEkrani(
    onGeriDon: () -> Unit,
    onTarifEkleGit: () -> Unit,
    onTarifTikla: (Tarif) -> Unit
) {
    var silinecekTarif by remember { mutableStateOf<Tarif?>(null) }

    if (silinecekTarif != null) {
        EminMisinDialog(
            baslik = "Tarifi Sil",
            metin = "${silinecekTarif?.isim} tarifini kalıcı olarak silmek istediğine emin misin?",
            onOnayla = {
                silinecekTarif?.let { VeriKaynagi.tarifSil(it) }
                silinecekTarif = null
            },
            onVazgec = { silinecekTarif = null }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Kendi Tariflerim", fontWeight = FontWeight.Bold, color = AnaRenk) },
                navigationIcon = {
                    IconButton(onClick = onGeriDon) { // Geri Butonu
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Geri", tint = AnaRenk)
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onTarifEkleGit, containerColor = AnaRenk, contentColor = Color.White) {
                Icon(Icons.Default.Add, "Yeni Tarif Ekle")
            }
        }
    ) { padding ->
        val kendiTariflerim = VeriKaynagi.tarifler.filter { it.isKullaniciYapimi }

        if (kendiTariflerim.isEmpty()) {
            BosListeMesaji(mesaj = "Henüz kendi tarifini eklemedin.\nMutfaktaki yeteneklerini konuşturma zamanı! 👨‍🍳", ikon = Icons.Default.Menu)
        } else {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.padding(padding)
            ) {
                items(kendiTariflerim) { tarif ->
                    val isFavori = VeriKaynagi.isFavori(tarif.id)
                    TarifKarti(
                        tarif = tarif,
                        isFavori = isFavori,
                        onClick = { onTarifTikla(tarif) },
                        onIslemClick = { silinecekTarif = tarif }
                    )
                }
            }
        }
    }
}

// --- 3. TARİF EKLEME EKRANI (GÜNCELLENDİ) ---
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun TarifEkleEkrani(
    onGeriDon: () -> Unit,
    onKaydet: () -> Unit
) {
    var tarifAdi by remember { mutableStateOf("") }
    var yapilis by remember { mutableStateOf("") }
    var seciliKategori by remember { mutableStateOf("Diğer") }
    var malzemeGirdisi by remember { mutableStateOf("") }
    val eklenenMalzemeler = remember { mutableStateListOf<String>() }
    var secilenResimUri by remember { mutableStateOf<Uri?>(null) }

    val context = LocalContext.current // Toast mesajı için context

    val galeriBaslatici = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        secilenResimUri = uri
    }

    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    val kategoriler = VeriKaynagi.KATEGORILER.filter { it != "Tümü" }

    // --- DEĞİŞİKLİK BURADA: BOŞ ALAN KONTROLÜ VE UYARI MESAJLARI ---
    fun tarifiKaydet() {
        if (tarifAdi.isBlank()) {
            Toast.makeText(context, "Lütfen tarifin adını giriniz.", Toast.LENGTH_SHORT).show()
        } else if (eklenenMalzemeler.isEmpty()) {
            Toast.makeText(context, "Lütfen en az bir malzeme ekleyiniz.", Toast.LENGTH_SHORT).show()
        } else if (yapilis.isBlank()) {
            Toast.makeText(context, "Lütfen yapılış tarifini yazınız.", Toast.LENGTH_SHORT).show()
        } else {
            // Her şey tamamsa kaydet
            val malzemelerString = eklenenMalzemeler.joinToString(", ")
            VeriKaynagi.tarifEkle(tarifAdi, malzemelerString, yapilis, seciliKategori, secilenResimUri?.toString())
            onKaydet()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Yeni Tarif Ekle", fontWeight = FontWeight.Bold, color = AnaRenk) },
                navigationIcon = { IconButton(onClick = onGeriDon) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Geri", tint = AnaRenk) } },
                actions = {
                    IconButton(onClick = { tarifiKaydet() }) {
                        Icon(Icons.Default.Check, "Kaydet", tint = AnaRenk)
                    }
                }
            )
        }
    ) { padding ->

        val textFieldColors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = AnaRenk,
            focusedLabelColor = AnaRenk,
            cursorColor = AnaRenk
        )

        val formContent: @Composable () -> Unit = {
            Text("Kategori Seç", style = MaterialTheme.typography.titleMedium, color = AnaRenk)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(kategoriler) { kategori ->
                    FilterChip(
                        selected = seciliKategori == kategori,
                        onClick = { seciliKategori = kategori },
                        label = { Text(kategori) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = AcikRenk,
                            selectedLabelColor = MaterialTheme.colorScheme.onSurface
                        )
                    )
                }
            }

            OutlinedTextField(
                value = tarifAdi, onValueChange = { tarifAdi = it },
                label = { Text("Tarif Adı") }, modifier = Modifier.fillMaxWidth(),
                colors = textFieldColors
            )

            Text("Malzemeler (${eklenenMalzemeler.size} adet)", style = MaterialTheme.typography.titleMedium, color = AnaRenk)

            Row(verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = malzemeGirdisi,
                    onValueChange = { malzemeGirdisi = it },
                    label = { Text("Malzeme yaz") },
                    modifier = Modifier.weight(1f),
                    colors = textFieldColors,
                    singleLine = true
                )
                Spacer(modifier = Modifier.width(8.dp))

                FilledIconButton(
                    onClick = {
                        if (malzemeGirdisi.isNotBlank()) {
                            eklenenMalzemeler.add(malzemeGirdisi.trim())
                            malzemeGirdisi = ""
                        }
                    },
                    colors = IconButtonDefaults.filledIconButtonColors(containerColor = AnaRenk)
                ) {
                    Icon(Icons.Default.Add, "Ekle")
                }
            }

            if (eklenenMalzemeler.isNotEmpty()) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    eklenenMalzemeler.forEach { malzeme ->
                        InputChip(
                            selected = true,
                            onClick = { eklenenMalzemeler.remove(malzeme) },
                            label = { Text(malzeme) },
                            trailingIcon = { Icon(Icons.Default.Close, "Sil", Modifier.size(16.dp)) },
                            colors = InputChipDefaults.inputChipColors(
                                selectedContainerColor = AcikRenk
                            )
                        )
                    }
                }
            } else {
                Text("Henüz malzeme eklemedin.", fontSize = 12.sp, color = Color.Gray)
            }

            // --- DEĞİŞİKLİK BURADA: minLines 5 -> 3 YAPILDI ---
            OutlinedTextField(
                value = yapilis, onValueChange = { yapilis = it },
                label = { Text("Yapılışı") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3, // Kutucuk küçüldü
                maxLines = 5,
                colors = textFieldColors
            )

            Button(
                onClick = { tarifiKaydet() },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = AnaRenk)
            ) {
                Text("Tarifi Kaydet")
            }

            // Alt kısımda biraz boşluk bırakalım ki klavye açılınca sıkışmasın
            Spacer(modifier = Modifier.height(24.dp))
        }

        val photoBox: @Composable (Modifier) -> Unit = { modifier ->
            Box(
                modifier = modifier
                    .background(AcikRenk.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                    .clickable {
                        galeriBaslatici.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                    },
                contentAlignment = Alignment.Center
            ) {
                if (secilenResimUri != null) {
                    AsyncImage(
                        model = secilenResimUri,
                        contentDescription = "Seçilen Resim",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize().padding(4.dp)
                    )
                } else {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.Add, null, Modifier.size(40.dp), tint = AnaRenk)
                        Text("Fotoğraf Ekle", color = AnaRenk)
                    }
                }
            }
        }

        if (isLandscape) {
            Row(
                modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)
            ) {
                photoBox(Modifier.weight(0.4f).fillMaxHeight().padding(end = 16.dp))
                Column(
                    modifier = Modifier.weight(0.6f).fillMaxHeight().verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    formContent()
                    Spacer(modifier = Modifier.height(100.dp))
                }
            }
        } else {
            Column(
                modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                photoBox(Modifier.fillMaxWidth().height(200.dp))
                formContent()
            }
        }
    }
}