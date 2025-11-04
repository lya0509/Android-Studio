package com.example.AppScout.ui.planprogresivo

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.example.AppScout.R
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import java.io.ByteArrayOutputStream

class PrecursorFragment : Fragment() {

    private lateinit var checkBox1: CheckBox
    private lateinit var checkBox2: CheckBox
    private lateinit var checkBox3: CheckBox
    private lateinit var checkBox4: CheckBox
    private lateinit var checkBox5: CheckBox
    private lateinit var checkBox6: CheckBox
    private lateinit var checkBox7: CheckBox
    private lateinit var checkBox8: CheckBox
    private lateinit var checkBox9: CheckBox
    private lateinit var seekBarNoches: SeekBar
    private lateinit var textViewNoches: TextView
    private lateinit var buttonFinalizar: Button
    private lateinit var textViewProgresoTotal: TextView
    private val allCheckBoxes = mutableListOf<CheckBox>()
    
    companion object {
        private const val PREFS_NAME = "PrecursorProgress"
        private const val KEY_CHECKBOX_1 = "checkbox_1"
        private const val KEY_CHECKBOX_2 = "checkbox_2"
        private const val KEY_CHECKBOX_3 = "checkbox_3"
        private const val KEY_CHECKBOX_4 = "checkbox_4"
        private const val KEY_CHECKBOX_5 = "checkbox_5"
        private const val KEY_CHECKBOX_6 = "checkbox_6"
        private const val KEY_CHECKBOX_7 = "checkbox_7"
        private const val KEY_CHECKBOX_8 = "checkbox_8"
        private const val KEY_CHECKBOX_9 = "checkbox_9"
        private const val KEY_SEEKBAR_NOCHE = "seekbar_noche"
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.precursor, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupViews(view)
        loadProgress()
        setupListeners()
        updateTotalProgress()
    }
    
    private fun setupViews(view: View) {
        // Inicializar views
        checkBox1 = view.findViewById(R.id.checkBox1)
        checkBox2 = view.findViewById(R.id.checkBox2)
        checkBox3 = view.findViewById(R.id.checkBox3)
        checkBox4 = view.findViewById(R.id.checkBox4)
        checkBox5 = view.findViewById(R.id.checkBox5)
        checkBox6 = view.findViewById(R.id.checkBox6)
        checkBox7 = view.findViewById(R.id.checkBox7)
        checkBox8 = view.findViewById(R.id.checkBox8)
        checkBox9 = view.findViewById(R.id.checkBox9)
        seekBarNoches = view.findViewById(R.id.seekBarNoches)
        textViewNoches = view.findViewById(R.id.textViewNoches)
        buttonFinalizar = view.findViewById(R.id.buttonFinalizar)
        textViewProgresoTotal = view.findViewById(R.id.textViewProgresoTotal)
        
        // Agregar checkboxes a la lista
        allCheckBoxes.clear()
        allCheckBoxes.addAll(listOf(
            checkBox1, checkBox2, checkBox3, checkBox4, checkBox5, checkBox6, checkBox7, checkBox8, checkBox9
        ))
    }
    
    private fun setupListeners() {
        // Listeners para checkboxes
        allCheckBoxes.forEachIndexed { index, checkBox ->
            checkBox.setOnCheckedChangeListener { _, isChecked ->
                if (isChecked) {
                    checkBox.setTextColor(ContextCompat.getColor(requireContext(), R.color.light_green))
                } else {
                    checkBox.setTextColor(ContextCompat.getColor(requireContext(), android.R.color.darker_gray))
                }
                saveProgress()
                updateTotalProgress()
            }
        }

        // Listener para SeekBar de noches
        seekBarNoches.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                textViewNoches.text = "$progress de 7"
                if (fromUser) {
                    saveProgress()
                }
                updateTotalProgress()
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })
        
        // Listener para botón finalizar
        buttonFinalizar.setOnClickListener {
            // Aquí puedes agregar la lógica para finalizar
        }

        // Listener para botón enviar
        val buttonEnviar: Button? = view?.findViewById(R.id.buttonEnviar)
        val scrollView = view?.findViewById<android.widget.ScrollView>(R.id.scrollView)
        buttonEnviar?.setOnClickListener {
            Toast.makeText(requireContext(), "Botón Enviar presionado", Toast.LENGTH_SHORT).show()
            if (scrollView != null) {
                val contentView = scrollView.getChildAt(0)
                val bitmap = Bitmap.createBitmap(contentView.width, contentView.height, Bitmap.Config.ARGB_8888)
                val canvas = Canvas(bitmap)
                contentView.draw(canvas)

                val baos = ByteArrayOutputStream()
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, baos)
                val data = baos.toByteArray()

                val uid = FirebaseAuth.getInstance().currentUser?.uid ?: "unknown"
                val timestamp = System.currentTimeMillis()
                val imagePath = "images/$uid/precursor/$timestamp.png"

                val storageRef = FirebaseStorage.getInstance().reference.child(imagePath)
                val uploadTask = storageRef.putBytes(data)
                uploadTask.addOnSuccessListener {
                    storageRef.downloadUrl.addOnSuccessListener { uri ->
                        val db = FirebaseFirestore.getInstance()
                        val imageData = hashMapOf(
                            "imageUrl" to uri.toString(),
                            "timestamp" to timestamp
                        )
                        db.collection("scouts").document(uid)
                            .collection("captura").document("precursor")
                            .set(imageData)
                    }
                }
                uploadTask.addOnFailureListener {
                    Toast.makeText(requireContext(), "Error al subir la imagen", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
    
    private fun saveProgress() {
        val sharedPref = requireActivity().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val editor = sharedPref.edit()
        
        // Guardar estado de checkboxes
        allCheckBoxes.forEachIndexed { index, checkBox ->
            val key = when (index) {
                0 -> KEY_CHECKBOX_1
                1 -> KEY_CHECKBOX_2
                2 -> KEY_CHECKBOX_3
                3 -> KEY_CHECKBOX_4
                4 -> KEY_CHECKBOX_5
                5 -> KEY_CHECKBOX_6
                6 -> KEY_CHECKBOX_7
                7 -> KEY_CHECKBOX_8
                8 -> KEY_CHECKBOX_9
                else -> "checkbox_$index"
            }
            editor.putBoolean(key, checkBox.isChecked)
        }
        
        // Guardar progreso del seekbar
        editor.putInt(KEY_SEEKBAR_NOCHE, seekBarNoches.progress)
        
        editor.apply()
    }
    
    private fun loadProgress() {
        val sharedPref = requireActivity().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        
        // Cargar estado de checkboxes
        allCheckBoxes.forEachIndexed { index, checkBox ->
            val key = when (index) {
                0 -> KEY_CHECKBOX_1
                1 -> KEY_CHECKBOX_2
                2 -> KEY_CHECKBOX_3
                3 -> KEY_CHECKBOX_4
                4 -> KEY_CHECKBOX_5
                5 -> KEY_CHECKBOX_6
                6 -> KEY_CHECKBOX_7
                7 -> KEY_CHECKBOX_8
                8 -> KEY_CHECKBOX_9
                else -> "checkbox_$index"
            }
            val isChecked = sharedPref.getBoolean(key, false)
            checkBox.isChecked = isChecked
            if (isChecked) {
                checkBox.setTextColor(ContextCompat.getColor(requireContext(), R.color.light_green))
            } else {
                checkBox.setTextColor(ContextCompat.getColor(requireContext(), android.R.color.darker_gray))
            }
        }
        
        // Cargar progreso del seekbar
        val seekBarProgress = sharedPref.getInt(KEY_SEEKBAR_NOCHE, 0)
        seekBarNoches.progress = seekBarProgress
        textViewNoches.text = "$seekBarProgress de 7"
    }

    private fun updateTotalProgress() {
        val checked = allCheckBoxes.count { it.isChecked }
        val noches = seekBarNoches.progress
        val total = allCheckBoxes.size + 1 // 9 checkboxes + 1 barra
        val completados = checked + if (noches > 0) 1 else 0
        val porcentaje = if (total > 0) (completados * 100) / total else 0
        textViewProgresoTotal.text = "$porcentaje% completado"
        buttonFinalizar.isEnabled = completados > 0
    }
}
