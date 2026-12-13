package com.example.versin12.data

import com.example.versin12.models.Cafeteria
import com.example.versin12.models.Categoria

object Repository {
    val listCategorias: List<Categoria> = listOf(
        Categoria("Todas"),
        Categoria("Especialidad"),
        Categoria("Brunch"),
        Categoria("Pastelería"),
        Categoria("Terraza")
    )

    val listCafeterias: List<Cafeteria> = listOf(
        Cafeteria(
            "Café Bernabé",
            "Jaén",
            "Especialidad",
            "953 24 11 22",
            "https://images.pexels.com/photos/302899/pexels-photo-302899.jpeg?auto=compress&cs=tinysrgb&w=400"
        ),
        Cafeteria(
            "La Dulce Esquina",
            "Granada",
            "Pastelería",
            "958 12 34 56",
            "https://images.pexels.com/photos/1235706/pexels-photo-1235706.jpeg?auto=compress&cs=tinysrgb&w=400"
        ),
        Cafeteria(
            "Mirador del Parque",
            "Jaén",
            "Terraza",
            "953 77 88 99",
            "https://images.pexels.com/photos/1855214/pexels-photo-1855214.jpeg?auto=compress&cs=tinysrgb&w=400"
        ),
        Cafeteria(
            "Brunch & Tostadas",
            "Córdoba",
            "Brunch",
            "957 45 67 89",
            "https://images.pexels.com/photos/312418/pexels-photo-312418.jpeg?auto=compress&cs=tinysrgb&w=400"
        ),
        Cafeteria(
            "Rincón del Tostador",
            "Sevilla",
            "Especialidad",
            "954 33 22 11",
            "https://images.pexels.com/photos/374885/pexels-photo-374885.jpeg?auto=compress&cs=tinysrgb&w=400"
        ),
        Cafeteria(
            "Pastelería San Ildefonso",
            "Jaén",
            "Pastelería",
            "953 19 28 37",
            "https://images.pexels.com/photos/851555/pexels-photo-851555.jpeg?auto=compress&cs=tinysrgb&w=400"
        ),
        Cafeteria(
            "Terraza de la Catedral",
            "Jaén",
            "Terraza",
            "953 60 50 40",
            "https://images.pexels.com/photos/2074130/pexels-photo-2074130.jpeg?auto=compress&cs=tinysrgb&w=400"
        ),
        Cafeteria(
            "El Patio del Café",
            "Málaga",
            "Brunch",
            "952 81 92 03",
            "https://images.pexels.com/photos/434213/pexels-photo-434213.jpeg?auto=compress&cs=tinysrgb&w=400"
        )
    )
}