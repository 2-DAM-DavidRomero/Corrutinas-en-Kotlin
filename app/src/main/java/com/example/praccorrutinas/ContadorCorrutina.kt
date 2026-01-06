package com.example.praccorrutinas

import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking



fun main(): kotlin.Unit = runBlocking { // runBlocking es un scope de corrutinas
    val contador1 = Contador()

    // launch puede llamar funciones suspend porque se ejecuta dentro de runBlocking
    launch {
        contador1.run()  // run() es suspend, así que solo puede llamarse desde otra corrutina
    }
}

class Contador {
    // Esta función es suspend porque usa delay
    suspend fun run() {
        for (i in 1..10) {
            println(i)
            delay(1000) // delay solo se puede usar dentro de suspend
        }
    }
}


