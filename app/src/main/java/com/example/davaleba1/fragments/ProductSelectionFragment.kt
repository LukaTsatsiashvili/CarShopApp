package com.example.davaleba1.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.example.davaleba1.R
import com.example.davaleba1.adapter.CarAdapter
import com.example.davaleba1.databinding.FragmentProductSelectionBinding
import com.example.davaleba1.model.Car

class ProductSelectionFragment : Fragment() {

    // ViewBinding: null-safe pattern (set in onCreateView, cleared in onDestroyView)
    private var _binding: FragmentProductSelectionBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProductSelectionBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupCarGrid()
    }

    /**
     * Sets up the RecyclerView with a 2-column grid and all 4 car items.
     */
    private fun setupCarGrid() {
        // Define product catalog
        val cars = listOf(
            Car(
                id = 1,
                name = "BMW M3 (F80 generation)",
                price = 38000.0,
                imageResId = R.drawable.car_bmw
            ),
            Car(
                id = 2,
                name = "Mercedes-Benz CLA-Class (Second Generation)",
                price = 46400.0,
                imageResId = R.drawable.car_mercedes
            ),
            Car(
                id = 3,
                name = "Porsche 911 GT3 RS (991.1 Generation)",
                price = 189000.0,
                imageResId = R.drawable.car_porsche
            ),
            Car(
                id = 4,
                name = "Ferrari 488 Spider",
                price = 260000.0,
                imageResId = R.drawable.car_ferrari
            )
        )

        val adapter = CarAdapter(cars) { selectedCar ->
            navigateToPayment(selectedCar)
        }

        binding.rvCars.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            this.adapter = adapter
        }
    }

    /**
     * Navigates to PaymentFragment, passing car info via Bundle.
     * Bundle keys are defined as constants for safety.
     */
    private fun navigateToPayment(car: Car) {
        val bundle = Bundle().apply {
            putString(PaymentFragment.KEY_CAR_NAME, car.name)
            putDouble(PaymentFragment.KEY_CAR_PRICE, car.price)
            putInt(PaymentFragment.KEY_CAR_IMAGE, car.imageResId)
        }

        val paymentFragment = PaymentFragment().apply {
            arguments = bundle
        }

        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, paymentFragment)
            .addToBackStack("shop")    // Allows back navigation
            .commit()
    }

    // Prevent memory leaks — clear binding reference
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}