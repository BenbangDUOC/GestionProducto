package com.example.gestorproductos.data.local.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "productos")
data class Producto(
    // CAMBIO IMPORTANTE: Probamos con "id" en minúscula, que es lo estándar.
    // Si sigue sin salir el ID, prueba cambiando "id" por "sku" (en minúscula).
    @PrimaryKey
    @SerializedName("id")
    val sku: String = "SIN_ID_${System.currentTimeMillis()}",

    // CAMBIO IMPORTANTE: Todo a minúsculas
    @SerializedName("nombre")
    val nombre: String? = null,

    @SerializedName("precio")
    val precio: Double? = null,

    @SerializedName("descripcion")
    val descripcion: String? = null,

    @SerializedName("categoria")
    val categoria: String? = null,

    @SerializedName("stock")
    val stock: Int? = null,

    // A veces viene una imagen, la agregamos por si acaso para que no estorbe
    @SerializedName("imagen")
    val imagen: String? = null
)