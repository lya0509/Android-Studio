package com.example.AppScout

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.AppScout.adapter.ReporteScoutAdapter
import com.example.AppScout.model.ReporteScout
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage

class VerReportesFragment : Fragment() {
    private lateinit var recyclerReportes: RecyclerView
    private lateinit var adapter: ReporteScoutAdapter
    private val listaReportes = mutableListOf<ReporteScout>()
    private lateinit var mensajeVacio: TextView
    private val storage = FirebaseStorage.getInstance()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        android.util.Log.d("DEBUG", "VerReportesFragment onCreateView ejecutado")
        val view = inflater.inflate(R.layout.fragment_ver_reportes, container, false)
        recyclerReportes = view.findViewById(R.id.recyclerReportes)
        mensajeVacio = view.findViewById(R.id.textMensajeVacio)
        recyclerReportes.layoutManager = LinearLayoutManager(requireContext())
        adapter = ReporteScoutAdapter(requireContext(), listaReportes)
        recyclerReportes.adapter = adapter
        cargarReportes()
        return view
    }

    private fun cargarReportes() {
        android.util.Log.d("DEBUG", "cargarReportes ejecutado")
        val db = FirebaseFirestore.getInstance()
        db.collection("scouts").get().addOnSuccessListener { scouts ->
            android.util.Log.d("DEBUG", "Total scouts encontrados: ${scouts.size()}")
            for (scoutDoc in scouts) {
                android.util.Log.d("DEBUG", "Scout ID: ${scoutDoc.id}")
            }
            listaReportes.clear()
            if (scouts.isEmpty) {
                android.util.Log.d("DEBUG", "No hay scouts en la base de datos")
                mensajeVacio.text = "No hay scouts en la base de datos"
                mensajeVacio.visibility = View.VISIBLE
                recyclerReportes.visibility = View.GONE
                return@addOnSuccessListener
            }
            mensajeVacio.visibility = View.GONE
            recyclerReportes.visibility = View.VISIBLE
            var totalCapturas = 0
            var scoutsProcesados = 0
            for (scoutDoc in scouts) {
                val uid = scoutDoc.id
                val correo = scoutDoc.getString("correo") ?: ""
                val nombre = scoutDoc.getString("nombre") ?: ""
                db.collection("scouts").document(uid)
                    .collection("captura")
                    .get()
                    .addOnSuccessListener { capturas ->
                        android.util.Log.d("DEBUG", "Capturas para scout $uid: ${capturas.size()}")
                        if (!capturas.isEmpty) {
                            for (captura in capturas.documents) {
                                val insignia = captura.id
                                val imagenUrl = captura.getString("imageUrl") ?: ""
                                if (imagenUrl.isNotEmpty()) {
                                    totalCapturas++
                                    listaReportes.add(ReporteScout(uid = uid, nombre = nombre, correo = correo, insignia = insignia, imagenUrl = imagenUrl))
                                    if (imagenUrl.startsWith("gs://")) {
                                        // Si es una referencia de storage, obtener la URL de descarga
                                        try {
                                            val storageRef = storage.getReferenceFromUrl(imagenUrl)
                                            storageRef.downloadUrl.addOnSuccessListener { uri ->
                                                val urlDescarga = uri.toString()
                                                android.util.Log.d("DEBUG", "URL de descarga obtenida: $urlDescarga")
                                                // Aquí puedes usar urlDescarga para mostrar la imagen
                                            }.addOnFailureListener { e ->
                                                android.util.Log.e("DEBUG", "Error al obtener URL de descarga: ${e.message}")
                                            }
                                        } catch (e: IllegalArgumentException) {
                                            android.util.Log.e("DEBUG", "Bucket incorrecto: ${e.message}")
                                        }
                                    } else if (imagenUrl.startsWith("https://")) {
                                        // Si ya es una URL de descarga, úsala directamente
                                        android.util.Log.d("DEBUG", "URL de descarga directa: $imagenUrl")
                                        // Aquí puedes usar imagenUrl para mostrar la imagen
                                    } else {
                                        android.util.Log.e("DEBUG", "Formato de imagenUrl desconocido: $imagenUrl")
                                    }
                                }
                            }
                        }
                        scoutsProcesados++
                        if (scoutsProcesados == scouts.size()) {
                            if (totalCapturas == 0) {
                                mensajeVacio.text = "No hay reportes disponibles para los scouts. Revisa los datos en Firestore."
                                mensajeVacio.visibility = View.VISIBLE
                            } else {
                                mensajeVacio.visibility = View.GONE
                            }
                            adapter.notifyDataSetChanged()
                        }
                    }.addOnFailureListener { e ->
                        scoutsProcesados++
                        if (scoutsProcesados == scouts.size()) {
                            mensajeVacio.text = "Error al cargar capturas: ${e.message}"
                            mensajeVacio.visibility = View.VISIBLE
                            adapter.notifyDataSetChanged()
                        }
                    }
            }
        }.addOnFailureListener { e ->
            mensajeVacio.text = "Error al cargar scouts: ${e.message}"
            mensajeVacio.visibility = View.VISIBLE
            recyclerReportes.visibility = View.GONE
        }
    }
}