package com.example.plantasmedicinales

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.google.android.material.chip.Chip

class PlantaAdapter(
    private var plantas: List<Planta>,
    private val onClickPlanta: (Planta) -> Unit
) : RecyclerView.Adapter<PlantaAdapter.PlantaViewHolder>() {

    inner class PlantaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imagen: ImageView = itemView.findViewById(R.id.imgPlanta)
        val nombreComun: TextView = itemView.findViewById(R.id.tvNombreComun)
        val nombreCientifico: TextView = itemView.findViewById(R.id.tvNombreCientifico)
        val chipCategoria: Chip = itemView.findViewById(R.id.chipCategoria)
        val chipBeneficio: Chip = itemView.findViewById(R.id.chipBeneficio)
        val descripcion: TextView = itemView.findViewById(R.id.tvDescripcion)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlantaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_planta, parent, false)
        return PlantaViewHolder(view)
    }

    override fun onBindViewHolder(holder: PlantaViewHolder, position: Int) {
        val planta = plantas[position]

        holder.nombreComun.text = planta.nombreComun
        holder.nombreCientifico.text = planta.nombreCientifico
        holder.chipCategoria.text = planta.categoria
        holder.chipBeneficio.text = if (planta.beneficios.isNotEmpty()) planta.beneficios[0] else ""

        // Mostrar descripción solo en pantalla de búsqueda
        if (holder.descripcion.visibility == View.VISIBLE) {
            holder.descripcion.text = planta.descripcion
        }

        // Cargar imagen con Glide
        Glide.with(holder.itemView.context)
            .load(planta.imagenUrl)
            .placeholder(R.drawable.ic_planta_placeholder)
            .centerCrop()
            .into(holder.imagen)

        holder.itemView.setOnClickListener { onClickPlanta(planta) }
    }

    override fun getItemCount() = plantas.size

    // Actualizar lista (para búsqueda en tiempo real)
    fun actualizarLista(nuevasplantas: List<Planta>) {
        plantas = nuevasplantas
        notifyDataSetChanged()
    }
}
