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
import android.widget.ProgressBar
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.AppScout.R
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import java.io.ByteArrayOutputStream

class FundadorFragment : Fragment() {

    // Progress bars y text views principales
    private lateinit var progressBarTotal: ProgressBar
    private lateinit var textViewProgresoTotal: TextView
    private lateinit var buttonFinalizar: Button
    
    // Progress bars de secciones básicas, opcionales y personales
    private lateinit var progressBarBasicas: ProgressBar
    private lateinit var textViewBasicas: TextView
    private lateinit var progressBarOpcionales: ProgressBar
    private lateinit var textViewOpcionales: TextView
    private lateinit var progressBarPersonales: ProgressBar
    private lateinit var textViewPersonales: TextView
    
    // SeekBars de vida de grupo
    private lateinit var seekBarCampamento: SeekBar
    private lateinit var textViewCampamento: TextView
    private lateinit var seekBarPeregrinaje: SeekBar
    private lateinit var textViewPeregrinaje: TextView
    private lateinit var seekBarProyectoServicio: SeekBar
    private lateinit var textViewProyectoServicio: TextView
    
    // SeekBar de noches
    private lateinit var seekBarNoches: SeekBar
    private lateinit var textViewNoches: TextView
    
    // CheckBoxes de especialidades
    private lateinit var checkBoxBronce: CheckBox
    private lateinit var checkBoxPlata: CheckBox
    
    // CheckBoxes de ciclos institucionales
    private lateinit var checkBoxDistrital: CheckBox
    private lateinit var checkBoxRegional: CheckBox
    private lateinit var checkBoxNacional: CheckBox
    
    // CheckBoxes de cursos y talleres
    private lateinit var checkBoxHorqueta: CheckBox
    
    // CheckBoxes de concursos
    private lateinit var checkBoxNivelBronce1: CheckBox
    private lateinit var checkBoxNivelBronce2: CheckBox
    
    // Layouts para clic
    private lateinit var basicasLayout: View
    private lateinit var opcionalesLayout: View

    private val allCheckBoxes = mutableListOf<CheckBox>()
    
    companion object {
        private const val PREFS_NAME = "FundadorProgress"
        private const val KEY_CHECKBOX_BRONCE = "checkbox_bronce"
        private const val KEY_CHECKBOX_PLATA = "checkbox_plata"
        private const val KEY_CHECKBOX_DISTRITAL = "checkbox_distrital"
        private const val KEY_CHECKBOX_REGIONAL = "checkbox_regional"
        private const val KEY_CHECKBOX_NACIONAL = "checkbox_nacional"
        private const val KEY_CHECKBOX_HORQUETA = "checkbox_horqueta"
        private const val KEY_CHECKBOX_NIVEL_BRONCE1 = "checkbox_nivel_bronce1"
        private const val KEY_CHECKBOX_NIVEL_BRONCE2 = "checkbox_nivel_bronce2"
        private const val KEY_SEEKBAR_CAMPAMENTO = "seekbar_campamento"
        private const val KEY_SEEKBAR_PEREGRINAJE = "seekbar_peregrinaje"
        private const val KEY_SEEKBAR_PROYECTO_SERVICIO = "seekbar_proyecto_servicio"
        private const val KEY_SEEKBAR_NOCHE = "seekbar_noche"
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fundador, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupViews(view)
        loadProgress()
        setupClickListeners(view)
        setupCheckBoxes(view)
        setupSeekBars(view)
        updateTotalProgress()
    }

    private fun setupViews(view: View) {
        // Progress bars principales
        progressBarTotal = view.findViewById(R.id.progressBarTotal)
        textViewProgresoTotal = view.findViewById(R.id.textViewProgresoTotal)
        buttonFinalizar = view.findViewById(R.id.buttonFinalizar)
        
        // Progress bars de secciones
        progressBarBasicas = view.findViewById(R.id.progressBarBasicas)
        textViewBasicas = view.findViewById(R.id.textViewBasicas)
        progressBarOpcionales = view.findViewById(R.id.progressBarOpcionales)
        textViewOpcionales = view.findViewById(R.id.textViewOpcionales)
        progressBarPersonales = view.findViewById(R.id.progressBarPersonales)
        textViewPersonales = view.findViewById(R.id.textViewPersonales)
        
        // SeekBars de vida de grupo
        seekBarCampamento = view.findViewById(R.id.seekBarCampamento)
        textViewCampamento = view.findViewById(R.id.textViewCampamento)
        seekBarPeregrinaje = view.findViewById(R.id.seekBarPeregrinaje)
        textViewPeregrinaje = view.findViewById(R.id.textViewPeregrinaje)
        seekBarProyectoServicio = view.findViewById(R.id.seekBarProyectoServicio)
        textViewProyectoServicio = view.findViewById(R.id.textViewProyectoServicio)
        
        // SeekBar de noches
        seekBarNoches = view.findViewById(R.id.seekBarNoches)
        textViewNoches = view.findViewById(R.id.textViewNoches)
        
        // CheckBoxes de especialidades
        checkBoxBronce = view.findViewById(R.id.checkBoxBronce)
        checkBoxPlata = view.findViewById(R.id.checkBoxPlata)
        
        // CheckBoxes de ciclos institucionales
        checkBoxDistrital = view.findViewById(R.id.checkBoxDistrital)
        checkBoxRegional = view.findViewById(R.id.checkBoxRegional)
        checkBoxNacional = view.findViewById(R.id.checkBoxNacional)
        
        // CheckBoxes de cursos y talleres
        checkBoxHorqueta = view.findViewById(R.id.checkBoxHorqueta)
        
        // CheckBoxes de concursos
        checkBoxNivelBronce1 = view.findViewById(R.id.checkBoxNivelBronce1)
        checkBoxNivelBronce2 = view.findViewById(R.id.checkBoxNivelBronce2)

        // Layouts para clic
        basicasLayout = view.findViewById(R.id.basicasLayout)
        opcionalesLayout = view.findViewById(R.id.opcionalesLayout)
    }

    private fun setupClickListeners(view: View) {
        
        // Click listener para el botón finalizar
        buttonFinalizar.setOnClickListener {
            // Aquí puedes agregar la lógica para finalizar el plan
            // Por ejemplo, mostrar un diálogo de confirmación
        }

        val buttonEnviar: Button = view.findViewById(R.id.buttonEnviar)
        val scrollView = view.findViewById<android.widget.ScrollView>(R.id.scrollView)
        buttonEnviar.setOnClickListener {
            Toast.makeText(requireContext(), "Botón Enviar presionado", Toast.LENGTH_SHORT).show()

            // Captura larga del ScrollView completo
            val contentView = scrollView.getChildAt(0)
            val bitmap = Bitmap.createBitmap(contentView.width, contentView.height, Bitmap.Config.ARGB_8888)
            val canvas = Canvas(bitmap)
            contentView.draw(canvas)

            // Convertir a PNG
            val baos = ByteArrayOutputStream()
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, baos)
            val data = baos.toByteArray()

            // Obtener UID y timestamp
            val uid = FirebaseAuth.getInstance().currentUser?.uid ?: "unknown"
            val timestamp = System.currentTimeMillis()
            val insignia = "fundador"
            val imagePath = "images/$uid/fundador/$timestamp.png"
            // Subir a Firebase Storage
            val storageRef = FirebaseStorage.getInstance().reference.child(imagePath)
            val uploadTask = storageRef.putBytes(data)
            uploadTask.addOnSuccessListener {
                storageRef.downloadUrl.addOnSuccessListener { uri ->
                    // Guardar URL en subcolección captura/fundador del usuario
                    val db = FirebaseFirestore.getInstance()
                    val imageData = hashMapOf(
                        "imageUrl" to uri.toString(),
                        "timestamp" to timestamp
                    )
                    db.collection("scouts").document(uid)
                        .collection("captura").document("fundador")
                        .set(imageData)
                }
            }
            uploadTask.addOnFailureListener {
                Toast.makeText(requireContext(), "Error al subir la imagen", Toast.LENGTH_SHORT).show()
            }
        }

        basicasLayout.setOnClickListener {
            findNavController().navigate(R.id.nav_Centro_de_actividades)
        }
        opcionalesLayout.setOnClickListener {
            findNavController().navigate(R.id.nav_Centro_de_actividades)
        }
    }

    private fun setupSeekBars(view: View) {
        // SeekBar Campamento
        seekBarCampamento.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                textViewCampamento.text = "$progress de 2"
                if (fromUser) {
                    saveProgress()
                }
                updateTotalProgress()
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        // SeekBar Peregrinaje
        seekBarPeregrinaje.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                textViewPeregrinaje.text = "$progress de 2"
                if (fromUser) {
                    saveProgress()
                }
                updateTotalProgress()
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        // SeekBar Proyecto de Servicio
        seekBarProyectoServicio.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                textViewProyectoServicio.text = "$progress de 1"
                if (fromUser) {
                    saveProgress()
                }
                updateTotalProgress()
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        // SeekBar Noches
        seekBarNoches.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                textViewNoches.text = "$progress de 12"
                if (fromUser) {
                    saveProgress()
                }
                updateTotalProgress()
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })
    }

    private fun setupCheckBoxes(view: View) {
        // Agregar todos los checkboxes a la lista
        allCheckBoxes.addAll(listOf(
            checkBoxBronce, checkBoxPlata,
            checkBoxDistrital, checkBoxRegional, checkBoxNacional,
            checkBoxHorqueta, checkBoxNivelBronce1, checkBoxNivelBronce2
        ))
        
        // Configurar listener para cada checkbox
        allCheckBoxes.forEach { checkBox ->
            checkBox.setOnCheckedChangeListener { _, isChecked ->
                if (isChecked) {
                    checkBox.setTextColor(ContextCompat.getColor(requireContext(), android.R.color.holo_green_dark))
                } else {
                    checkBox.setTextColor(ContextCompat.getColor(requireContext(), android.R.color.darker_gray))
                }
                saveProgress()
                updateTotalProgress()
            }
        }
    }
    
    private fun saveProgress() {
        val sharedPref = requireActivity().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val editor = sharedPref.edit()
        
        // Guardar estado de checkboxes
        editor.putBoolean(KEY_CHECKBOX_BRONCE, checkBoxBronce.isChecked)
        editor.putBoolean(KEY_CHECKBOX_PLATA, checkBoxPlata.isChecked)
        editor.putBoolean(KEY_CHECKBOX_DISTRITAL, checkBoxDistrital.isChecked)
        editor.putBoolean(KEY_CHECKBOX_REGIONAL, checkBoxRegional.isChecked)
        editor.putBoolean(KEY_CHECKBOX_NACIONAL, checkBoxNacional.isChecked)
        editor.putBoolean(KEY_CHECKBOX_HORQUETA, checkBoxHorqueta.isChecked)
        editor.putBoolean(KEY_CHECKBOX_NIVEL_BRONCE1, checkBoxNivelBronce1.isChecked)
        editor.putBoolean(KEY_CHECKBOX_NIVEL_BRONCE2, checkBoxNivelBronce2.isChecked)
        
        // Guardar progreso de seekbars
        editor.putInt(KEY_SEEKBAR_CAMPAMENTO, seekBarCampamento.progress)
        editor.putInt(KEY_SEEKBAR_PEREGRINAJE, seekBarPeregrinaje.progress)
        editor.putInt(KEY_SEEKBAR_PROYECTO_SERVICIO, seekBarProyectoServicio.progress)
        editor.putInt(KEY_SEEKBAR_NOCHE, seekBarNoches.progress)
        
        editor.apply()
    }
    
    private fun loadProgress() {
        val sharedPref = requireActivity().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        
        // Cargar estado de checkboxes
        checkBoxBronce.isChecked = sharedPref.getBoolean(KEY_CHECKBOX_BRONCE, false)
        checkBoxPlata.isChecked = sharedPref.getBoolean(KEY_CHECKBOX_PLATA, false)
        checkBoxDistrital.isChecked = sharedPref.getBoolean(KEY_CHECKBOX_DISTRITAL, false)
        checkBoxRegional.isChecked = sharedPref.getBoolean(KEY_CHECKBOX_REGIONAL, false)
        checkBoxNacional.isChecked = sharedPref.getBoolean(KEY_CHECKBOX_NACIONAL, false)
        checkBoxHorqueta.isChecked = sharedPref.getBoolean(KEY_CHECKBOX_HORQUETA, false)
        checkBoxNivelBronce1.isChecked = sharedPref.getBoolean(KEY_CHECKBOX_NIVEL_BRONCE1, false)
        checkBoxNivelBronce2.isChecked = sharedPref.getBoolean(KEY_CHECKBOX_NIVEL_BRONCE2, false)
        
        // Aplicar colores a checkboxes
        allCheckBoxes.forEach { checkBox ->
            if (checkBox.isChecked) {
                checkBox.setTextColor(ContextCompat.getColor(requireContext(), android.R.color.holo_green_dark))
            } else {
                checkBox.setTextColor(ContextCompat.getColor(requireContext(), android.R.color.darker_gray))
            }
        }
        
        // Cargar progreso de seekbars
        val campamentoProgress = sharedPref.getInt(KEY_SEEKBAR_CAMPAMENTO, 0)
        val peregrinajeProgress = sharedPref.getInt(KEY_SEEKBAR_PEREGRINAJE, 0)
        val proyectoServicioProgress = sharedPref.getInt(KEY_SEEKBAR_PROYECTO_SERVICIO, 0)
        val nochesProgress = sharedPref.getInt(KEY_SEEKBAR_NOCHE, 0)
        
        seekBarCampamento.progress = campamentoProgress
        seekBarPeregrinaje.progress = peregrinajeProgress
        seekBarProyectoServicio.progress = proyectoServicioProgress
        seekBarNoches.progress = nochesProgress
        
        textViewCampamento.text = "$campamentoProgress de 2"
        textViewPeregrinaje.text = "$peregrinajeProgress de 2"
        textViewProyectoServicio.text = "$proyectoServicioProgress de 1"
        textViewNoches.text = "$nochesProgress de 12"
    }

    private fun updateTotalProgress() {
        // Contar checkboxes marcados
        val checkedCheckBoxes = allCheckBoxes.count { it.isChecked }
        
        // Obtener valores de los SeekBars
        val campamentoProgress = seekBarCampamento.progress
        val peregrinajeProgress = seekBarPeregrinaje.progress
        val proyectoServicioProgress = seekBarProyectoServicio.progress
        val nochesProgress = seekBarNoches.progress
        
        // Calcular progreso de secciones básicas, opcionales y personales
        val basicasCompleted = checkedCheckBoxes + 
                             (if (campamentoProgress > 0) 1 else 0) + 
                             (if (peregrinajeProgress > 0) 1 else 0) + 
                             (if (proyectoServicioProgress > 0) 1 else 0)
        
        val opcionalesCompleted = (if (nochesProgress > 0) 1 else 0)
        val personalesCompleted = 0 // Se puede ajustar según la lógica específica
        
        // Actualizar progress bars de secciones
        progressBarBasicas.progress = basicasCompleted
        textViewBasicas.text = "$basicasCompleted de 6"
        
        progressBarOpcionales.progress = opcionalesCompleted
        textViewOpcionales.text = "$opcionalesCompleted de 9"
        
        progressBarPersonales.progress = personalesCompleted
        textViewPersonales.text = "$personalesCompleted de 3"
        
        // Calcular progreso total
        val totalItems = allCheckBoxes.size + 4 // 4 SeekBars
        val completedItems = checkedCheckBoxes + 
                           (if (campamentoProgress > 0) 1 else 0) + 
                           (if (peregrinajeProgress > 0) 1 else 0) + 
                           (if (proyectoServicioProgress > 0) 1 else 0) + 
                           (if (nochesProgress > 0) 1 else 0)
        
        val progressPercentage = if (totalItems > 0) {
            (completedItems * 100) / totalItems
        } else {
            0
        }
        
        // Actualizar progress bar total
        progressBarTotal.progress = progressPercentage
        textViewProgresoTotal.text = "$progressPercentage% completado"
        
        // Habilitar botón finalizar si hay progreso
        buttonFinalizar.isEnabled = completedItems > 0
    }
}
