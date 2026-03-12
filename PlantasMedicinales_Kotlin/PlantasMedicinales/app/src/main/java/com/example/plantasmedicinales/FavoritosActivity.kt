package com.example.plantasmedicinales

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.firestore.FirebaseFirestore
import com.example.plantasmedicinales.databinding.ActivityFavoritosBinding

class FavoritosActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFavoritosBinding
    private lateinit var adapter: PlantaAdapter
    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFavoritosBinding.inflate(layoutInflater)
        setContentView(binding.root)

        configurarRecyclerView()
        cargarFavoritos()

        binding.btnAtras.setOnClickListener { finish() }
    }

    override fun onResume() {
        super.onResume()
        cargarFavoritos() // Recargar al regresar
    }

    private fun configurarRecyclerView() {
        adapter = PlantaAdapter(emptyList()) { planta ->
            val intent = Intent(this, DetalleActivity::class.java)
            intent.putExtra("planta_id", planta.id)
            startActivity(intent)
        }
        binding.recyclerFavoritos.layoutManager = LinearLayoutManager(this)
        binding.recyclerFavoritos.adapter = adapter
    }

    private fun cargarFavoritos() {
        db.collection("plantas")
            .whereEqualTo("esFavorita", true)
            .get()
            .addOnSuccessListener { result ->
                val favoritas = result.documents.mapNotNull { doc ->
                    doc.toObject(Planta::class.java)?.copy(id = doc.id)
                }
                adapter.actualizarLista(favoritas)

                // Mostrar estado vacío si no hay favoritos
                binding.layoutVacio.visibility =
                    if (favoritas.isEmpty()) View.VISIBLE else View.GONE
                binding.recyclerFavoritos.visibility =
                    if (favoritas.isEmpty()) View.GONE else View.VISIBLE
            }
    }
}
