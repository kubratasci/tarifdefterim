package com.example.tarifdeftrerim.ui.sayfalar

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tarifdeftrerim.R
import com.example.tarifdeftrerim.veri.VeriKaynagi
import com.example.tarifdeftrerim.ui.tema.AnaRenk

@Composable
fun KarsilamaEkrani(
    onGirisTikla: () -> Unit,
    onKayitTikla: () -> Unit,
    onDevamTikla: () -> Unit
) {
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    // Scroll state'i en dış katmana vereceğiz
    val scrollState = rememberScrollState()

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        // En dış kutu scroll edilebilir yapıldı
        Box(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                if (isLandscape) {
                    // --- YATAY MOD (Yan Yana) ---
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        // Sol Taraf: Logo
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                            Image(
                                painter = painterResource(id = R.drawable.app_logo),
                                contentDescription = "Logo",
                                modifier = Modifier.size(100.dp) // Biraz küçülttük
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "Tarif Defterim",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                color = AnaRenk
                            )
                        }

                        // Sağ Taraf: Butonlar
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.weight(1f).padding(start = 24.dp)
                        ) {
                            Button(
                                onClick = onGirisTikla,
                                modifier = Modifier.fillMaxWidth(),
                                colors = ButtonDefaults.buttonColors(containerColor = AnaRenk)
                            ) {
                                Text("Giriş Yap")
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            OutlinedButton(
                                onClick = onKayitTikla,
                                modifier = Modifier.fillMaxWidth(),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = AnaRenk)
                            ) {
                                Text("Kayıt Ol")
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            TextButton(onClick = {
                                VeriKaynagi.verileriSifirla()
                                onDevamTikla()
                            }) {
                                Text("Misafir Olarak Devam Et", color = Color.Gray, fontSize = 12.sp)
                            }
                        }
                    }
                } else {
                    // --- DİKEY MOD (Alt Alta - Klasik) ---
                    Image(
                        painter = painterResource(id = R.drawable.app_logo),
                        contentDescription = "Logo",
                        modifier = Modifier.size(180.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Tarif Defterim",
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold,
                        color = AnaRenk
                    )
                    Text(
                        text = "En sevdiğin tarifleri sakla, keşfet ve paylaş!",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.Gray,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                    Spacer(modifier = Modifier.height(48.dp))
                    Button(
                        onClick = onGirisTikla,
                        modifier = Modifier.fillMaxWidth().height(50.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = AnaRenk)
                    ) {
                        Text("Giriş Yap", fontSize = 18.sp)
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    OutlinedButton(
                        onClick = onKayitTikla,
                        modifier = Modifier.fillMaxWidth().height(50.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = AnaRenk)
                    ) {
                        Text("Kayıt Ol", fontSize = 18.sp)
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    TextButton(onClick = {
                        VeriKaynagi.verileriSifirla()
                        onDevamTikla()
                    }) {
                        Text("Misafir Olarak Devam Et", color = Color.Gray)
                    }
                }
            }
        }
    }
}