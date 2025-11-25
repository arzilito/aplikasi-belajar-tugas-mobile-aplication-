package com.android.belajaranak

import android.annotation.SuppressLint
import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Data class untuk menyimpan info bangun datar
// Kita gunakan nama file gambar (String) agar aman
data class InfoBangunDatar(val nama: String, val namaFileGambar: String)

// Daftar bangun datar yang akan kita tampilkan
fun getDaftarBangunDatar(): List<InfoBangunDatar> {
    return listOf(
        InfoBangunDatar("Lingkaran", "ic_lingkaran"),
        InfoBangunDatar("Persegi", "ic_persegi"),
        InfoBangunDatar("Segitiga", "ic_segitiga"),
        InfoBangunDatar("Persegi Panjang", "ic_persegipanjang"),
        InfoBangunDatar("Bintang", "ic_bintang"),
        InfoBangunDatar("Hati", "ic_hati"),
        InfoBangunDatar("Oval", "ic_oval"),
        InfoBangunDatar("Trapesium", "ic_trapesium")
    )
}

@Composable
fun BelajarBangunDatarTheme(content: @Composable () -> Unit) {
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            content()
        }
    }
}

class BelajarBangunDatarActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BelajarBangunDatarTheme {
                BangunDatarScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun BangunDatarScreen() {
    val context = LocalContext.current
    val daftarBangun = remember { getDaftarBangunDatar() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Belajar Bangun Datar",
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = {
                        (context as? Activity)?.finish()
                    }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Kembali"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White,
                    titleContentColor = Color.Black,
                    navigationIconContentColor = Color.Black
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            FlowRow(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                maxItemsInEachRow = 2 // 2 gambar per baris
            ) {
                daftarBangun.forEach { infoBangun ->
                    ShapeCard(
                        infoBangun = infoBangun,
                        onClick = {
                            // TODO: Tambahkan aksi pemutar suara di sini nanti
                        }
                    )
                }
            }
        }
    }
}

@SuppressLint("DiscouragedApi")
@Composable
fun ShapeCard(infoBangun: InfoBangunDatar, onClick: () -> Unit) {
    val context = LocalContext.current
    // Cari ID gambar di folder 'drawable' berdasarkan nama filenya
    val imageResId = remember(infoBangun.namaFileGambar) {
        context.resources.getIdentifier(
            infoBangun.namaFileGambar,
            "drawable",
            context.packageName
        )
    }

    Card(
        modifier = Modifier
            .padding(8.dp)
            .size(width = 150.dp, height = 180.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Jika gambar ditemukan (resId != 0), tampilkan.
            if (imageResId != 0) {
                Image(
                    painter = painterResource(id = imageResId),
                    contentDescription = infoBangun.nama,
                    modifier = Modifier
                        .weight(1f)
                        .padding(16.dp),
                    contentScale = ContentScale.Fit
                )
            } else {
                // Jika gambar tidak ada, tampilkan placeholder
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .padding(16.dp)
                        .background(Color.LightGray, RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Gambar\n'${infoBangun.namaFileGambar}'\nhilang",
                        textAlign = TextAlign.Center,
                        fontSize = 12.sp
                    )
                }
            }

            // Teks nama bangun datar
            Text(
                text = infoBangun.nama,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun BangunDatarScreenPreview() {
    BelajarBangunDatarTheme {
        BangunDatarScreen()
    }
}