package com.example.lib

class CuentaBancaria(val titular: String) {
    var saldo: Double = 0.0
    fun depositar(cantidad: Double) {
        saldo = saldo + cantidad
        println("El deposito por $$cantidad se realizo de manera exitosa")
    }
    fun retirar(cantidad: Double) {
        if (saldo>cantidad){
            saldo = saldo - cantidad
            println("El retiro por $$cantidad fue exitoso")
        }
        println("No cuenta con suficientes fondos para realizar la operacion")
    }
    fun mostrarSaldo() {
        println("Su saldo actual es de $$saldo")
    }
}
fun main() {
    val cuenta = CuentaBancaria("María García")
    cuenta.depositar(1000.0)
    cuenta.retirar(400.0)
    cuenta.retirar(800.0) // No debe permitirlo
    cuenta.mostrarSaldo()
}