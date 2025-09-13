package com.example.practica1

class AnalizadorCalificaciones {
    private val calificaciones= mutableListOf<Float>();

    fun agregarCalificacion(calificacion: Float) {
        calificaciones.add(calificacion);
    }

    fun calcularPromedio(): Float{
        return if (calificaciones.isNotEmpty()) calificaciones.average().toFloat() else 0f;
    }

    fun contarAprobadas(): Int{
        return calificaciones.count{it>=7};
    }

    fun contarReprobadas():Int{
        return calificaciones.count{it<7};
    }

    fun obtenerCalificacionesMaxima(): Float?{
        return calificaciones.maxOrNull();
    }

    fun obtenerCalificacionesMinima():Float?{
        return calificaciones.minOrNull();
    }
}