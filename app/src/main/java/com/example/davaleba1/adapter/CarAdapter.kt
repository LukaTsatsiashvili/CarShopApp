package com.example.davaleba1.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.davaleba1.databinding.ItemCarBinding
import com.example.davaleba1.model.Car
import java.text.NumberFormat
import java.util.Locale

class CarAdapter(
    private val cars: List<Car>,
    private val onCarSelected: (Car) -> Unit
) : RecyclerView.Adapter<CarAdapter.CarViewHolder>() {

    inner class CarViewHolder(
        private val binding: ItemCarBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(car: Car) {
            // Set car image
            binding.ivCar.setImageResource(car.imageResId)

            // Set car name
            binding.tvCarName.text = car.name

            // Format price with commas: $38,000
            val formatter = NumberFormat.getNumberInstance(Locale.US)
            binding.tvCarPrice.text = "$${formatter.format(car.price.toLong())}"

            // Navigate to payment when car card is clicked
            binding.root.setOnClickListener {
                onCarSelected(car)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarViewHolder {
        val binding = ItemCarBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return CarViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CarViewHolder, position: Int) {
        holder.bind(cars[position])
    }

    override fun getItemCount(): Int = cars.size
}