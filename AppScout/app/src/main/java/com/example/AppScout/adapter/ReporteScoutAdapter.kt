package com.example.AppScout.adapter

import android.app.AlertDialog
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.AppScout.R
import com.example.AppScout.model.ReporteScout

class ReporteScoutAdapter(
    private val context: Context,
    private val reportes: List<ReporteScout>
) : RecyclerView.Adapter<ReporteScoutAdapter.ReporteViewHolder>() {

    inner class ReporteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageMiniatura: ImageView = itemView.findViewById(R.id.imageMiniatura)
        val textInsignia: TextView = itemView.findViewById(R.id.textNombreScout)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReporteViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_reporte, parent, false)
        return ReporteViewHolder(view)
    }

    override fun onBindViewHolder(holder: ReporteViewHolder, position: Int) {
        val reporte = reportes[position]
        holder.textInsignia.text = reporte.insignia
        val textCorreoScout: TextView = holder.itemView.findViewById(R.id.textCorreoScout)
        // Mostrar nombre de usuario y correo en líneas separadas
        val nombreUsuario = if (reporte.nombre.isNotEmpty()) reporte.nombre else "Usuario desconocido"
        val correoUsuario = if (reporte.correo.isNotEmpty()) reporte.correo else "Correo no disponible"
        textCorreoScout.text = "$nombreUsuario\n$correoUsuario"
        Glide.with(context)
            .load(reporte.imagenUrl)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .centerCrop()
            .into(holder.imageMiniatura)
        holder.imageMiniatura.setOnClickListener {
            val dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_imagen_completa, null)
            val imageCompleta = dialogView.findViewById<ImageView>(R.id.imageCompleta)
            Glide.with(context)
                .load(reporte.imagenUrl)
                .fitCenter()
                .into(imageCompleta)
            AlertDialog.Builder(context)
                .setView(dialogView)
                .setPositiveButton("CERRAR", null)
                .show()
        }
    }

    override fun getItemCount(): Int = reportes.size

    // Método para mostrar mensaje si la lista está vacía
    fun isEmpty(): Boolean = reportes.isEmpty()
}
