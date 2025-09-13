package com.example.practica1

fun main(){
    val analizador=AnalizadorCalificaciones();

    println("Ingresa 7 calificaciones:");

    for(i in 1..7){
        println("Calificacion $i:");
        val calificacion=readln().toFloat();
        analizador.agregarCalificacion(calificacion);
    }

    println("Promedio final: ${analizador.calcularPromedio()}");
    println("Numero de materias aprobadas: ${analizador.contarAprobadas()}");
    println("Numero de materias reprobadas: ${analizador.contarReprobadas()}");
    println("Calificacion mas alta: ${analizador.obtenerCalificacionesMaxima()}}");
    println("Calificacion mas baja: ${analizador.obtenerCalificacionesMinima()}");

}