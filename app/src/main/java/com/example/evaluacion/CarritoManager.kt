package com.example.evaluacion

object CarritoManager {
    private val carritoItems = mutableListOf<ShoesModel>()

    fun addItem(item: ShoesModel) {
        carritoItems.add(item)
    }

    fun getItems(): List<ShoesModel> {
        return carritoItems.toList()
    }

    fun removeItem(item: ShoesModel) {
        carritoItems.remove(item)
    }

    fun clearCarrito() {
        carritoItems.clear()
    }
}