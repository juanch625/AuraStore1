package com.example.aurastore

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent // IMPORTANTE
import android.graphics.Color
import android.text.InputType
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class AromaAdapter(private var listaAromas: List<Aroma>) :
    RecyclerView.Adapter<AromaAdapter.AromaViewHolder>() {

    class AromaViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNombre: TextView = view.findViewById(R.id.tvNombreAroma)
        val tvMarca: TextView = view.findViewById(R.id.tvMarcaAroma)
        val tvPrecio: TextView = view.findViewById(R.id.tvPrecioAroma)
        val tvDescripcion: TextView = view.findViewById(R.id.tvDescripcionAroma)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AromaViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_aroma, parent, false)
        return AromaViewHolder(view)
    }

    override fun onBindViewHolder(holder: AromaViewHolder, position: Int) {
        val aroma = listaAromas[position]
        val context = holder.itemView.context
        val rol = (context as Activity).intent.getStringExtra("ROL")

        holder.tvNombre.text = "${aroma.nombre} (${aroma.stock} disp.)"
        holder.tvMarca.text = "${aroma.marca} | Cat: [${aroma.categoria}]"
        holder.tvPrecio.text = "$${aroma.precio}"

        if (aroma.stock <= 0) {
            holder.tvDescripcion.text = "¡PRODUCTO AGOTADO!"
            holder.tvDescripcion.setTextColor(Color.RED)
            holder.itemView.alpha = 0.5f

            holder.itemView.setOnClickListener {
                Toast.makeText(context, "No hay existencias disponibles", Toast.LENGTH_SHORT).show()
            }
        } else {
            holder.tvDescripcion.text = aroma.descripcion
            holder.tvDescripcion.setTextColor(Color.GRAY)
            holder.itemView.alpha = 1.0f

            // --- MODIFICADO AQUÍ: Ahora abre la pantalla de detalles ---
            holder.itemView.setOnClickListener {
                val intent = Intent(context, DetalleProductoActivity::class.java)
                intent.putExtra("NOMBRE", aroma.nombre)
                intent.putExtra("MARCA", aroma.marca)
                intent.putExtra("PRECIO", aroma.precio)
                intent.putExtra("DESCRIPCION", aroma.descripcion)
                intent.putExtra("STOCK", aroma.stock)
                intent.putExtra("CATEGORIA", aroma.categoria)
                // Opcional: pasar el ID por si lo necesitas luego
                intent.putExtra("ID", aroma.id)

                context.startActivity(intent)
            }
        }

        // El OnLongClickListener se mantiene igual para el ADMIN
        holder.itemView.setOnLongClickListener {
            if (rol == "ADMIN") {
                val opciones = arrayOf("Editar Producto", "Eliminar Producto", "Cancelar")
                val builder = AlertDialog.Builder(context)
                builder.setTitle("Opciones de Administrador")
                builder.setItems(opciones) { _, which ->
                    when (which) {
                        0 -> mostrarDialogoEdicion(context, aroma)
                        1 -> {
                            val exito = AromaDAO(context).eliminar(aroma.id)
                            if (exito > 0) {
                                Toast.makeText(context, "Eliminado", Toast.LENGTH_SHORT).show()
                                (context as Activity).recreate()
                            }
                        }
                    }
                }
                builder.show()
                true
            } else false
        }
    }

    // (El resto de la función mostrarDialogoEdicion, getItemCount y filtrarLista se mantienen igual)
    private fun mostrarDialogoEdicion(context: android.content.Context, aroma: Aroma) {
        val builder = AlertDialog.Builder(context)
        builder.setTitle("Editar: ${aroma.nombre}")

        val layout = LinearLayout(context)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(50, 40, 50, 10)

        val etNom = EditText(context).apply { setText(aroma.nombre); hint = "Nombre" }
        val etMar = EditText(context).apply { setText(aroma.marca); hint = "Marca" }
        val etPre = EditText(context).apply {
            setText(aroma.precio.toString())
            hint = "Precio"
            inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL
        }
        val etStock = EditText(context).apply {
            setText(aroma.stock.toString())
            hint = "Stock"
            inputType = InputType.TYPE_CLASS_NUMBER
        }
        val etCat = EditText(context).apply { setText(aroma.categoria); hint = "Categoría" }

        layout.addView(etNom); layout.addView(etMar); layout.addView(etPre); layout.addView(etStock); layout.addView(etCat)
        builder.setView(layout)

        builder.setPositiveButton("Actualizar") { _, _ ->
            val aromaEditado = aroma.copy(
                nombre = etNom.text.toString(),
                marca = etMar.text.toString(),
                precio = etPre.text.toString().toDoubleOrNull() ?: aroma.precio,
                stock = etStock.text.toString().toIntOrNull() ?: aroma.stock,
                categoria = etCat.text.toString()
            )

            val dao = AromaDAO(context)
            val exito = dao.actualizar(aromaEditado)

            if (exito > 0) {
                Toast.makeText(context, "Producto actualizado", Toast.LENGTH_SHORT).show()
                (context as Activity).recreate()
            }
        }
        builder.setNegativeButton("Cancelar", null)
        builder.show()
    }

    override fun getItemCount(): Int = listaAromas.size

    fun filtrarLista(nuevaLista: List<Aroma>) {
        this.listaAromas = nuevaLista
        notifyDataSetChanged()
    }
}