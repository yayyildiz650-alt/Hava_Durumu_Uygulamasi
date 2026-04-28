package com.example.hava_durumu_uygulamas

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.hava_durumu_uygulamas.databinding.SearchRowBinding

class SearchAdapter(
    private var sehirler: List<KonumModeli>,
    private val onItemClick: (KonumModeli) -> Unit,

) : RecyclerView.Adapter<SearchAdapter.SearchViewHolder>() {

    class SearchViewHolder(val binding: SearchRowBinding): RecyclerView.ViewHolder(binding.root)


    override fun onCreateViewHolder(p0: ViewGroup, p1: Int): SearchViewHolder {
        val view = LayoutInflater.from(p0.context).inflate(R.layout.search_row, p0, false)
        return SearchViewHolder(SearchRowBinding.bind(view))

    }

    override fun onBindViewHolder(p0: SearchViewHolder, p1: Int) {
        val sehir = sehirler[p1]
        p0.binding.tvSehirAdisonuc.text = sehir.isim
        p0.binding.tvUlkeAdiSonuc.text = sehir.ulke

        p0.binding.btnSehirEkle.setOnClickListener {
            onItemClick(sehir)
            //Şehir ekleme işlemi burada yapılır
             androidx.navigation.Navigation.findNavController(it).navigate(R.id.action_searchFragment_to_cityListFragment)
            Toast.makeText(p0.itemView.context, "Şehir eklendi: ${sehir.isim}", Toast.LENGTH_LONG).show()
        }

    }
    override fun getItemCount(): Int {
         return sehirler.size
    }

    fun sehirleriGuncelle(yeniSehirler: List<KonumModeli>) {
        sehirler = yeniSehirler
        notifyDataSetChanged()
    }
    }
