package com.example.tareal1m5

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tareal1m5.databinding.FragmentFirstBinding

class FirstFragment : Fragment() {

    private val dataList: MutableList<String?> = ArrayList<String?>()
    val adapterFirs = WordAdapter(setData(), object : WordClickedListener {
        override fun onWordClicked(textWord: String?, index: Int?) {
            val secondFragment = SecondFragment()
            val bundle = Bundle()
            bundle.putString("word", textWord)
            bundle.putInt("index", index!!)
            secondFragment.arguments = bundle

            parentFragmentManager.beginTransaction()
                .replace(R.id.nav_host_fragment_content_main, secondFragment)
                .addToBackStack(null)
                .commit()
        }
    })
    private var _binding: FragmentFirstBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {

        _binding = FragmentFirstBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.fab.setOnClickListener { addNewWord() }

        binding.recycler.adapter = adapterFirs

        // binding.recycler.setLayoutManager(LinearLayoutManager(getContext()))
        // binding.recycler.setHasFixedSize(true)
        // binding.recycler.smoothScrollToPosition(dataList.size)

        parentFragmentManager.setFragmentResultListener("updateWord", this)
        { _, result ->
            val newWord = result.getString("word")
            val index = result.getInt("index")

            if (index in dataList.indices && newWord != null) {
                dataList[index] = newWord
                adapterFirs.notifyItemChanged(index)
            }

        }

        parentFragmentManager.setFragmentResultListener("deleteWord", this)
        { _, result ->
            val index = result.getInt("index")

            if (index in dataList.indices) {
                dataList.removeAt(index)
                adapterFirs.notifyItemChanged(index)
            }

        }
    }

    fun addNewWord() {
        dataList.add("Palabra ${dataList.count()}")
        adapterFirs.notifyItemInserted(dataList.size - 1)
        binding.recycler.smoothScrollToPosition(dataList.size)
    }

    private fun setData(): MutableList<String?> {
        for (i in 0..98) {
            dataList.add("palabra ${i}")
        }
        return dataList
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}