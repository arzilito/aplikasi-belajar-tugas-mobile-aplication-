package com.android.belajaranak

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Data class sederhana untuk menyimpan informasi warna
data class InfoWarna(val nama: String, val color: Color)

// Daftar warna yang akan kita tampilkan
fun getDaftarWarna(): List<InfoWarna> {
    return listOf(
        InfoWarna("Merah", Color.Red),
        InfoWarna("Kuning", Color.Yellow),
        InfoWarna("Hijau", Color.Green),
        InfoWarna("Biru", Color.Blue),
        InfoWarna("Oranye", Color(0xFFFFA500)),
        InfoWarna("Ungu", Color(0xFF800080)),
        InfoWarna("Hitam", Color.Black),
        InfoWarna("Putih", Color.White),
        InfoWarna("Cokelat", Color(0xFF8B4513)),
        InfoWarna("Abu-abu", Color.Gray)
    )
}

@Composable
fun BelajarWarnaTheme(content: @Composable () -> Unit) {
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            content()
        }
    }
}

class BelajarWarnaActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BelajarWarnaTheme {
                WarnaScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun WarnaScreen() {
    val context = LocalContext.current
    val daftarWarna = remember { getDaftarWarna() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Belajar Warna",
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
                maxItemsInEachRow = 2 // Kita tampilkan 2 warna per baris
            ) {
                daftarWarna.forEach { infoWarna ->
                    ColorCard(
                        infoWarna = infoWarna,
                        onClick = {
                            // TODO: Tambahkan aksi pemutar suara di sini nanti
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun ColorCard(infoWarna: InfoWarna, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .size(width = 150.dp, height = 180.dp) // Kartu lebih besar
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
            // Kotak warnanya
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f) // Mengisi bagian atas
                    .padding(16.dp)
                    .background(infoWarna.color, shape = RoundedCornerShape(12.dp))
            )

            // Teks nama warna
            Text(
                text = infoWarna.nama,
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
fun WarnaScreenPreview() {
    BelajarWarnaTheme {
        WarnaScreen()
    }
}