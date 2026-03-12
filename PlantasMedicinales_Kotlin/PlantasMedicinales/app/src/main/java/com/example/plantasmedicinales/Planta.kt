package com.example.plantasmedicinales

data class Planta(
    val id: String = "",
    val nombreComun: String = "",
    val nombreCientifico: String = "",
    val categoria: String = "",
    val descripcion: String = "",
    val beneficios: List<String> = emptyList(),
    val formaDeUso: String = "",
    val contraindicaciones: String = "",
    val imagenUrl: String = "",
    val esFavorita: Boolean = false
)
