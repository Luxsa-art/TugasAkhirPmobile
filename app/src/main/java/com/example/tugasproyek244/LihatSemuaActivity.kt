package com.example.tugasproyek244

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.ImageButton
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

class LihatSemuaActivity : AppCompatActivity() {

    private lateinit var rvSemuaBarang: RecyclerView
    private val list = ArrayList<Barang>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lihat_semua)

        // --- KODE TES FIREBASE --- 
        val db = Firebase.firestore
        db.collection("coba-koneksi") // Mencoba mengakses koleksi dummy
            .get()
            .addOnSuccessListener { 
                Log.d("FirebaseCheck", "Koneksi ke Firebase BERHASIL.")
            }
            .addOnFailureListener { e ->
                Log.e("FirebaseCheck", "Koneksi ke Firebase GAGAL.", e)
            }
        // -------------------------

        val btnBack: ImageButton = findViewById(R.id.btn_back)
        btnBack.setOnClickListener {
            finish()
        }

        rvSemuaBarang = findViewById(R.id.rv_semua_barang)
        rvSemuaBarang.setHasFixedSize(true)

        list.addAll(getListBarang())
        showRecyclerGrid()
    }

    private fun getListBarang(): ArrayList<Barang> {
        // Menggunakan data yang sama dengan halaman utama untuk saat ini
        val listBarang = ArrayList<Barang>()
        listBarang.add(Barang(R.drawable.tumble, "Tempat Minum", ""))
        listBarang.add(Barang(R.drawable.tws, "TWS", ""))
        listBarang.add(Barang(R.drawable.kunci_motor, "Kunci Motor", "Kampus 1 Lantai 2", false))
        listBarang.add(Barang(R.drawable.laptop_charger, "Charger Laptop", "Perpustakaan", true))
        return listBarang
    }

    private fun showRecyclerGrid() {
        rvSemuaBarang.layoutManager = GridLayoutManager(this, 2)
        val gridBarangAdapter = BarangGridAdapter(list)
        rvSemuaBarang.adapter = gridBarangAdapter
    }
}