package com.example.tareal1m5

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.tareal1m5.databinding.FragmentSecondBinding

class SecondFragment : Fragment() {

    private var _binding: FragmentSecondBinding? = null

    private val binding get() = _binding!!

    private var position = -1
    private var word: String? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            word = it.getString("word")
            position = it.getInt("index")
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentSecondBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.textViewMessage.text = word
        binding.editTextWord.setText(word)

        binding.buttonUpdate.setOnClickListener {
            if (position > 0) {
                val newWord = binding.editTextWord.text.toString()
                val bundle = Bundle()
                bundle.putString("word", newWord)
                bundle.putInt("index", position)
                parentFragmentManager.setFragmentResult("updateWord", bundle)
                parentFragmentManager.popBackStack()
            }
        }

        binding.buttonDelete.setOnClickListener {
            if (position > 0) {
                val bundle = Bundle()
                bundle.putInt("index", position)
                parentFragmentManager.setFragmentResult("deleteWord", bundle)
                parentFragmentManager.popBackStack()
            }
        }

    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}


