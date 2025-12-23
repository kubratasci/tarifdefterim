package com.example.tarifdeftrerim.ui.bilesenler

import androidx.compose.foundation.Image // YENİ: Icon yerine Image kullanıyoruz
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.tarifdeftrerim.R
import com.example.tarifdeftrerim.ui.tema.AnaRenk
import com.example.tarifdeftrerim.ui.tema.AcikRenk

// --- 1. ÖZEL UYGULAMA LOGOSU (GÜNCELLENDİ) ---
@Composable
fun UygulamaLogosu() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        // Yuvarlak arka plan
        Box(
            modifier = Modifier
                .size(48.dp) // Boyutu biraz büyüttük (Logonun rahat sığması için)
                .clip(CircleShape),
                /*.background(AcikRenk),*/
            contentAlignment = Alignment.Center
        ) {
            // YENİ: Senin Logon
            Image(
                painter = painterResource(id = R.drawable.app_logo4),
                contentDescription = "Uygulama Logosu",
                modifier = Modifier.size(80.dp)
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(
                text = "Tarif Defterim",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = AnaRenk
            )
            Text(
                text = "Mutfağın kalbi",
                style = MaterialTheme.typography.labelSmall,
                color = Color.Gray
            )
        }
    }
}

// --- 2. BOŞ LİSTE MESAJI ---
@Composable
fun BosListeMesaji(
    mesaj: String,
    ikon: ImageVector
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = ikon,
            contentDescription = null,
            modifier = Modifier.size(80.dp),
            tint = AcikRenk
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = mesaj,
            style = MaterialTheme.typography.titleMedium,
            textAlign = TextAlign.Center,
            color = Color.Gray
        )
    }
}

// --- 3. ÖZEL BAŞLIK KARTI ---
@Composable
fun OzelBaslik(metin: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp)
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(AnaRenk, AcikRenk)
                ),
                shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
            )
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = metin,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
    }
}

// --- 4. EMİN MİSİN DİYALOĞU ---
@Composable
fun EminMisinDialog(
    baslik: String = "Emin misiniz?",
    metin: String,
    onOnayla: () -> Unit,
    onVazgec: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onVazgec,
        icon = { Icon(Icons.Default.Warning, null, tint = AnaRenk) },
        title = { Text(baslik, fontWeight = FontWeight.Bold, color = AnaRenk) },
        text = { Text(metin, textAlign = TextAlign.Center) },
        confirmButton = {
            Button(
                onClick = onOnayla,
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
            ) {
                Text("Evet, Sil")
            }
        },
        dismissButton = {
            TextButton(onClick = onVazgec) {
                Text("Vazgeç", color = Color.Gray)
            }
        },
        containerColor = Color.White,
        shape = RoundedCornerShape(16.dp)
    )
}