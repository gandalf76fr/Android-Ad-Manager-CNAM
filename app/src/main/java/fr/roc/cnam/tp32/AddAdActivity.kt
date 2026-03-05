package fr.roc.cnam.tp32

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import fr.roc.cnam.tp32.databinding.ActivityAddAdBinding

class AddAdActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddAdBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Initialisation correcte du ViewBinding
        binding = ActivityAddAdBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // LIGNE 14 CORRIGÉE : On utilise binding.root au lieu de findViewById(R.id.main)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnAddAd.setOnClickListener {
            val title = binding.etAdTitle.text.toString()
            val description = binding.etAdDescription.text.toString()
            val price = binding.etAdPrice.text.toString().toFloatOrNull() ?: 0f
            val location = binding.etAdLocation.text.toString()
            val imageUrl = binding.etAdImageUrl.text.toString()

            val newAd = Ad(System.currentTimeMillis().toInt(), title, description, price, location, imageUrl)

            val resultIntent = Intent()
            resultIntent.putExtra("NEW_AD", newAd)
            setResult(RESULT_OK, resultIntent)
            finish()
        }
    }
}