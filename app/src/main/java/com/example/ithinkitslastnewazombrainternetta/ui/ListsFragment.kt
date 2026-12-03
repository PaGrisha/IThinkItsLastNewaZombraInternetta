package com.example.ithinkitslastnewazombrainternetta.ui

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.ithinkitslastnewazombrainternetta.data.model.remote.RetrofitClient
import com.example.ithinkitslastnewazombrainternetta.databinding.FragmentListsBinding
import kotlinx.coroutines.launch

class ListsFragment : Fragment() {
    private var _binding: FragmentListsBinding? = null
    private val binding get() = _binding!!
    private var customAdapter: MyLovelyAdapter? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentListsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(
            view, savedInstanceState
        )
//        recyclerView.layoutManager = GridLayoutManager(view.context, 2)
        customAdapter = MyLovelyAdapter(emptyList()) { itemName ->
            Log.d(
                "RecyclerClick", "Clicked: $itemName"
            )
        }
        binding.recuclerView.adapter = customAdapter
        val pressedButton = arguments?.getInt("pressed_button", -1)
        if (pressedButton == 1) {
            loadZombrs()
        } else if (pressedButton == 2) {
            loadPlants()
        } else {
            binding.errorText?.visibility = View.VISIBLE
            binding.errorText?.text = "Ошибка загрузки!"
        }


    }

    private fun loadPlants() {
        lifecycleScope.launch {
            try {
                val plants = RetrofitClient.apiService.getPlants()
                updateAdapter(plants)
            } catch (exception: Exception) {
                showError("список растений", exception)
            }
        }
    }

    private fun loadZombrs() {
        lifecycleScope.launch {
            try {
                val zombrs = RetrofitClient.apiService.getZombies()
                updateAdapter(zombrs)
            } catch (exception: Exception) {
                showError("список зомби", exception)
            }
        }
    }

    private fun updateAdapter(names: List<String>) {
        customAdapter = MyLovelyAdapter(names) { itemName ->
            Log.d("RecyclerClick", "Clicked: $itemName")
        }
        binding.recuclerView.adapter = customAdapter
    }

    companion object {
        private const val TAG = "PvzNetwork"
    }

    private fun showError(requestName: String, exception: Exception) {
        Log.e(
            TAG, "Ошибка: $requestName", exception
        )
    }

}




