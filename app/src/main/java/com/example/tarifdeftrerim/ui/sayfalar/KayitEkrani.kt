package com.example.tarifdeftrerim.ui.sayfalar

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tarifdeftrerim.R
import com.example.tarifdeftrerim.ui.tema.AnaRenk
import com.example.tarifdeftrerim.veri.Kullanici
import com.example.tarifdeftrerim.veri.VeriKaynagi

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KayitEkrani(
    onGeriDon: () -> Unit,
    onKayitBasarili: () -> Unit
) {
    var eposta by remember { mutableStateOf("") }
    var sifre by remember { mutableStateOf("") }
    var sifreTekrar by remember { mutableStateOf("") }
    var hataMesaji by remember { mutableStateOf<String?>(null) }

    // Göz ikonları için durumlar
    var sifreGorunurMu by remember { mutableStateOf(false) }
    var sifreTekrarGorunurMu by remember { mutableStateOf(false) }

    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    val scrollState = rememberScrollState()

    fun kayitOl() {
        if (eposta.isBlank() || sifre.isBlank() || sifreTekrar.isBlank()) {
            hataMesaji = "Lütfen tüm alanları doldurunuz."
            return
        }

        if (sifre != sifreTekrar) {
            hataMesaji = "Şifreler eşleşmiyor!"
            return
        }

        // Kayıt İşlemi
        VeriKaynagi.kullanicilar.add(Kullanici(eposta, sifre))
        VeriKaynagi.mevcutKullaniciMisafirMi = false
        onKayitBasarili()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Kayıt Ol", fontWeight = FontWeight.Bold, color = AnaRenk) },
                navigationIcon = {
                    IconButton(onClick = onGeriDon) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Geri", tint = AnaRenk)
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(scrollState),
            contentAlignment = Alignment.Center
        ) {
            if (isLandscape) {
                // --- YATAY MOD ---
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Column(
                        modifier = Modifier.weight(1.5f).padding(end = 16.dp)
                    ) {
                        if (hataMesaji != null) {
                            Text(hataMesaji!!, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(bottom = 8.dp))
                        }

                        OutlinedTextField(
                            value = eposta, onValueChange = { eposta = it; hataMesaji = null },
                            label = { Text("E-posta") },
                            leadingIcon = { Icon(Icons.Default.Email, null) },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AnaRenk, focusedLabelColor = AnaRenk)
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        // Şifre
                        OutlinedTextField(
                            value = sifre, onValueChange = { sifre = it; hataMesaji = null },
                            label = { Text("Şifre") },
                            leadingIcon = { Icon(Icons.Default.Lock, null) },
                            singleLine = true,
                            visualTransformation = if(sifreGorunurMu) VisualTransformation.None else PasswordVisualTransformation(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                            trailingIcon = {
                                IconButton(onClick = { sifreGorunurMu = !sifreGorunurMu }) {
                                    Icon(imageVector = if (sifreGorunurMu) Icons.Default.Info else Icons.Default.Lock, contentDescription = "Şifreyi Göster")
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AnaRenk, focusedLabelColor = AnaRenk)
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        // Şifre Tekrar
                        OutlinedTextField(
                            value = sifreTekrar, onValueChange = { sifreTekrar = it; hataMesaji = null },
                            label = { Text("Şifre Tekrar") },
                            leadingIcon = { Icon(Icons.Default.Lock, null) },
                            singleLine = true,
                            visualTransformation = if(sifreTekrarGorunurMu) VisualTransformation.None else PasswordVisualTransformation(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                            trailingIcon = {
                                IconButton(onClick = { sifreTekrarGorunurMu = !sifreTekrarGorunurMu }) {
                                    Icon(imageVector = if (sifreTekrarGorunurMu) Icons.Default.Info else Icons.Default.Lock, contentDescription = "Şifreyi Göster")
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AnaRenk, focusedLabelColor = AnaRenk)
                        )
                    }

                    Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                        Button(
                            onClick = { kayitOl() },
                            modifier = Modifier.fillMaxWidth().height(100.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = AnaRenk)
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(Icons.Default.Person, null)
                                Text("ARAMIZA KATIL", fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                            }
                        }
                    }
                }

            } else {
                // --- DİKEY MOD ---
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.widthIn(max = 400.dp)) {
                    Image(painter = painterResource(id = R.drawable.app_logo), contentDescription = null, modifier = Modifier.size(100.dp))
                    Spacer(modifier = Modifier.height(24.dp))

                    if (hataMesaji != null) {
                        Text(hataMesaji!!, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(bottom = 8.dp))
                    }

                    OutlinedTextField(
                        value = eposta, onValueChange = { eposta = it; hataMesaji = null },
                        label = { Text("E-posta") },
                        leadingIcon = { Icon(Icons.Default.Email, null) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AnaRenk, focusedLabelColor = AnaRenk)
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    // Şifre
                    OutlinedTextField(
                        value = sifre, onValueChange = { sifre = it; hataMesaji = null },
                        label = { Text("Şifre") },
                        leadingIcon = { Icon(Icons.Default.Lock, null) },
                        singleLine = true,
                        visualTransformation = if(sifreGorunurMu) VisualTransformation.None else PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        trailingIcon = {
                            IconButton(onClick = { sifreGorunurMu = !sifreGorunurMu }) {
                                Icon(imageVector = if (sifreGorunurMu) Icons.Default.Info else Icons.Default.Lock, contentDescription = "Şifreyi Göster")
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AnaRenk, focusedLabelColor = AnaRenk)
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    // Şifre Tekrar
                    OutlinedTextField(
                        value = sifreTekrar, onValueChange = { sifreTekrar = it; hataMesaji = null },
                        label = { Text("Şifre Tekrar") },
                        leadingIcon = { Icon(Icons.Default.Lock, null) },
                        singleLine = true,
                        visualTransformation = if(sifreTekrarGorunurMu) VisualTransformation.None else PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        trailingIcon = {
                            IconButton(onClick = { sifreTekrarGorunurMu = !sifreTekrarGorunurMu }) {
                                Icon(imageVector = if (sifreTekrarGorunurMu) Icons.Default.Info else Icons.Default.Lock, contentDescription = "Şifreyi Göster")
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AnaRenk, focusedLabelColor = AnaRenk)
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    Button(
                        onClick = { kayitOl() },
                        modifier = Modifier.fillMaxWidth().height(50.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = AnaRenk)
                    ) {
                        Text("Kayıt Ol", fontSize = 18.sp)
                    }
                }
            }
        }
    }
}