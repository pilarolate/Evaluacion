package com.example.evaluacion

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CarritoFragment : Fragment(R.layout.fragment_carrito) {

    private lateinit var recyclerCarrito: RecyclerView
    private lateinit var btnVaciarCarrito: Button
    private lateinit var txtCantidadProductos: TextView
    private lateinit var txtPrecioTotal: TextView
    private lateinit var txtCarritoVacio: TextView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerCarrito = view.findViewById(R.id.recyclerCarrito)
        btnVaciarCarrito = view.findViewById(R.id.btnVaciarCarrito)
        txtCantidadProductos = view.findViewById(R.id.txtCantidadProductos)
        txtPrecioTotal = view.findViewById(R.id.txtPrecioTotal)
        txtCarritoVacio = view.findViewById(R.id.txtCarritoVacio)

        recyclerCarrito.layoutManager = LinearLayoutManager(requireContext())

        cargarCarrito()

        btnVaciarCarrito.setOnClickListener {
            CarritoManager.clearCarrito()
            cargarCarrito()
            Toast.makeText(requireContext(), "Carrito vacío", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onResume() {
        super.onResume()
        cargarCarrito()
    }

    private fun cargarCarrito() {
        val lista = CarritoManager.getItems()

        txtCantidadProductos.text = "Productos: ${lista.size}"

        val total = lista.sumOf { it.precio }
        txtPrecioTotal.text = "Total: $${"%.2f".format(total)}"


        if (lista.isEmpty()) {
            txtCarritoVacio.visibility = View.VISIBLE
            recyclerCarrito.visibility = View.GONE
        } else {
            txtCarritoVacio.visibility = View.GONE
            recyclerCarrito.visibility = View.VISIBLE
        }

        recyclerCarrito.adapter = CarritoAdapter(lista) { item ->
            CarritoManager.removeItem(item)
            cargarCarrito()
            Toast.makeText(requireContext(), "Producto eliminado", Toast.LENGTH_SHORT).show()
        }
    }
}