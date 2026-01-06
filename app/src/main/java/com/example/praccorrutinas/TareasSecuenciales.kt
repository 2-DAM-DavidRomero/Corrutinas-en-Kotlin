package com.example.praccorrutinas

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    // runBlocking crea una corrutina que bloquea el hilo principal
    // hasta que todo lo que hay dentro termina

    println("Inicio del proceso")

    // Llamada a las funciones suspend
    // Se ejecutan de forma SECUENCIAL
    login()
    cargarPerfil()
    cargarPreferencias()

    println("Proceso finalizado")
}

suspend fun login() {
    println("Iniciando sesión...")

    // delay simula una espera (por ejemplo, una llamada a servidor)
    // No bloquea el hilo, solo suspende la corrutina
    delay(1000)
    println("Sesión iniciada")
}

suspend fun cargarPerfil() {
    println("Cargando perfil...")
    delay(1500)
    println("Perfil cargado")
}

suspend fun cargarPreferencias() {
    println("Cargando preferencias...")
    delay(800)
    println("Preferencias cargadas")
}
