package com.example.praccorrutinas

import kotlinx.coroutines.*
import kotlin.random.Random

fun main() = runBlocking {
    println("Iniciando descargas...")

    // Lista de "archivos" a descargar
    val archivos = listOf("Archivo1", "Archivo2", "Archivo3")

    // Creamos una lista para guardar las corrutinas
    val jobs = mutableListOf<Job>()

    // Lanzamos múltiples corrutinas, una por archivo
    for (archivo in archivos) {
        val job = launch {
            descargarArchivo(archivo) // Ejecuta la descarga simulada
        }
        jobs.add(job) // Guardamos el job para poder hacer join más tarde
    }

    // Esperamos a que todas las descargas terminen
    jobs.forEach { it.join() }

    println("Todas las descargas completadas")
}

// Función suspend que simula la descarga de un archivo
suspend fun descargarArchivo(nombre: String) {
    println("Descargando $nombre...")

    // Simulamos progreso de descarga
    for (progreso in 1..100 step 20) {
        delay(Random.nextLong(300, 700)) // Simula tiempo variable por bloque
        println("$nombre: $progreso% completado")
    }

    println("$nombre descargado ")
}
