package com.example.hava_durumu_uygulamas

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.hava_durumu_uygulamas.databinding.CitylistRowBinding

class CityListAdapter(
    var sehirler: List<RoomModel>,
    private val onItemClick: (RoomModel) -> Unit,
    private val onItemLongClick: (RoomModel) -> Unit
) : RecyclerView.Adapter<CityListAdapter.CityListViewHolder>() {

    class CityListViewHolder(val binding: CitylistRowBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(p0: ViewGroup, p1: Int): CityListViewHolder {
        val binding = CitylistRowBinding.inflate(LayoutInflater.from(p0.context), p0, false)
        return CityListViewHolder(binding)
    }

    override fun onBindViewHolder(p0: CityListViewHolder, p1: Int) {
        val sehir = sehirler[p1]

        p0.binding.apply {
            tvSehirAdi.text = sehir.sehirIsmi
            tvDerece.text = "${sehir.sicaklik.toInt()}°C"

          root.setOnClickListener {
              onItemClick(sehir)
              Toast.makeText(p0.itemView.context, "Şehir seçildi: ${sehir.sehirIsmi}", Toast.LENGTH_LONG).show()
          }

            root.setOnLongClickListener {
                onItemLongClick(sehir)
                true
            }


        }
    }
    override fun getItemCount(): Int {
        return sehirler.size
    }

    fun sehirleriGuncelle(yeniSehirler: List<RoomModel>) {
        sehirler = yeniSehirler
        notifyDataSetChanged()
    }
}
