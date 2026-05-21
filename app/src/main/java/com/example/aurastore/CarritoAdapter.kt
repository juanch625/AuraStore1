package com.example.aurastore

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CarritoAdapter(
    private val productos: List<Aroma>,
    private val onEliminar: (Int) -> Unit
) : RecyclerView.Adapter<CarritoAdapter.CarritoViewHolder>() {

    class CarritoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        // Vinculamos todos los campos del item_aroma.xml
        val tvNombre: TextView = view.findViewById(R.id.tvNombreAroma)
        val tvMarca: TextView = view.findViewById(R.id.tvMarcaAroma)
        val tvPrecio: TextView = view.findViewById(R.id.tvPrecioAroma)
        val tvDescripcion: TextView = view.findViewById(R.id.tvDescripcionAroma)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarritoViewHolder {
        // Usamos el mismo diseño de tarjeta que en el inventario
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_aroma, parent, false)
        return CarritoViewHolder(view)
    }

    override fun onBindViewHolder(holder: CarritoViewHolder, position: Int) {
        val item = productos[position]

        holder.tvNombre.text = item.nombre
        holder.tvMarca.text = item.marca
        holder.tvPrecio.text = "$${item.precio}"

        // Cambiamos la descripción por una nota de ayuda en el carrito
        holder.tvDescripcion.text = "Toca para quitar del carrito"
        holder.tvDescripcion.setTextColor(android.graphics.Color.parseColor("#E57373")) // Color rojizo

        // Acción de eliminar al tocar
        holder.itemView.setOnClickListener {
            onEliminar(position)
        }
    }

    override fun getItemCount(): Int = productos.size
}