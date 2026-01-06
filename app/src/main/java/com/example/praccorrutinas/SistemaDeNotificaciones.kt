package com.example.praccorrutinas

import kotlinx.coroutines.*
import kotlin.coroutines.coroutineContext

fun main() = runBlocking {
    println("Usuario activo: iniciando notificaciones...")

    // Lanzamos una corrutina y guardamos el Job
    val notificacionesJob: Job = launch {
        enviarNotificaciones()
    }

    // Simulamos que el usuario está activo 5 segundos
    delay(5000)

    println("Usuario inactivo: cancelando notificaciones...")

    // Cancelamos la corrutina y esperamos a que termine
    notificacionesJob.cancelAndJoin()

    println("Notificaciones detenidas")
}

// Función suspend que envía notificaciones periódicas
suspend fun enviarNotificaciones() {
    // currentCoroutineContext().isActive reemplaza a isActive
    while (coroutineContext.isActive) {
        delay(1000)
        println("🔔 Tienes una nueva notificación!")
    }
}

