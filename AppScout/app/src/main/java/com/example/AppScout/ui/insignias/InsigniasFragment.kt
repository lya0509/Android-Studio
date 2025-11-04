package com.example.AppScout.ui.insignias

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.AppScout.databinding.FragmentInsigniasBinding

class InsigniasFragment : Fragment() {

    private var _binding: FragmentInsigniasBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val galleryViewModel =
            ViewModelProvider(this).get(InsigniasViewModel::class.java)

        _binding = FragmentInsigniasBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val textView: TextView = binding.textInsignias
        galleryViewModel.text.observe(viewLifecycleOwner) {
            textView.text = it
        }
        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}