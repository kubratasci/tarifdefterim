package com.example.tarifdeftrerim

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.tarifdeftrerim.ui.sayfalar.*
import com.example.tarifdeftrerim.ui.tema.TarifdeftrerimTheme
import com.example.tarifdeftrerim.veri.VeriKaynagi

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TarifdeftrerimTheme {
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = "karsilama") {

                    // 1. KARŞILAMA EKRANI (Taban Sayfa)
                    composable("karsilama") {
                        KarsilamaEkrani(
                            onGirisTikla = { navController.navigate("giris") },
                            onKayitTikla = { navController.navigate("kayit") },
                            onDevamTikla = {
                                VeriKaynagi.mevcutKullaniciMisafirMi = true
                                // ÖNEMLİ: popUpTo KULLANMIYORUZ.
                                // Böylece Karşılama ekranı arkada açık kalıyor.
                                // AnaEkran'dan geri basınca buraya düşecek.
                                navController.navigate("ana_ekran")
                            }
                        )
                    }

                    // 2. GİRİŞ EKRANI
                    composable("giris") {
                        GirisEkrani(
                            // Geri butonu direkt bir önceki sayfaya (Karşılama) atar
                            onGeriDon = { navController.popBackStack() },
                            onGirisBasarili = {
                                VeriKaynagi.mevcutKullaniciMisafirMi = false
                                navController.navigate("ana_ekran") {
                                    // Giriş ekranını aradan çıkarıyoruz ama Karşılama kalsın.
                                    popUpTo("karsilama") { inclusive = false }
                                }
                            }
                        )
                    }

                    // 3. KAYIT EKRANI
                    composable("kayit") {
                        KayitEkrani(
                            // Geri butonu direkt bir önceki sayfaya (Karşılama) atar
                            onGeriDon = { navController.popBackStack() },
                            onKayitBasarili = {
                                VeriKaynagi.mevcutKullaniciMisafirMi = false
                                navController.navigate("ana_ekran") {
                                    // Kayıt ekranını aradan çıkarıyoruz ama Karşılama kalsın.
                                    popUpTo("karsilama") { inclusive = false }
                                }
                            }
                        )
                    }

                    // 4. ANA EKRAN (Sekmeli Yapı)
                    composable(
                        route = "ana_ekran?tab={tab}",
                        arguments = listOf(navArgument("tab") {
                            defaultValue = 3
                            type = NavType.IntType
                        })
                    ) { backStackEntry ->
                        val tabIndex = backStackEntry.arguments?.getInt("tab") ?: 3

                        AnaEkran(
                            navController = navController,
                            tarifler = VeriKaynagi.tarifler,
                            onTarifTikla = { tarif ->
                                navController.navigate("detay/${tarif.id}")
                            },
                            onCikisYap = {
                                VeriKaynagi.verileriSifirla()
                                // Çıkış yapınca her şeyi silip en başa (Karşılama) dön
                                navController.navigate("karsilama") {
                                    popUpTo(0)
                                }
                            },
                            baslangicSekmesi = tabIndex
                        )
                    }

                    // 5. DETAY EKRANI
                    composable("detay/{tarifId}") { backStackEntry ->
                        val tarifId = backStackEntry.arguments?.getString("tarifId")?.toIntOrNull()
                        val tarif = VeriKaynagi.tarifler.find { it.id == tarifId }

                        if (tarif != null) {
                            DetayEkrani(
                                tarif = tarif,
                                // Geri butonu stack'teki bir önceki sayfaya atar
                                onGeriGit = { navController.popBackStack() }
                            )
                        }
                    }

                    // --- ALT SAYFALAR ---

                    composable("kaydettiklerim") {
                        KaydettiklerimEkrani(
                            // Geri butonu Defterim sayfasına (AnaEkran'a) atar
                            onGeriDon = { navController.popBackStack() },
                            onEkleTikla = {
                                // Burada yönlendirme yapıyoruz (Stack'i şişirmemek için eskisini siliyoruz)
                                navController.navigate("ana_ekran?tab=1") {
                                    popUpTo("ana_ekran") { inclusive = true }
                                }
                            },
                            onTarifTikla = { tarif -> navController.navigate("detay/${tarif.id}") }
                        )
                    }

                    composable("kendi_tariflerim") {
                        KendiTariflerimEkrani(
                            // Geri butonu Defterim sayfasına atar
                            onGeriDon = { navController.popBackStack() },
                            onTarifEkleGit = { navController.navigate("tarif_ekle") },
                            onTarifTikla = { tarif -> navController.navigate("detay/${tarif.id}") }
                        )
                    }

                    composable("tarif_ekle") {
                        TarifEkleEkrani(
                            // Geri butonu Kendi Tariflerim sayfasına atar
                            onGeriDon = { navController.popBackStack() },
                            // Kaydedince de bir geri sayfaya atar
                            onKaydet = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}