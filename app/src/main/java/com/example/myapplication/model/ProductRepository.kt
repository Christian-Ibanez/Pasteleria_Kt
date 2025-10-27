package com.example.myapplication.model

object ProductRepository {
    // Usamos imágenes de https://picsum.photos/ para el ejemplo
    private val products = listOf(
        Product(
            id = "p1",
            nombre = "Laptop Pro X",
            imagenUrl = "https://picsum.photos/id/1/400/300",
            descripcion = "Una laptop potente con procesador de última generación, 32GB de RAM y SSD de 1TB."
        ), Product(
            id = "p2",
            nombre = "Mouse Inalámbrico Ergo",
            imagenUrl = "https://picsum.photos/id/20/400/300",
            descripcion = "Diseño ergonómico para máxima comodidad durante horas de uso. Conexión Bluetooth 5.0."
        ), Product(
            id = "p3",
            nombre = "Teclado Mecánico RGB",
            imagenUrl = "https://picsum.photos/id/30/400/300",
            descripcion = "Switches mecánicos (blue) para una respuesta táctil y sonora. Iluminación RGB personalizable."
        ), Product(
            id = "p4",
            nombre = "Monitor Curvo 34\" Ultrawide",
            imagenUrl = "https://picsum.photos/id/40/400/300",
            descripcion = "Resolución 4K y pantalla curva para una inmersión total en tus juegos y películas."
        )
    )

    fun getProducts(): List<Product> {
        return products
    }

    fun getProductById(id: String): Product? {
        return products.find { it.id == id }
    }
}