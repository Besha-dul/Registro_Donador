package com.utxicotepec.registrodonador

data class Donador(
    val nombre: String,
    val apellidos: String,
    val peso: Int,
    val fechaNacimiento: Long,
    val tipoDonacion: String,
    val antecedentes: String
)
