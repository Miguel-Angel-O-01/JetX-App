package com.example.jetx.presentation.screen.services

enum class ServiceCategoryType(val label: String, val iconText: String) {
    PACKAGES("Paquetes", "P"),
    ALL("Todos", "✦"),
    CATERING("Catering", "🍽️"),
    BEVERAGES("Cava & Vinos", "🍾"),
    TRANSFERS("Traslados", "🚁"),
    PETS("Mascotas", "🐾"),
    COMFORT("Confort", "✨")
}

data class ServiceItemModel(
    val id: String,
    val title: String,
    val description: String,
    val priceUsd: Double,
    val category: ServiceCategoryType,
    val isSelected: Boolean = false
)

data class SavedPackageModel(
    val id: String,
    val name: String,
    val itemCount: Int,
    val totalPriceUsd: Double
)

data class ServicesUiState(
    val selectedCategory: ServiceCategoryType = ServiceCategoryType.ALL,
    val services: List<ServiceItemModel> = listOf(
        ServiceItemModel(
            id = "srv_1",
            title = "Catering de Autor (Menú 3 Tiempos)",
            description = "Entrada de caviar Osetra, Wagyu A5 a la parrilla y postre artesanal preparado para altitud.",
            priceUsd = 1250.0,
            category = ServiceCategoryType.CATERING
        ),
        ServiceItemModel(
            id = "srv_2",
            title = "Cava Gran Reserva & Champagne",
            description = "Dom Pérignon Vintage y selección de maridaje de bodegas europeas.",
            priceUsd = 850.0,
            category = ServiceCategoryType.BEVERAGES
        ),
        ServiceItemModel(
            id = "srv_3",
            title = "Traslado en Helicóptero a Helipuerto VIP",
            description = "Enlace directo helipuerto-hangar FBO evitando el tráfico de la ciudad.",
            priceUsd = 2400.0,
            category = ServiceCategoryType.TRANSFERS
        ),
        ServiceItemModel(
            id = "srv_4",
            title = "Chofer Privado en Rampa (Maybach / Escalade)",
            description = "Recepción a pie de pista en el FBO y traslado hasta el destino final.",
            priceUsd = 450.0,
            category = ServiceCategoryType.TRANSFERS
        ),
        ServiceItemModel(
            id = "srv_5",
            title = "Pet Cabin VIP & Protocolo Sanitario",
            description = "Acondicionamiento de cabina para mascotas, cama ergonómica y menú canino gourmet.",
            priceUsd = 600.0,
            category = ServiceCategoryType.PETS
        ),
        ServiceItemModel(
            id = "srv_6",
            title = "Suite de Descanso & Conectividad Starlink",
            description = "Lencería italiana de alta densidad, antifaz de seda y ancho de banda dedicado sin límite.",
            priceUsd = 350.0,
            category = ServiceCategoryType.COMFORT
        )
    ),
    val savedPackages: List<SavedPackageModel> = listOf(
        SavedPackageModel("pkg_1", "Vuelo de Negocios VIP", 3, 4500.0),
        SavedPackageModel("pkg_2", "Escapada Familiar con Mascotas", 2, 1050.0)
    )
)