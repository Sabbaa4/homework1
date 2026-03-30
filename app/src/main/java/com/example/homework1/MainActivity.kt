package com.example.homework1

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val cardBmw = findViewById<LinearLayout>(R.id.cardBmw)
        val cardMercedes = findViewById<LinearLayout>(R.id.cardMercedes)
        val cardPorsche = findViewById<LinearLayout>(R.id.cardPorsche)
        val cardFerrari = findViewById<LinearLayout>(R.id.cardFerrari)

        // Set click listeners for each car card
        cardBmw.setOnClickListener {
            navigateToPayment(
                name = "BMW M3 (F80 generation)",
                price = 38000.0,
                imageResId = R.drawable.car_bmw
            )
        }

        cardMercedes.setOnClickListener {
            navigateToPayment(
                name = "Mercedes-Benz CLA-Class\n(Second Generation)",
                price = 46400.0,
                imageResId = R.drawable.car_mercedes
            )
        }

        cardPorsche.setOnClickListener {
            navigateToPayment(
                name = "Porsche 911 GT3 RS\n(991.1 Generation)",
                price = 189000.0,
                imageResId = R.drawable.car_porsche
            )
        }

        cardFerrari.setOnClickListener {
            navigateToPayment(
                name = "Ferrari 488 Spider",
                price = 260000.0,
                imageResId = R.drawable.car_ferrari
            )
        }
    }

    /**
     * Helper function to navigate to the Payment Activity.
     * Uses Intent to pass the car's title, price, and image resource.
     */
    private fun navigateToPayment(name: String, price: Double, imageResId: Int) {
        val intent = Intent(this, PaymentActivity::class.java).apply {
            // Passing data to the next activity
            putExtra("CAR_NAME", name)
            putExtra("CAR_PRICE", price)
            putExtra("CAR_IMAGE_RES_ID", imageResId)
        }
        startActivity(intent)
    }
}