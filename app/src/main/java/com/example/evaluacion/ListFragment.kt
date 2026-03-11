package com.example.evaluacion

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListFragment : Fragment(R.layout.fragment_list) {

    private lateinit var recyclerShoes: RecyclerView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerShoes = view.findViewById(R.id.recyclerShoes)
        recyclerShoes.layoutManager = LinearLayoutManager(requireContext())

        val listaZapatos = returnShoeList()

        recyclerShoes.adapter = ShoesAdapter(listaZapatos) { zapatoSeleccionado ->
            abrirDetalle(zapatoSeleccionado)
        }
    }

    private fun abrirDetalle(zapato: ShoesModel) {
        val detailFragment = DetailFragment()
        val bundle = Bundle().apply {
            putString("nombre", zapato.nombre)
            putString("urlImage", zapato.urlImage)
            putDouble("precio", zapato.precio)
        }

        detailFragment.arguments = bundle
        requireActivity().supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainerView, detailFragment)
            .addToBackStack(null).commit()
    }
}