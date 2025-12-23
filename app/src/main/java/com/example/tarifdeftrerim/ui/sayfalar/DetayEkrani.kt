package com.example.tarifdeftrerim.ui.sayfalar

import android.content.res.Configuration
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color // DÜZELTİLDİ: Import eklendi
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.tarifdeftrerim.veri.model.Tarif
import com.example.tarifdeftrerim.veri.VeriKaynagi
import com.example.tarifdeftrerim.ui.tema.AnaRenk
import com.example.tarifdeftrerim.ui.bilesenler.EminMisinDialog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetayEkrani(
    tarif: Tarif,
    onGeriGit: () -> Unit
) {
    val context = LocalContext.current
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    val isFavori = VeriKaynagi.isFavori(tarif.id)
    val isMisafir = VeriKaynagi.mevcutKullaniciMisafirMi

    var silmeDiyaloguAcik by remember { mutableStateOf(false) }
    var favoriDiyaloguAcik by remember { mutableStateOf(false) }

    if (silmeDiyaloguAcik) {
        EminMisinDialog(
            baslik = "Tarifi Sil",
            metin = "Bu tarifi tamamen silmek istediğine emin misin?",
            onOnayla = {
                VeriKaynagi.tarifSil(tarif)
                Toast.makeText(context, "Tarif silindi.", Toast.LENGTH_SHORT).show()
                silmeDiyaloguAcik = false
                onGeriGit()
            },
            onVazgec = { silmeDiyaloguAcik = false }
        )
    }

    if (favoriDiyaloguAcik) {
        EminMisinDialog(
            metin = "Favorilerden çıkarmak istiyor musun?",
            onOnayla = {
                VeriKaynagi.favoriDegistir(tarif.id)
                favoriDiyaloguAcik = false
            },
            onVazgec = { favoriDiyaloguAcik = false }
        )
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(tarif.isim, fontWeight = FontWeight.Bold) },
                navigationIcon = { IconButton(onClick = { onGeriGit() }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Geri") } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    if (tarif.isKullaniciYapimi) {
                        silmeDiyaloguAcik = true
                    } else {
                        if (isMisafir) {
                            Toast.makeText(context, "Kaydetmek için giriş yapmalısınız.", Toast.LENGTH_SHORT).show()
                        } else {
                            if (isFavori) {
                                favoriDiyaloguAcik = true
                            } else {
                                VeriKaynagi.favoriDegistir(tarif.id)
                            }
                        }
                    }
                },
                containerColor = if (tarif.isKullaniciYapimi) Color.Red else AnaRenk,
                contentColor = Color.White
            ) {
                if (tarif.isKullaniciYapimi) {
                    Icon(Icons.Default.Delete, "Tarifi Sil")
                } else {
                    Icon(
                        imageVector = if (isFavori) Icons.Default.Favorite else Icons.Outlined.FavoriteBorder,
                        contentDescription = "Kaydet"
                    )
                }
            }
        }
    ) { paddingValues ->
        Surface(modifier = Modifier.fillMaxSize().padding(paddingValues), color = MaterialTheme.colorScheme.background) {
            if (isLandscape) {
                Row(modifier = Modifier.fillMaxSize()) {
                    if (tarif.resimUri != null) {
                        AsyncImage(
                            model = tarif.resimUri,
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.weight(1f).fillMaxHeight()
                        )
                    } else {
                        Image(
                            painter = painterResource(id = tarif.resimId),
                            contentDescription = null, contentScale = ContentScale.Crop,
                            modifier = Modifier.weight(1f).fillMaxHeight()
                        )
                    }

                    Column(modifier = Modifier.weight(1f).fillMaxHeight().verticalScroll(rememberScrollState()).padding(16.dp)) {
                        TarifIcerigi(tarif)
                        Spacer(modifier = Modifier.height(80.dp))
                    }
                }
            } else {
                Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
                    if (tarif.resimUri != null) {
                        AsyncImage(
                            model = tarif.resimUri,
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxWidth().height(300.dp)
                        )
                    } else {
                        Image(
                            painter = painterResource(id = tarif.resimId),
                            contentDescription = null, contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxWidth().height(300.dp)
                        )
                    }

                    Column(modifier = Modifier.padding(16.dp)) {
                        TarifIcerigi(tarif)
                        Spacer(modifier = Modifier.height(80.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun TarifIcerigi(tarif: Tarif) {
    Text(text = "Malzemeler", fontSize = 20.sp, fontWeight = FontWeight.SemiBold, color = AnaRenk)
    tarif.malzemeler.forEach { malzeme ->
        Text(text = "• $malzeme", fontSize = 16.sp, modifier = Modifier.padding(vertical = 2.dp))
    }
    Spacer(modifier = Modifier.height(16.dp))
    Divider()
    Spacer(modifier = Modifier.height(16.dp))
    Text(text = "Hazırlanışı", fontSize = 20.sp, fontWeight = FontWeight.SemiBold, color = AnaRenk)
    Text(text = tarif.aciklama, fontSize = 16.sp, lineHeight = 24.sp, modifier = Modifier.padding(top = 8.dp))
}