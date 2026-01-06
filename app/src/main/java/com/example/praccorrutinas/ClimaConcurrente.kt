package com.example.praccorrutinas

import kotlinx.coroutines.*
import kotlin.system.measureTimeMillis

fun main() = runBlocking {
    // runBlocking crea un scope de corrutinas y bloquea el hilo principal
    // hasta que todo lo que hay dentro termine
    println("Obteniendo pronóstico del clima...")

    // Medimos el tiempo total que tarda en completarse todo el bloque
    val tiempo = measureTimeMillis {

        // Lanzamos las corrutinas en paralelo usando async
        // Cada async devuelve un Deferred (resultado futuro)
        val temperaturaDeferred = async { obtenerTemperatura() }
        val humedadDeferred = async { obtenerHumedad() }
        val vientoDeferred = async { obtenerViento() }

        // await espera a que cada corrutina termine y devuelve el resultado
        val temperatura = temperaturaDeferred.await()
        val humedad = humedadDeferred.await()
        val viento = vientoDeferred.await()

        // Mostramos los resultados
        println("Pronóstico:")
        println("Temperatura: $temperatura °C")
        println("Humedad: $humedad %")
        println("Viento: $viento km/h")
    }

    // Mostramos el tiempo total que tardaron todas las tareas
    println("Tiempo total: $tiempo ms")
}

// Funciones suspend simulando llamadas a diferentes APIs
suspend fun obtenerTemperatura(): Int {
    delay(1000) // simula latencia
    return (20..30).random()
}

suspend fun obtenerHumedad(): Int {
    delay(1500)
    return (40..80).random()
}

suspend fun obtenerViento(): Int {
    delay(1200)
    return (5..20).random()
}
