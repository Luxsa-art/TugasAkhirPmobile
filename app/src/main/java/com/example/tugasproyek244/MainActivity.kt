package com.example.tugasproyek244

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var rvBarangHariIni: RecyclerView
    private lateinit var rvBarangTemuan: RecyclerView
    private val listHorizontal = ArrayList<Barang>()
    private val allListVertical = ArrayList<Barang>()
    private lateinit var barangVerticalAdapter: BarangVerticalAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvBarangHariIni = findViewById(R.id.rv_hari_ini)
        rvBarangHariIni.setHasFixedSize(true)

        rvBarangTemuan = findViewById(R.id.rv_barang_temuan)
        rvBarangTemuan.setHasFixedSize(true)

        if (allListVertical.isEmpty()) { // Hanya isi data contoh jika daftar masih kosong
            allListVertical.addAll(getInitialListBarangVertical())
        }
        if (listHorizontal.isEmpty()) {
            listHorizontal.addAll(getListBarangHorizontal())
        }

        setupInitialView()
        setupButtonListeners()

        val fab: FloatingActionButton = findViewById(R.id.fab)
        fab.setOnClickListener {
            val intent = Intent(this, AmbilGambarActivity::class.java)
            startActivity(intent)
        }

        val bottomNavigationView: BottomNavigationView = findViewById(R.id.bottom_navigation_view)
        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                else -> false
            }
        }

        val tvLihatSemua: TextView = findViewById(R.id.tv_lihat_semua)
        tvLihatSemua.setOnClickListener {
            startActivity(Intent(this, LihatSemuaActivity::class.java))
        }
    }

    override fun onNewIntent(intent: Intent?) {
        super.onNewIntent(intent)
        // Menangkap data baru dari KeteranganActivity
        intent?.let {
            val namaBarang = it.getStringExtra("nama_barang_baru")
            val lokasiBarang = it.getStringExtra("lokasi_barang_baru")

            if (namaBarang != null && lokasiBarang != null) {
                // Untuk gambar, kita akan gunakan placeholder dulu.
                // Nanti kita akan ganti dengan URI gambar dari Firebase Storage.
                val newItem = Barang(R.drawable.ic_launcher_background, namaBarang, lokasiBarang, false)
                allListVertical.add(0, newItem)
                // Secara default, tampilkan barang yang belum diklaim
                filterAndShowVerticalList(false)
            }
        }
    }

    private fun getListBarangHorizontal(): ArrayList<Barang> {
        val listBarang = ArrayList<Barang>()
        listBarang.add(Barang(R.drawable.tumble, "Tempat Minum", ""))
        listBarang.add(Barang(R.drawable.tws, "TWS", ""))
        return listBarang
    }

    private fun getInitialListBarangVertical(): ArrayList<Barang> {
        val listBarang = ArrayList<Barang>()
        listBarang.add(Barang(R.drawable.kunci_motor, "Kunci Motor", "Kampus 1 Lantai 2", false))
        listBarang.add(Barang(R.drawable.laptop_charger, "Charger Laptop", "Perpustakaan", true))
        listBarang.add(Barang(R.drawable.tumble, "Tempat Minum Hijau", "Kantin", true))
        return listBarang
    }

    private fun setupInitialView() {
        rvBarangHariIni.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        val barangHorizontalAdapter = BarangHorizontalAdapter(listHorizontal)
        rvBarangHariIni.adapter = barangHorizontalAdapter

        rvBarangTemuan.layoutManager = LinearLayoutManager(this)
        barangVerticalAdapter = BarangVerticalAdapter(ArrayList()) 
        rvBarangTemuan.adapter = barangVerticalAdapter

        // Secara default, tampilkan barang yang belum diklaim
        filterAndShowVerticalList(false)
    }

    private fun setupButtonListeners() {
        val btnBelumDiklaim: Button = findViewById(R.id.btn_belum_diklaim)
        val btnSudahDiklaim: Button = findViewById(R.id.btn_sudah_diklaim)

        btnBelumDiklaim.setOnClickListener {
            filterAndShowVerticalList(false)
        }

        btnSudahDiklaim.setOnClickListener {
            filterAndShowVerticalList(true)
        }
    }

    private fun filterAndShowVerticalList(isClaimed: Boolean) {
        val filteredList = allListVertical.filter { it.isClaimed == isClaimed } as ArrayList<Barang>
        barangVerticalAdapter.updateData(filteredList)
    }
}