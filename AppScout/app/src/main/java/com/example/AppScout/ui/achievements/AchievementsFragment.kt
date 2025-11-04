package com.example.AppScout.ui.achievements

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.AppScout.R

class AchievementsFragment : Fragment() {

    private lateinit var achievementsViewModel: AchievementsViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        achievementsViewModel =
            ViewModelProvider(this).get(AchievementsViewModel::class.java)
        val root = inflater.inflate(R.layout.fragment_achievements, container, false)
        
        // Initialize views and set up any click listeners here
        setupViews(root)
        
        return root
    }

    private fun setupViews(root: View) {
        // You can add click listeners or other view setup here
        // For example:
        // root.findViewById<LinearLayout>(R.id.achievement_item_1).setOnClickListener {
        //     // Handle achievement click
        // }
    }
} 