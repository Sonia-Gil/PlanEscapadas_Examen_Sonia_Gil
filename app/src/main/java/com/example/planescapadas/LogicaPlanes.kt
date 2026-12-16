package com.example.planescapadas

object LogicaPlanes {
    fun esValido(titulo: String, ciudad: String): Boolean {
        // TODO EXAMEN A1
        val tValido = titulo.trim().length >= 3
        val cValida = ciudad.trim().isNotEmpty()
        return tValido && cValida
    }

    fun filtrar(planes: List<Plan>, consulta: String): List<Plan> {
        // TODO EXAMEN A2
        val q = consulta.trim()
        if (q.isEmpty()) return planes
        return planes.filter { plan ->
            plan.titulo.contains(q, ignoreCase = true) ||
            plan.ciudad.contains(q, ignoreCase = true)
        }
    }
}
