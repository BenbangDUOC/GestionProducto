package com.example.gestorproductos.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gestorproductos.data.local.model.Producto
import com.example.gestorproductos.data.remote.repository.ProductoRepository
import kotlinx.coroutines.launch

/**
 * ViewModel para la Pantalla de Inicio (Home)
 */
class HomeViewModel(private val repository: ProductoRepository) : ViewModel() {

    private val _productList = MutableLiveData<List<Producto>>()
    val productList: LiveData<List<Producto>> = _productList

    private val _message = MutableLiveData<String>()
    val message: LiveData<String> = _message

    private val _shouldNavigateToList = MutableLiveData<Boolean>()
    val shouldNavigateToList: LiveData<Boolean> = _shouldNavigateToList

    // Botón 1: Cargar desde API (Sin guardar)
    fun loadFromApi() {
        viewModelScope.launch {
            try {
                // CAMBIO: Llamamos a la función que solo descarga, NO guarda.
                val products = repository.fetchProductsFromApi()

                _productList.value = products
                _shouldNavigateToList.value = true
            } catch (e: Exception) {
                _message.value = "Error al cargar desde API: ${e.message}"
            }
        }
    }

    // Botón 2: Cargar desde BD Local
    fun loadFromLocalDb() {
        viewModelScope.launch {
            if (repository.isDatabaseEmpty()) {
                _message.value = "No hay datos locales almacenados"
            } else {
                val products = repository.getLocalProducts()
                _productList.value = products
                _shouldNavigateToList.value = true
            }
        }
    }

    fun navigationDone() {
        _shouldNavigateToList.value = false
    }
}