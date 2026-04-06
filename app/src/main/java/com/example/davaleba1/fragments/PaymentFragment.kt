package com.example.davaleba1.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.davaleba1.R
import com.example.davaleba1.databinding.FragmentPaymentBinding
import java.text.NumberFormat
import java.util.Locale

class PaymentFragment : Fragment() {

    private var _binding: FragmentPaymentBinding? = null
    private val binding get() = _binding!!

    // Car data received from Fragment 1
    private var carName: String = ""
    private var carPrice: Double = 0.0
    private var carImageResId: Int = 0

    // Shipping state — Standard is default
    private var isExpressSelected: Boolean = false

    companion object {
        // Bundle keys — defined as constants to avoid typos
        const val KEY_CAR_NAME  = "car_name"
        const val KEY_CAR_PRICE = "car_price"
        const val KEY_CAR_IMAGE = "car_image"

        // Business logic constants
        private const val DISCOUNT_RATE  = 0.05    // 5% discount
        private const val EXPRESS_FEE    = 1700.0  // Express shipping fee
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPaymentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Extract car data from Bundle
        retrieveArguments()

        // 2. Display car information on screen
        displayCarInfo()

        // 3. Set up shipping option listener
        setupShippingOptions()

        // 4. Set up Pay button
        setupPayButton()

        // 5. Calculate and display initial total (Standard shipping by default)
        updateTotal()
    }

    /**
     * Reads car name, price and image from the incoming Bundle.
     */
    private fun retrieveArguments() {
        arguments?.let { bundle ->
            carName       = bundle.getString(KEY_CAR_NAME, "Unknown Car")
            carPrice      = bundle.getDouble(KEY_CAR_PRICE, 0.0)
            carImageResId = bundle.getInt(KEY_CAR_IMAGE, 0)
        }
    }

    /**
     * Populates the car image, name, and original price views.
     */
    private fun displayCarInfo() {
        if (carImageResId != 0) {
            binding.ivCarItem.setImageResource(carImageResId)
        }
        binding.tvCarName.text = carName
        binding.tvCarOriginalPrice.text = formatPrice(carPrice)
    }

    /**
     * Sets up the shipping selection.
     * Manually manages RadioButton states because nesting them in LinearLayouts
     * breaks the automatic RadioGroup grouping.
     */
    private fun setupShippingOptions() {
        // Standard selected by default
        binding.rbStandard.isChecked = true
        binding.rbExpress.isChecked = false
        updateShippingSelection(false)

        // Standard Row Click
        binding.llStandardOption.setOnClickListener {
            if (isExpressSelected) {
                binding.rbStandard.isChecked = true
                binding.rbExpress.isChecked = false
                updateShippingSelection(false)
            }
        }
        binding.rbStandard.setOnClickListener {
            if (isExpressSelected) {
                binding.rbStandard.isChecked = true
                binding.rbExpress.isChecked = false
                updateShippingSelection(false)
            }
        }

        // Express Row Click
        binding.llExpressOption.setOnClickListener {
            if (!isExpressSelected) {
                binding.rbExpress.isChecked = true
                binding.rbStandard.isChecked = false
                updateShippingSelection(true)
            }
        }
        binding.rbExpress.setOnClickListener {
            if (!isExpressSelected) {
                binding.rbExpress.isChecked = true
                binding.rbStandard.isChecked = false
                updateShippingSelection(true)
            }
        }
    }

    /**
     * Updates state, highlights, and recalculates total.
     */
    private fun updateShippingSelection(isExpress: Boolean) {
        isExpressSelected = isExpress
        highlightShipping(isExpress)

        binding.tvDeliveryDate.text = if (isExpressSelected) {
            "Delivered on or before Thursday, 23 April 2026"
        } else {
            ""
        }

        updateTotal()
    }

    /**
     * Highlights the selected shipping option card with a border.
     */
    private fun highlightShipping(isExpress: Boolean) {
        val selectedBg  = R.drawable.bg_shipping_selected
        val defaultBg   = R.drawable.bg_shipping_option

        binding.llStandardOption.setBackgroundResource(if (!isExpress) selectedBg else defaultBg)
        binding.llExpressOption.setBackgroundResource(if (isExpress) selectedBg else defaultBg)
    }

    /**
     * Calculates and displays the final total price.
     *
     * Formula:
     *   discountedPrice = carPrice * (1 - DISCOUNT_RATE)
     *   total = discountedPrice - (if Express: EXPRESS_FEE else 0.0)
     */
    private fun updateTotal() {
        val discountedPrice: Double = carPrice * (1.0 - DISCOUNT_RATE)
        val shippingFee: Double     = if (isExpressSelected) EXPRESS_FEE else 0.0
        val total: Double           = discountedPrice + shippingFee

        binding.tvTotal.text = "Total ${formatPrice(total)}"
    }

    /**
     * Navigates to ConfirmationFragment when Pay is pressed.
     */
    private fun setupPayButton() {
        binding.btnPay.setOnClickListener {
            val confirmationFragment = ConfirmationFragment()

            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, confirmationFragment)
                .addToBackStack("payment")
                .commit()
        }
    }

    /**
     * Formats a Double price to "$38,000" style string.
     */
    private fun formatPrice(price: Double): String {
        val formatter = NumberFormat.getNumberInstance(Locale.US)
        return "$${formatter.format(price.toLong())}"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}