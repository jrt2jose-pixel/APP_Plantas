package com.example.plantasmedicinales

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.firestore.FirebaseFirestore
import com.example.plantasmedicinales.databinding.ActivityBuscarBinding

class BuscarActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBuscarBinding
    private lateinit var adapter: PlantaAdapter
    private val db = FirebaseFirestore.getInstance()
    private var todasLasPlantas = listOf<Planta>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBuscarBinding.inflate(layoutInflater)
        setContentView(binding.root)

        configurarRecyclerView()
        cargarPlantas()
        configurarBuscador()
        configurarBotones()
    }

    private fun configurarRecyclerView() {
        adapter = PlantaAdapter(emptyList()) { planta ->
            val intent = Intent(this, DetalleActivity::class.java)
            intent.putExtra("planta_id", planta.id)
            startActivity(intent)
        }
        binding.recyclerResultados.layoutManager = LinearLayoutManager(this)
        binding.recyclerResultados.adapter = adapter
    }

    private fun cargarPlantas() {
        db.collection("plantas").get()
            .addOnSuccessListener { result ->
                todasLasPlantas = result.documents.mapNotNull { doc ->
                    doc.toObject(Planta::class.java)?.copy(id = doc.id)
                }
            }
    }

    private fun configurarBuscador() {
        // Abrir teclado automáticamente
        binding.etBuscar.requestFocus()

        binding.etBuscar.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val query = s.toString().trim().lowercase()

                // Mostrar/ocultar botón limpiar
                binding.btnLimpiar.visibility =
                    if (query.isNotEmpty()) View.VISIBLE else View.GONE

                if (query.isEmpty()) {
                    mostrarEstadoVacio(false)
                    adapter.actualizarLista(emptyList())
                    binding.tvResultados.text = ""
                    return
                }

                val filtradas = todasLasPlantas.filter {
                    it.nombreComun.lowercase().contains(query) ||
                    it.nombreCientifico.lowercase().contains(query) ||
                    it.beneficios.any { b -> b.lowercase().contains(query) } ||
                    it.categoria.lowercase().contains(query)
                }

                if (filtradas.isEmpty()) {
                    mostrarEstadoVacio(true)
                    binding.tvResultados.text = ""
                } else {
                    mostrarEstadoVacio(false)
                    binding.tvResultados.text =
                        "${filtradas.size} resultados para \"$query\""
                    adapter.actualizarLista(filtradas)
                }
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    private fun mostrarEstadoVacio(mostrar: Boolean) {
        binding.layoutVacio.visibility = if (mostrar) View.VISIBLE else View.GONE
        binding.recyclerResultados.visibility = if (mostrar) View.GONE else View.VISIBLE
    }

    private fun configurarBotones() {
        // Botón atrás
        binding.btnAtras.setOnClickListener { finish() }

        // Botón limpiar búsqueda
        binding.btnLimpiar.setOnClickListener {
            binding.etBuscar.text?.clear()
            mostrarEstadoVacio(false)
        }

        // Chips de sugerencias
        val sugerencias = listOf("Digestión", "Sueño", "Energía", "Ansiedad")
        sugerencias.forEach { sugerencia ->
            val chip = com.google.android.material.chip.Chip(this)
            chip.text = sugerencia
            chip.isClickable = true
            chip.setOnClickListener {
                binding.etBuscar.setText(sugerencia)
            }
            binding.chipGroupSugerencias.addView(chip)
        }

        // Botón ver todas
        binding.btnVerTodas.setOnClickListener {
            finish() // Regresar a MainActivity
        }
    }
}
