package com.example.tugasproyek244

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class BarangVerticalAdapter(private var listBarang: ArrayList<Barang>) : RecyclerView.Adapter<BarangVerticalAdapter.ListViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val view: View = LayoutInflater.from(parent.context).inflate(R.layout.item_barang_vertical, parent, false)
        return ListViewHolder(view)
    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val barang = listBarang[position]
        holder.imgGambar.setImageResource(barang.gambar)
        holder.tvNama.text = barang.nama
        holder.tvLokasi.text = barang.lokasi

        if (barang.isClaimed) {
            holder.ivClaimedCheck.visibility = View.VISIBLE
        } else {
            holder.ivClaimedCheck.visibility = View.GONE
        }
    }

    override fun getItemCount(): Int = listBarang.size

    fun updateData(newList: ArrayList<Barang>) {
        listBarang = newList
        notifyDataSetChanged()
    }

    class ListViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgGambar: ImageView = itemView.findViewById(R.id.iv_barang)
        val tvNama: TextView = itemView.findViewById(R.id.tv_nama_barang)
        val tvLokasi: TextView = itemView.findViewById(R.id.tv_lokasi)
        val ivClaimedCheck: ImageView = itemView.findViewById(R.id.iv_claimed_check)
    }
}