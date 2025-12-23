package com.example.tarifdeftrerim.ui.sayfalar

import android.content.res.Configuration
import androidx.activity.compose.BackHandler // <--- BU ÇOK ÖNEMLİ
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.tarifdeftrerim.R
import com.example.tarifdeftrerim.veri.model.Tarif
import com.example.tarifdeftrerim.veri.VeriKaynagi
import com.example.tarifdeftrerim.ui.bilesenler.UygulamaLogosu
import com.example.tarifdeftrerim.ui.tema.AnaRenk
import com.example.tarifdeftrerim.ui.tema.AcikRenk
import androidx.compose.ui.graphics.graphicsLayer

val PembeAna = AnaRenk

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnaEkran(
    navController: NavController,
    tarifler: List<Tarif>,
    onTarifTikla: (Tarif) -> Unit,
    onCikisYap: () -> Unit,
    baslangicSekmesi: Int = 3
) {
    // Sayfa durumunu hafızada tut
    var seciliSekme by rememberSaveable { mutableIntStateOf(baslangicSekmesi) }

    // --- HİYERARŞİK GERİ TUŞU YÖNETİMİ ---
    // Mantık: Eğer şu an Logo ekranında (3) DEĞİLSEK, geri tuşu bizi Logo ekranına (3) atsın.
    // Eğer zaten Logo ekranındaysak (3), bu kod çalışmaz ve sistem normal geri işlevini yapar
    // (yani MainActivity'deki bir önceki sayfaya, Karşılama ekranına döner).
    BackHandler(enabled = seciliSekme != 3) {
        seciliSekme = 3
    }
    // -------------------------------------

    val isMisafir = VeriKaynagi.mevcutKullaniciMisafirMi
    val karanlikMod = VeriKaynagi.karanlikModuAcikMi
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    Scaffold(
        topBar = {
            Surface(shadowElevation = 4.dp) {
                CenterAlignedTopAppBar(
                    title = { UygulamaLogosu() },
                    navigationIcon = {
                        IconButton(onClick = {
                            VeriKaynagi.verileriSifirla()
                            onCikisYap()
                        }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, "Çıkış Yap", tint = AnaRenk)
                        }
                    },
                    actions = {
                        Switch(
                            checked = karanlikMod,
                            onCheckedChange = { VeriKaynagi.temaDegistir() },
                            thumbContent = {
                                Icon(
                                    imageVector = if (karanlikMod) Icons.Default.Star else Icons.Default.Settings,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = AnaRenk,
                                checkedTrackColor = AcikRenk,
                                checkedIconColor = Color.White,
                                uncheckedThumbColor = Color.Gray,
                                uncheckedTrackColor = Color.White,
                                uncheckedIconColor = Color.White
                            ),
                            modifier = Modifier.scale(0.8f)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                )
            }
        },
        bottomBar = {
            if (!isLandscape) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = AnaRenk
                ) {
                    NavigationBarItem(
                        selected = seciliSekme == 0,
                        onClick = { seciliSekme = 0 },
                        icon = { Icon(Icons.Default.Edit, "Defterim") },
                        label = { Text("Defterim") },
                        colors = NavigationBarItemDefaults.colors(selectedIconColor = AnaRenk, indicatorColor = AnaRenk.copy(alpha = 0.2f))
                    )
                    NavigationBarItem(
                        selected = seciliSekme == 1,
                        onClick = { seciliSekme = 1 },
                        icon = { Icon(Icons.Default.Home, "Ana Sayfa") },
                        label = { Text("Ana Sayfa") }, // Burası Tariflerin olduğu yer
                        colors = NavigationBarItemDefaults.colors(selectedIconColor = AnaRenk, indicatorColor = AnaRenk.copy(alpha = 0.2f))
                    )
                    NavigationBarItem(
                        selected = seciliSekme == 2,
                        onClick = { seciliSekme = 2 },
                        icon = { Icon(Icons.Default.Face, "Asistan") },
                        label = { Text("Asistan") },
                        colors = NavigationBarItemDefaults.colors(selectedIconColor = AnaRenk, indicatorColor = AnaRenk.copy(alpha = 0.2f))
                    )
                }
            }
        }
    ) { paddingValues ->
        Row(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            Box(modifier = Modifier.weight(1f)) {
                when (seciliSekme) {
                    0 -> {
                        if (isMisafir) {
                            MisafirUyariEkrani(onGirisYap = { navController.navigate("giris") }, onKayitOl = { navController.navigate("kayit") })
                        } else {
                            DefterimEkrani(onKaydettiklerimTikla = { navController.navigate("kaydettiklerim") }, onKendiTariflerimTikla = { navController.navigate("kendi_tariflerim") })
                        }
                    }
                    1 -> AnaSayfaEkrani(isMisafir = isMisafir, onTarifTikla = onTarifTikla)
                    2 -> AsistanEkrani(navController = navController)
                    3 -> BaslangicLogosu() // Burası "Mutfağına Hoş Geldin" ekranı
                }
            }
            if (isLandscape) {
                VerticalDivider(color = AcikRenk.copy(alpha = 0.5f))
                NavigationRail(containerColor = MaterialTheme.colorScheme.surface, contentColor = AnaRenk, modifier = Modifier.width(80.dp)) {
                    Spacer(modifier = Modifier.weight(1f))
                    NavigationRailItem(selected = seciliSekme == 0, onClick = { seciliSekme = 0 }, icon = { Icon(Icons.Default.Edit, "Defterim") }, label = { Text("Defterim", fontSize = 10.sp) }, colors = NavigationRailItemDefaults.colors(selectedIconColor = AnaRenk, indicatorColor = AnaRenk.copy(alpha = 0.2f)))
                    Spacer(modifier = Modifier.height(12.dp))
                    NavigationRailItem(selected = seciliSekme == 1, onClick = { seciliSekme = 1 }, icon = { Icon(Icons.Default.Home, "Ana Sayfa") }, label = { Text("Ana Sayfa", fontSize = 10.sp) }, colors = NavigationRailItemDefaults.colors(selectedIconColor = AnaRenk, indicatorColor = AnaRenk.copy(alpha = 0.2f)))
                    Spacer(modifier = Modifier.height(12.dp))
                    NavigationRailItem(selected = seciliSekme == 2, onClick = { seciliSekme = 2 }, icon = { Icon(Icons.Default.Face, "Asistan") }, label = { Text("Asistan", fontSize = 10.sp) }, colors = NavigationRailItemDefaults.colors(selectedIconColor = AnaRenk, indicatorColor = AnaRenk.copy(alpha = 0.2f)))
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

// ... Alt bileşenler aynı kalacak ...
@Composable
fun BaslangicLogosu() {
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    val scrollState = rememberScrollState()
    Box(modifier = Modifier.fillMaxSize().verticalScroll(scrollState), contentAlignment = Alignment.Center) {
        if (isLandscape) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center, modifier = Modifier.padding(16.dp)) {
                Image(painter = painterResource(id = R.drawable.app_logo), contentDescription = "Logo", modifier = Modifier.size(100.dp))
                Spacer(modifier = Modifier.width(24.dp))
                Column {
                    Text("Mutfağına Hoş Geldin!", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = AnaRenk)
                    Text("Bugün hangi lezzeti keşfedeceğiz?", style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
                }
            }
        } else {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                Image(painter = painterResource(id = R.drawable.app_logo2), contentDescription = "Logo", modifier = Modifier.size(200.dp))
                Spacer(modifier = Modifier.height(24.dp))
                Text("Mutfağına Hoş Geldin!", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = AnaRenk)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Bugün hangi lezzeti keşfedeceğiz?", style = MaterialTheme.typography.bodyLarge, color = Color.Gray)
            }
        }
    }
}

@Composable
fun MisafirUyariEkrani(onGirisYap: () -> Unit, onKayitOl: () -> Unit) {
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    val scrollState = rememberScrollState()
    Column(modifier = Modifier.fillMaxSize().padding(24.dp).verticalScroll(scrollState), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        if (isLandscape) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Default.Lock, null, Modifier.size(40.dp), tint = MaterialTheme.colorScheme.secondary)
                    Text("Giriş Yapmalısınız", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                }
                Column(modifier = Modifier.weight(1f).padding(start=16.dp)) {
                    Button(onClick = onGirisYap, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = AnaRenk)) { Text("Giriş Yap") }
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedButton(onClick = onKayitOl, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.outlinedButtonColors(contentColor = AnaRenk)) { Text("Kayıt Ol") }
                }
            }
        } else {
            Icon(Icons.Default.Lock, null, Modifier.size(64.dp), tint = MaterialTheme.colorScheme.secondary)
            Spacer(modifier = Modifier.height(16.dp))
            Text("Defterim özelliğini kullanabilmek için giriş yapmalısınız.", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
            Spacer(modifier = Modifier.height(24.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Button(onClick = onGirisYap, modifier = Modifier.weight(1f), colors = ButtonDefaults.buttonColors(containerColor = AnaRenk)) { Text("Giriş Yap") }
                OutlinedButton(onClick = onKayitOl, modifier = Modifier.weight(1f), colors = ButtonDefaults.outlinedButtonColors(contentColor = AnaRenk)) { Text("Kayıt Ol") }
            }
        }
    }
}
fun Modifier.scale(scale: Float): Modifier = this.then(Modifier.graphicsLayer(scaleX = scale, scaleY = scale))