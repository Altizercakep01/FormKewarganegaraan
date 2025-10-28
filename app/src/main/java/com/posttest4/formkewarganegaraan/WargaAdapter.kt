package com.posttest4.formkewarganegaraan

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class WargaAdapter(private var wargaList: List<Warga>) :
    RecyclerView.Adapter<WargaAdapter.WargaViewHolder>() {

    class WargaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvHeader: TextView = itemView.findViewById(R.id.tvItemHeader)
        val tvNIK: TextView = itemView.findViewById(R.id.tvItemNIK)
        val tvAlamat: TextView = itemView.findViewById(R.id.tvItemAlamat)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WargaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_warga, parent, false)
        return WargaViewHolder(view)
    }

    override fun onBindViewHolder(holder: WargaViewHolder, position: Int) {
        val warga = wargaList[position]

        val nomorUrut = position + 1

        val headerText = "$nomorUrut. ${warga.namaLengkap} (${warga.jenisKelamin}) - ${warga.statusPernikahan}"
        holder.tvHeader.text = headerText

        holder.tvNIK.text = "NIK: ${warga.nik}"

        val alamatText = "Alamat: RT ${warga.rt}/RW ${warga.rw}, ${warga.jalan}, ${warga.desa}, ${warga.kecamatan}, ${warga.kabupaten}"
        holder.tvAlamat.text = alamatText
    }

    override fun getItemCount(): Int = wargaList.size

    fun setData(newWargaList: List<Warga>) {
        wargaList = newWargaList
        notifyDataSetChanged()
    }
}