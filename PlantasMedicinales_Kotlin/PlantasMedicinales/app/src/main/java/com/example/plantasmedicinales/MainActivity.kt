package com.example.plantasmedicinales

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.chip.Chip
import com.google.firebase.firestore.FirebaseFirestore
import com.example.plantasmedicinales.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: PlantaAdapter
    private val db = FirebaseFirestore.getInstance()
    private var todasLasPlantas = listOf<Planta>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        configurarRecyclerView()
        cargarPlantasDesdeFirebase()
        configurarBuscador()
        configurarCategorias()
        configurarNavegacion()
    }

    private fun configurarRecyclerView() {
        adapter = PlantaAdapter(emptyList()) { planta ->
            // Al hacer clic → abrir DetalleActivity
            val intent = Intent(this, DetalleActivity::class.java)
            intent.putExtra("planta_id", planta.id)
            startActivity(intent)
        }
        binding.recyclerPlantas.layoutManager = LinearLayoutManager(this)
        binding.recyclerPlantas.adapter = adapter
    }

    private fun cargarPlantasDesdeFirebase() {
        db.collection("plantas")
            .get()
            .addOnSuccessListener { result ->
                todasLasPlantas = result.documents.mapNotNull { doc ->
                    doc.toObject(Planta::class.java)?.copy(id = doc.id)
                }
                adapter.actualizarLista(todasLasPlantas)
            }
            .addOnFailureListener {
                // Mostrar error si falla
            }
    }

    private fun configurarBuscador() {
        binding.etBuscar.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val query = s.toString().lowercase()
                val filtradas = if (query.isEmpty()) {
                    todasLasPlantas
                } else {
                    todasLasPlantas.filter {
                        it.nombreComun.lowercase().contains(query) ||
                        it.nombreCientifico.lowercase().contains(query) ||
                        it.beneficios.any { b -> b.lowercase().contains(query) } ||
                        it.categoria.lowercase().contains(query)
                    }
                }
                adapter.actualizarLista(filtradas)
                // Actualizar label de resultados
                binding.tvResultados.text = if (query.isEmpty())
                    "Plantas Populares"
                else
                    "${filtradas.size} resultados para \"$query\""
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    private fun configurarCategorias() {
        val categorias = listOf("Todas", "Digestivo", "Relajante", "Inmune", "Antiinflamatorio")
        val emojis = listOf("🌼", "🍃", "😴", "🛡️", "🔥")

        categorias.forEachIndexed { index, categoria ->
            val chip = Chip(this)
            chip.text = "${emojis[index]} $categoria"
            chip.isCheckable = true
            chip.isChecked = index == 0

            chip.setOnClickListener {
                // Filtrar por categoría
                val filtradas = if (categoria == "Todas") {
                    todasLasPlantas
                } else {
                    todasLasPlantas.filter {
                        it.categoria.equals(categoria, ignoreCase = true)
                    }
                }
                adapter.actualizarLista(filtradas)
            }
            binding.chipGroupCategorias.addView(chip)
        }
    }

    private fun configurarNavegacion() {
        // Botón Favoritos en header
        binding.btnFavoritos.setOnClickListener {
            startActivity(Intent(this, FavoritosActivity::class.java))
        }

        // Bottom Navigation
        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true
                R.id.nav_buscar -> {
                    startActivity(Intent(this, BuscarActivity::class.java))
                    true
                }
                R.id.nav_favoritos -> {
                    startActivity(Intent(this, FavoritosActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }
}
