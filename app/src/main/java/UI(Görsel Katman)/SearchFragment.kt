package com.example.hava_durumu_uygulamas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.hava_durumu_uygulamas.databinding.FragmentSearchBinding

class SearchFragment : Fragment() {
    private lateinit var adapter: SearchAdapter
    private val aramaEkranıViewModel: AramaEkranıViewModel by viewModels {
        ViewModelFactory((requireActivity().application as HavaDurumuUygulamasi).repository)
    }
    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSearchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = SearchAdapter(emptyList()) { sehir ->
            aramaEkranıViewModel.sehirSecildi(sehir)
        }
        binding.rvSehirAramaSonuclari.adapter = adapter
        binding.rvSehirAramaSonuclari.layoutManager = LinearLayoutManager(requireContext())


        binding.searchView.setOnQueryTextListener(object :
            androidx.appcompat.widget.SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                query?.let {
                    aramaEkranıViewModel.sehirAra(it)
                }
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                return true
            }
        })

        //Verileri dinleyip güncelleme
        aramaEkranıViewModel.aramasonuclari.observe(viewLifecycleOwner) { sehirler ->
            adapter.sehirleriGuncelle(sehirler)
        }

        aramaEkranıViewModel.yukleniyor.observe(viewLifecycleOwner) { yukleniyor ->
            binding.progressBar.visibility = if (yukleniyor) View.VISIBLE else View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
