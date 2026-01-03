package com.example.tugasproyek244

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class KeteranganActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_keterangan)

        val ivPreview: ImageView = findViewById(R.id.iv_preview_gambar)
        val imageUriString = intent.getStringExtra("image_uri")
        if (imageUriString != null) {
            val imageUri = Uri.parse(imageUriString)
            ivPreview.setImageURI(imageUri)
        }

        val btnUpload: ImageButton = findViewById(R.id.btn_upload)
        val etNamaBarang: EditText = findViewById(R.id.et_nama_barang)
        val etLokasi: EditText = findViewById(R.id.et_lokasi)

        btnUpload.setOnClickListener {
            val namaBarang = etNamaBarang.text.toString()
            val lokasiBarang = etLokasi.text.toString()

            // TODO: Proses upload ke Firebase akan ditambahkan di sini

            // Buat intent untuk kembali ke MainActivity
            val intent = Intent(this, MainActivity::class.java).apply {
                // Flags ini akan membersihkan semua activity di atas MainActivity
                // dan membawamu kembali ke instance MainActivity yang sudah ada.
                addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
                putExtra("nama_barang_baru", namaBarang)
                putExtra("lokasi_barang_baru", lokasiBarang)
                putExtra("image_uri_baru", imageUriString) 
            }
            startActivity(intent)
            finish()
        }
    }
}