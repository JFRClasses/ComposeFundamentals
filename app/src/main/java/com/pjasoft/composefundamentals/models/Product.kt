package com.pjasoft.composefundamentals.models

// Tipos de clases
// Clases normales es para LOGICA DE NEGOCIO


//data class
data class Product(
    val id : Int,
    val title : String,
    val image : String,
    val description : String,
    val price : Double,
    val rating : Double
)

val productList = listOf(
    Product(1, "iPhone 15", "https://content.macstore.mx/img/sku/IPHONE627_FZ.jpg", "El último smartphone de Apple con chip A16 Bionic.", 799.0, 4.8),
    Product(2, "Samsung Galaxy S23", "", "Potente teléfono Android con cámara de alta resolución.", 749.0, 4.7),
    Product(3, "MacBook Air M2", "", "Laptop ultra delgada con el potente chip M2 de Apple.", 1099.0, 4.9),
    Product(4, "Sony WH-1000XM5", "", "Auriculares inalámbricos con cancelación de ruido líder.", 348.0, 4.8),
    Product(5, "Nintendo Switch OLED", "", "Consola portátil con pantalla OLED vibrante.", 349.0, 4.6),
    Product(6, "Dell XPS 13", "", "Laptop premium con pantalla InfinityEdge de 13 pulgadas.", 999.0, 4.5),
    Product(7, "Kindle Paperwhite", "", "E-reader con luz cálida ajustable y resistente al agua.", 139.0, 4.7),
    Product(8, "GoPro HERO12", "", "Cámara de acción versátil para capturar videos en 5.3K.", 399.0, 4.4),
    Product(9, "Bose QuietComfort II", "", "Auriculares internos con la mejor cancelación de ruido.", 249.0, 4.6),
    Product(10, "iPad Pro 12.9", "", "Tablet potente con pantalla Liquid Retina XDR.", 1099.0, 4.8),
    Product(11, "Logitech MX Master 3S", "", "Mouse ergonómico inalámbrico para productividad.", 99.0, 4.9),
    Product(12, "ASUS ROG Zephyrus G14", "", "Laptop potente para gaming en un formato compacto.", 1399.0, 4.7),
    Product(13, "Google Pixel 8", "", "Lo mejor de la IA de Google en un smartphone.", 699.0, 4.5),
    Product(14, "AirPods Pro (2nd Gen)", "", "Cancelación activa de ruido y audio espacial.", 249.0, 4.8),
    Product(15, "Samsung T7 Shield", "", "SSD externo robusto y rápido para almacenamiento móvil.", 129.0, 4.7)
)
