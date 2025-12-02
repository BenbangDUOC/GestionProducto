package com.example.gestorproductos.ui.list

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.gestorproductos.R
import com.example.gestorproductos.data.local.model.Producto

class ListadoAdapter(
    private var products: List<Producto>,
    private val onProductClick: (Producto) -> Unit
) : RecyclerView.Adapter<ListadoAdapter.ProductoViewHolder>() {

    class ProductoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val skuTextView: TextView = view.findViewById(R.id.tv_sku)
        val nombreTextView: TextView = view.findViewById(R.id.tv_nombre)
        val precioTextView: TextView = view.findViewById(R.id.tv_precio)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_producto, parent, false)
        return ProductoViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductoViewHolder, position: Int) {
        val producto = products[position]

        // 1. SKU: Ahora tiene un valor por defecto en Producto.kt, así que es seguro usarlo directo.
        holder.skuTextView.text = holder.itemView.context.getString(
            R.string.sku_format,
            producto.sku
        )

        // 2. NOMBRE: Usamos el operador Elvis (?:) para evitar nulos
        // Si producto.nombre es null, mostramos "Sin Nombre"
        holder.nombreTextView.text = holder.itemView.context.getString(
            R.string.nombre_format,
            producto.nombre ?: "Sin Nombre"
        )

        // 3. PRECIO: Usamos el operador Elvis (?:) para evitar nulos
        // Si producto.precio es null, usamos 0.0 para que el formato no falle
        val precioSeguro = producto.precio ?: 0.0
        holder.precioTextView.text = holder.itemView.context.getString(
            R.string.precio_format,
            String.format("%.2f", precioSeguro)
        )

        holder.itemView.setOnClickListener {
            onProductClick(producto)
        }
    }

    override fun getItemCount() = products.size

    fun updateProducts(newProducts: List<Producto>) {
        products = newProducts
        notifyDataSetChanged()
    }
}