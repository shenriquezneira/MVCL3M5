package com.example.mvcl3m5

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mvcl3m5.Controller.Controller
import com.example.mvcl3m5.databinding.ActivityMainBinding

private lateinit var binding: ActivityMainBinding
private lateinit var controller: Controller

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        controller = Controller()

        binding.btnDonate.setOnClickListener {
            val amount = binding.editTextDonacion.text.toString()
            val success = controller.saveDonation(amount)
            if (success) {
                updateTotal()
                binding.editTextDonacion.text.clear()
            }
            else {
                binding.editTextDonacion.error = "Ingrese una donacion valida"
            }
        }

    }

    fun updateTotal() {
        val total = controller.totalDonation()
        binding.textViewTotal.text = "total donado $total"

    }

}