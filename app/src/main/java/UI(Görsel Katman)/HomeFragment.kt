package com.example.hava_durumu_uygulamas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.example.hava_durumu_uygulamas.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {
    
    // ViewModel'ı activityViewModels olarak değiştiriyoruz ki her iki fragment aynı veriyi paylaşsın
    private val havaDurumuViewModel: HavaDurumuViewModel by activityViewModels {
        ViewModelFactory((requireActivity().application as HavaDurumuUygulamasi).repository)
    }
    
    private val aramaEkranıViewModel: AramaEkranıViewModel by viewModels {
        ViewModelFactory((requireActivity().application as HavaDurumuUygulamasi).repository)
    }

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Verileri izleyip arayüzü güncelliyoruz
        havaDurumuViewModel.havadurumuverisi.observe(viewLifecycleOwner) { havaDurumuYaniti ->
            binding.apply {
                tvSehirIsmi.text = havaDurumuYaniti.konum.isim
                tvDurumMetni.text = havaDurumuYaniti.guncel.durum.metin
                tvSicaklik.text = "${havaDurumuYaniti.guncel.sicaklikC.toInt()}°C"
                tvNem.text = "${havaDurumuYaniti.guncel.nem}%"
                tvRuzgar.text = "${havaDurumuYaniti.guncel.ruzgarHizi.toInt()} km/h"

                Glide.with(this@HomeFragment)
                    .load("https:${havaDurumuYaniti.guncel.durum.ikonUrl}")
                    .into(ivHavaDurumuIkon)
            }
        }

        // Eğer henüz veri yoksa varsayılan şehir getirilir
        if (havaDurumuViewModel.havadurumuverisi.value == null) {
            havaDurumuViewModel.havaDurumuAl("istanbul")
        }
        else{
            havaDurumuViewModel.havaDurumuAl("secilen_sehir")
        }

        // Buton tıklamaları
        binding.button.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_searchFragment)
        }
        binding.button2.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_cityListFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
