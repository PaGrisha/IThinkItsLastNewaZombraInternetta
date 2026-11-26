package com.example.ithinkitslastnewazombrainternetta.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.ithinkitslastnewazombrainternetta.R
import com.example.ithinkitslastnewazombrainternetta.databinding.FragmentStartBinding


class StartFragment : Fragment() {
    private var _binding: FragmentStartBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStartBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
//        super.onViewCreated(view, savedInstanceState)
        binding.button.setOnClickListener {
           // fragmentMan
            parentFragmentManager.beginTransaction()
                .add(R.id.fragment_container, ListsFragment())
                .addToBackStack(null)
                .commit()
        }
        binding.button2.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .add(R.id.fragment_container, ListsFragment())
                .addToBackStack(null)
                .commit()
        }
    }

}