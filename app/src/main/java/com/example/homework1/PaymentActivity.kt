package com.example.homework1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.text.NumberFormat
import java.util.Locale

class PaymentActivity : AppCompatActivity() {

    private var baseCarPrice: Double = 0.0
    private var currentShippingCost: Double = 0.0
    private val EXPRESS_SHIPPING_COST = 1700.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainPayment)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Get data from intent
        val carName = intent.getStringExtra("CAR_NAME") ?: "Unknown Car"
        val originalPrice = intent.getDoubleExtra("CAR_PRICE", 0.0)
        val imageResId = intent.getIntExtra("CAR_IMAGE_RES_ID", R.drawable.car_bmw)

        // Initialize Views
        val ivItemCar = findViewById<ImageView>(R.id.ivItemCar)
        val tvItemName = findViewById<TextView>(R.id.tvItemName)
        val tvItemPrice = findViewById<TextView>(R.id.tvItemPrice)
        val tvTotalPrice = findViewById<TextView>(R.id.tvTotalPrice)
        val btnPay = findViewById<Button>(R.id.btnPay)

        val llShippingStandard = findViewById<RelativeLayout>(R.id.llShippingStandard)
        val rbStandard = findViewById<RadioButton>(R.id.rbStandard)
        val llShippingExpress = findViewById<RelativeLayout>(R.id.llShippingExpress)
        val rbExpress = findViewById<RadioButton>(R.id.rbExpress)

        // Set car details
        ivItemCar.setImageResource(imageResId)
        tvItemName.text = carName
        tvItemPrice.text = formatCurrency(originalPrice)

        // Apply 5% discount automatically
        baseCarPrice = originalPrice - (originalPrice * 0.05)
        
        // Listen for Custom Shipping Options
        llShippingStandard.setOnClickListener {
            // Update Selected States
            rbStandard.isChecked = true
            rbExpress.isChecked = false
            llShippingStandard.setBackgroundResource(R.drawable.bg_shipping_selected)
            llShippingExpress.setBackgroundResource(R.drawable.bg_shipping_unselected)
            
            // Calculate Logic
            currentShippingCost = 0.0
            updateTotalPrice(tvTotalPrice)
        }

        llShippingExpress.setOnClickListener {
            // Update Selected States
            rbStandard.isChecked = false
            rbExpress.isChecked = true
            llShippingStandard.setBackgroundResource(R.drawable.bg_shipping_unselected)
            llShippingExpress.setBackgroundResource(R.drawable.bg_shipping_selected)
            
            // Calculate Logic
            currentShippingCost = EXPRESS_SHIPPING_COST
            updateTotalPrice(tvTotalPrice)
        }

        // Initial Calculation (Set Standard Shipping as default state)
        llShippingStandard.performClick()

        // Pay Button
        btnPay.setOnClickListener {
            val intent = Intent(this, SuccessActivity::class.java)
            startActivity(intent)
        }
    }

    private fun updateTotalPrice(tvTotal: TextView) {
        val finalPrice = baseCarPrice + currentShippingCost
        tvTotal.text = formatCurrency(finalPrice)
    }

    private fun formatCurrency(amount: Double): String {
        val format = NumberFormat.getCurrencyInstance(Locale.US)
        format.maximumFractionDigits = 0
        return format.format(amount)
    }
}
