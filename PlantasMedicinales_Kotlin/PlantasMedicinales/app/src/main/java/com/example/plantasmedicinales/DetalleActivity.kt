package com.example.plantasmedicinales

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.google.firebase.firestore.FirebaseFirestore
import com.example.plantasmedicinales.databinding.ActivityDetalleBinding

class DetalleActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetalleBinding
    private val db = FirebaseFirestore.getInstance()
    private var plantaActual: Planta? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetalleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val plantaId = intent.getStringExtra("planta_id") ?: return
        cargarDetallePlanta(plantaId)
        configurarBotones()
    }

    private fun cargarDetallePlanta(plantaId: String) {
        db.collection("plantas").document(plantaId)
            .get()
            .addOnSuccessListener { doc ->
                val planta = doc.toObject(Planta::class.java)?.copy(id = doc.id)
                planta?.let {
                    plantaActual = it
                    mostrarDatos(it)
                }
            }
    }

    private fun mostrarDatos(planta: Planta) {
        // Imagen hero
        Glide.with(this)
            .load(planta.imagenUrl)
            .centerCrop()
            .into(binding.imgHero)

        // Nombres
        binding.tvNombreComun.text = planta.nombreComun
        binding.tvNombreCientifico.text = planta.nombreCientifico
        binding.chipCategoria.text = "🌿 ${planta.categoria}"

        // Beneficios — agregar dinámicamente
        binding.layoutBeneficios.removeAllViews()
        planta.beneficios.forEach { beneficio ->
            val tv = android.widget.TextView(this)
            tv.text = "✅ $beneficio"
            tv.textSize = 14f
            tv.setPadding(0, 8, 0, 8)
            binding.layoutBeneficios.addView(tv)
        }

        // Descripción
        binding.tvDescripcion.text = planta.descripcion

        // Forma de uso
        binding.tvFormaDeUso.text = planta.formaDeUso

        // Contraindicaciones
        binding.tvContraindicaciones.text = planta.contraindicaciones

        // Ícono favorito
        actualizarIconoFavorito(planta.esFavorita)
    }

    private fun configurarBotones() {
        // Botón atrás
        binding.btnAtras.setOnClickListener { finish() }

        // Botón favorito (corazón)
        binding.btnFavorito.setOnClickListener {
            val planta = plantaActual ?: return@setOnClickListener
            val nuevoEstado = !planta.esFavorita

            // Actualizar en Firestore
            db.collection("plantas").document(planta.id)
                .update("esFavorita", nuevoEstado)
                .addOnSuccessListener {
                    plantaActual = planta.copy(esFavorita = nuevoEstado)
                    actualizarIconoFavorito(nuevoEstado)
                    val msg = if (nuevoEstado) "✅ Guardado en favoritos" else "Eliminado de favoritos"
                    Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
                }
        }

        // Botón guardar favoritos (bottom)
        binding.btnGuardarFavorito.setOnClickListener {
            binding.btnFavorito.performClick()
        }
    }

    private fun actualizarIconoFavorito(esFavorita: Boolean) {
        val icono = if (esFavorita)
            R.drawable.ic_favorite_filled
        else
            R.drawable.ic_favorite_border
        binding.btnFavorito.setImageResource(icono)
    }
}
