package com.example.hava_durumu_uygulamas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.hava_durumu_uygulamas.databinding.FragmentCityListBinding

class CityListFragment : Fragment() {

    private lateinit var adapter: CityListAdapter
    
    // Shared ViewModel kullanımı için activityViewModels kullanıyoruz
    private val havaDurumuViewModel: HavaDurumuViewModel by activityViewModels {
        ViewModelFactory((requireActivity().application as HavaDurumuUygulamasi).repository)
    }
    
    private val aramaEkranıViewModel: AramaEkranıViewModel by viewModels {
        ViewModelFactory((requireActivity().application as HavaDurumuUygulamasi).repository)
    }
    
    private var _binding: FragmentCityListBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCityListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = CityListAdapter(
            sehirler = emptyList(),
            onItemClick = { sehir ->
                // ViewModel ortak olduğu için burada yapılan güncelleme HomeFragment'ta da görülecek
                havaDurumuViewModel.havaDurumuAl(sehir.sehirIsmi)
                findNavController().navigate(R.id.action_cityListFragment_to_homeFragment)
            },
            onItemLongClick = { sehir ->
                havaDurumuViewModel.sehirSil(sehir)
            }
        )
        
        binding.rvKayitliSehirler.adapter = adapter
        binding.rvKayitliSehirler.layoutManager = LinearLayoutManager(requireContext())

        havaDurumuViewModel.kayitliSehirler.observe(viewLifecycleOwner) { sehirler ->
            adapter.sehirleriGuncelle(sehirler)
        }
        
        havaDurumuViewModel.kayitliSehirleriGetir()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
