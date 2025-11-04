package com.example.AppScout.ui.planprogresivo

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import androidx.navigation.findNavController
import com.example.AppScout.R

class PlanProgresivoAdapter(
    private val items: List<PlanProgresivoItem>
) : RecyclerView.Adapter<PlanProgresivoAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nombre: TextView = view.findViewById(R.id.textViewTitulo)
        val porcentaje: TextView = view.findViewById(R.id.textViewPorcentaje)
        val imagen: ImageView = view.findViewById(R.id.imageViewInsignia)
        val progressBar: ProgressBar = view.findViewById(R.id.progressBar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_plan_progresivo, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.nombre.text = item.titulo
        holder.porcentaje.text = "${item.progreso}%"
        holder.imagen.setImageResource(item.imagenResId)
        holder.progressBar.progress = item.progreso

        // Listener para navegar directamente al fragmento específico
        holder.itemView.setOnClickListener {
            it.findNavController().navigate(item.navigationId)
        }
    }

    override fun getItemCount() = items.size
}