package com.example.evaluacion

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import com.bumptech.glide.Glide

class DetailFragment : Fragment(R.layout.fragment_detail) {

    private lateinit var currentShoe: ShoesModel

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val imgDetail = view.findViewById<ImageView>(R.id.imgDetail)
        val tvDetailNombre = view.findViewById<TextView>(R.id.tvDetailNombre)
        val tvDetailPrecio = view.findViewById<TextView>(R.id.tvDetailPrecio)
        val btnAgregarCarrito = view.findViewById<Button>(R.id.btnAgregarCarrito)
        val btnIrCarrito = view.findViewById<Button>(R.id.btnIrCarrito)

        val nombre = arguments?.getString("nombre") ?: ""
        val urlImage = arguments?.getString("urlImage") ?: ""
        val precio = arguments?.getDouble("precio") ?: 0.0

        currentShoe = ShoesModel(id = 0, nombre = nombre, urlImage = urlImage, precio = precio)

        tvDetailNombre.text = currentShoe.nombre
        tvDetailPrecio.text = "$${currentShoe.precio}"

        Glide.with(requireContext())
            .load(currentShoe.urlImage)
            .into(imgDetail)

        btnAgregarCarrito.setOnClickListener {
            CarritoManager.addItem(currentShoe)
            Toast.makeText(requireContext(), "Producto agregado al carrito", Toast.LENGTH_SHORT).show()
        }

        btnIrCarrito.setOnClickListener {
            requireActivity().supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainerView, CarritoFragment())
                .addToBackStack(null)
                .commit()
        }
    }
}