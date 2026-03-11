package com.example.evaluacion

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.evaluacion.databinding.ItemCarritoBinding

class CarritoAdapter(
    private val lista: List<ShoesModel>,
    private val onEliminarClick: (ShoesModel) -> Unit
) : RecyclerView.Adapter<CarritoAdapter.CarritoViewHolder>() {

    inner class CarritoViewHolder(
        private val binding: ItemCarritoBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(shoe: ShoesModel) {
            binding.txtCarritoNombre.text = shoe.nombre
            binding.txtCarritoPrecio.text = "$${shoe.precio}"

            Glide.with(binding.root.context)
                .load(shoe.urlImage)
                .centerCrop()
                .into(binding.imgCarrito)

            binding.btnEliminar.setOnClickListener {
                onEliminarClick(shoe)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarritoViewHolder {
        val binding = ItemCarritoBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CarritoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CarritoViewHolder, position: Int) {
        holder.bind(lista[position])
    }

    override fun getItemCount(): Int {
        return lista.size
    }
}