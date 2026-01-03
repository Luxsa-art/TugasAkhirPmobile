package com.example.tugasproyek244

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class BarangGridAdapter(private val listBarang: ArrayList<Barang>) : RecyclerView.Adapter<BarangGridAdapter.GridViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GridViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_barang_grid, parent, false)
        return GridViewHolder(view)
    }

    override fun onBindViewHolder(holder: GridViewHolder, position: Int) {
        val barang = listBarang[position]
        holder.imgGambar.setImageResource(barang.gambar)
        holder.tvNama.text = barang.nama
    }

    override fun getItemCount(): Int = listBarang.size

    class GridViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgGambar: ImageView = itemView.findViewById(R.id.iv_barang)
        val tvNama: TextView = itemView.findViewById(R.id.tv_nama_barang)
    }
}