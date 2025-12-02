package com.example.gestorproductos.data.remote.repository

import com.example.gestorproductos.data.local.database.ProductoDao
import com.example.gestorproductos.data.local.model.Producto
import com.example.gestorproductos.data.remote.api.ApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Repositorio central que maneja la lógica híbrida de carga de datos.
 * (Lógica de Negocio: 25%, Persistencia: 25%, Consumo API: 20%)
 */
class ProductoRepository(
    private val apiService: ApiService,
    private val productoDao: ProductoDao
) {

    // 1. Cargar desde API (SOLO MEMORIA)
    // MODIFICADO: Ya no guarda automáticamente en la BD. Solo devuelve la lista.
    suspend fun fetchProductsFromApi(): List<Producto> {
        return withContext(Dispatchers.IO) {
            try {
                // Solo llamamos a la API y devolvemos los datos
                apiService.getProductosFromApi()
            } catch (e: Exception) {
                throw e
            }
        }
    }

    // 2. Cargar desde Base de Datos Local
    suspend fun getLocalProducts(): List<Producto> {
        return withContext(Dispatchers.IO) {
            productoDao.getAllProductos()
        }
    }

    // 3. Validación de BD Vacía
    suspend fun isDatabaseEmpty(): Boolean {
        return withContext(Dispatchers.IO) {
            productoDao.countProducts() == 0
        }
    }

    // 4. Guardar datos en BD (Este es el que usará el botón del Listado)
    suspend fun saveProducts(products: List<Producto>) {
        withContext(Dispatchers.IO) {
            productoDao.insertAll(products)
        }
    }
}