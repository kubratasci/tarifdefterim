package com.example.tarifdeftrerim.ui.bilesenler

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info // DÜZELTİLDİ: Standart ikon
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.tarifdeftrerim.veri.model.Tarif
import com.example.tarifdeftrerim.ui.tema.AnaRenk
import com.example.tarifdeftrerim.ui.tema.AcikRenk

@Composable
fun TarifKarti(
    tarif: Tarif,
    isFavori: Boolean,
    onClick: () -> Unit,
    onIslemClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(130.dp)
            .padding(horizontal = 4.dp, vertical = 6.dp)
            .shadow(6.dp, RoundedCornerShape(20.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(modifier = Modifier.fillMaxSize(), verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.weight(0.35f).fillMaxHeight()) {
                if (tarif.resimUri != null) {
                    AsyncImage(
                        model = tarif.resimUri,
                        contentDescription = tarif.isim,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Image(
                        painter = painterResource(id = tarif.resimId),
                        contentDescription = tarif.isim,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }

            Box(modifier = Modifier.weight(0.65f).fillMaxHeight().padding(12.dp)) {
                Column {
                    Text(
                        text = tarif.kategori.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = AnaRenk,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = tarif.isim,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        // Timer yerine Info ikonu
                        Icon(Icons.Default.Info, null, Modifier.size(12.dp), tint = Color.Gray)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("${tarif.malzemeler.size} Malzeme", fontSize = 12.sp, color = Color.Gray)
                    }
                }

                IconButton(
                    onClick = { onIslemClick() },
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .size(36.dp)
                        .background(
                            color = if (tarif.isKullaniciYapimi) Color.Red.copy(alpha = 0.1f)
                            else if (isFavori) AcikRenk.copy(alpha = 0.5f)
                            else Color.Transparent,
                            shape = RoundedCornerShape(12.dp)
                        )
                ) {
                    if (tarif.isKullaniciYapimi) {
                        Icon(Icons.Default.Delete, "Sil", tint = Color.Red, modifier = Modifier.size(20.dp))
                    } else {
                        Icon(
                            imageVector = if (isFavori) Icons.Default.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = "Kaydet",
                            tint = if (isFavori) AnaRenk else Color.Gray,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }
    }
}