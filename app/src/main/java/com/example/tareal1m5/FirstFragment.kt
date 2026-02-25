package com.example.tareal1m5

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tareal1m5.databinding.FragmentFirstBinding

/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class FirstFragment : Fragment() {

private val dataList : MutableList<String?> = ArrayList<String?>()
    private var _binding: FragmentFirstBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {

        _binding = FragmentFirstBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // binding.buttonFirst.setOnClickListener { findNavController().navigate(R.id.action_FirstFragment_to_SecondFragment)
        // }
        binding.recycler.adapter = WordAdapter(setData())

       // binding.recycler.setLayoutManager(LinearLayoutManager(getContext()))
        binding.recycler.setHasFixedSize(true)

    }

    private fun setData(): MutableList<String?>{
        for (i in 0..98){
            dataList.add("palabra ${i}")
        }
        return dataList
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}