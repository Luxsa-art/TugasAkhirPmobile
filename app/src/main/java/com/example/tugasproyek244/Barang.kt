package com.example.tugasproyek244

data class Barang(
    val gambar: Int,
    val nama: String,
    val lokasi: String,
    val isClaimed: Boolean = false
)