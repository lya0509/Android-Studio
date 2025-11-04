package com.example.AppScout

import android.content.Intent
import androidx.core.content.ContextCompat
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import com.google.android.material.navigation.NavigationView
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import androidx.drawerlayout.widget.DrawerLayout
import androidx.appcompat.app.AppCompatActivity
import com.example.AppScout.databinding.ActivityMainBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        android.util.Log.d("DEBUG", "MainActivity onCreate ejecutado")
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        window.statusBarColor = ContextCompat.getColor(this, R.color.tu_color)
        setSupportActionBar(binding.appBarMain.toolbar)

        val drawerLayout: DrawerLayout = binding.drawerLayout
        val navView: NavigationView = binding.navView
        val navController = findNavController(R.id.nav_host_fragment_content_main)
        appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.nav_home, R.id.nav_perfil, R.id.nav_insignias, R.id.nav_plan, R.id.nav_Centro_de_actividades, R.id.verReportesFragment, R.id.gestionarScoutsFragment
            ), drawerLayout
        )
        setupActionBarWithNavController(navController, appBarConfiguration)
        navView.setupWithNavController(navController)

        val headerView = navView.getHeaderView(0)
        val nombreTextView = headerView.findViewById<TextView>(R.id.textView)
        val correoTextView = headerView.findViewById<TextView>(R.id.textViewCorreo)

        val usuario = FirebaseAuth.getInstance().currentUser

        val db = FirebaseFirestore.getInstance()
        if (usuario != null) {
            val docRef = db.collection("user").document(usuario.uid)
            docRef.get().addOnSuccessListener { document ->
                val nombreBD = document.getString("nombre")
                val correoBD = document.getString("correo")
                val tipoUsuario = document.getString("tipo")
                android.widget.Toast.makeText(this, "UID: ${usuario.uid}\nNombre: $nombreBD\nCorreo: $correoBD\nExiste: ${document.exists()}", android.widget.Toast.LENGTH_LONG).show()
                // Mostrar datos aunque sean nulos, pero nunca "Sin datos"
                if (document.exists()) {
                    if (tipoUsuario == "B") {
                        nombreTextView.text = if (!nombreBD.isNullOrEmpty()) "Scouter $nombreBD" else "Scouter"
                        correoTextView.text = correoBD ?: ""
                        navView.menu.clear()
                        navView.inflateMenu(R.menu.activity_main_drawer_scouter)
                        navView.setNavigationItemSelectedListener { menuItem ->
                            when (menuItem.itemId) {
                                R.id.nav_reportes -> {
                                    android.util.Log.d("DEBUG", "Navegando a verReportesFragment")
                                    android.util.Log.d("DEBUG", "Usuario B: Navegando a verReportesFragment")
                                    val navController = findNavController(R.id.nav_host_fragment_content_main)
                                    navController.navigate(R.id.verReportesFragment)
                                    drawerLayout.closeDrawers()
                                    true
                                }
                                R.id.nav_gestionar_scouts -> {
                                    val navController = findNavController(R.id.nav_host_fragment_content_main)
                                    navController.navigate(R.id.gestionarScoutsFragment)
                                    drawerLayout.closeDrawers()
                                    true
                                }
                                else -> false
                            }
                        }
                    } else {
                        nombreTextView.text = nombreBD ?: ""
                        correoTextView.text = correoBD ?: ""
                        navView.menu.clear()
                        navView.inflateMenu(R.menu.activity_main_drawer)
                        // Elimina el listener personalizado para usuario A
                        navView.setupWithNavController(navController)
                    }
                } else {
                    nombreTextView.text = "No existe usuario"
                    correoTextView.text = "No existe usuario"
                }
            }.addOnFailureListener {
                android.widget.Toast.makeText(this, "No se encontró el usuario en Firestore", android.widget.Toast.LENGTH_LONG).show()
                nombreTextView.text = "No existe usuario"
                correoTextView.text = "No existe usuario"
            }
        } else {
            nombreTextView.text = ""
            correoTextView.text = ""
        }

        navView.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_reportes -> {
                    android.util.Log.d("DEBUG", "Navegando a verReportesFragment")
                    val navController = findNavController(R.id.nav_host_fragment_content_main)
                    navController.navigate(R.id.verReportesFragment)
                    drawerLayout.closeDrawers()
                    true
                }
                R.id.nav_gestionar_scouts -> {
                    val navController = findNavController(R.id.nav_host_fragment_content_main)
                    navController.navigate(R.id.gestionarScoutsFragment)
                    drawerLayout.closeDrawers()
                    true
                }
                // Funcion de cerrar session
                R.id.action_logout -> {
                    FirebaseAuth.getInstance().signOut()
                    val prefs = getSharedPreferences("sharedpreferences", MODE_PRIVATE)
                    prefs.edit().clear().apply()
                    val intent = Intent(this, MainActivity1::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    true
                }
                else -> false
            }
        }
    }

    private fun guardarUsuarioEnFirestore(
        uid: String,
        nombre: String,
        correo: String,
        tipo: String,
        edad: Int
    ) {
        val db = FirebaseFirestore.getInstance()
        val datosUsuario = hashMapOf(
            "uid" to uid,
            "nombre" to nombre,
            "correo" to correo,
            "tipo" to tipo,
            "edad" to edad
        )
        db.collection("user").document(uid).set(datosUsuario, SetOptions.merge())
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_logout -> {
                FirebaseAuth.getInstance().signOut()
                // Limpiar preferencias compartidas al cerrar sesión
                val prefs = getSharedPreferences("sharedpreferences", MODE_PRIVATE)
                prefs.edit().clear().apply()
                val intent = Intent(this, MainActivity1::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.nav_host_fragment_content_main)
        return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
    }
}