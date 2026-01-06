package com.example.praccorrutinas

import kotlinx.coroutines.*

fun main() = runBlocking {
    println("Iniciando la simulación de API...")

    // Llamada a la función suspendida y manejo del resultado
    val usuarios = obtenerUsuarios()
    mostrarUsuarios(usuarios)

    println("Simulación finalizada")
}

// Función suspendida que simula una llamada a una API
suspend fun obtenerUsuarios(): List<String> {
    println("Conectando a la API...")
    delay(1500) // Simula tiempo de espera de la llamada
    println("Datos recibidos de la API")

    // Datos ficticios devueltos por la "API"
    return listOf("Alice", "Bob", "Charlie", "David")
}

// Función separada para manejar / mostrar los datos
fun mostrarUsuarios(usuarios: List<String>) {
    println("Usuarios obtenidos:")
    for (i in usuarios){
        println(i)
    }
}
