package fr.roc.cnam.tp32

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import fr.roc.cnam.tp32.databinding.ActivityDetailAdBinding

class DetailAdActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailAdBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Initialisation du ViewBinding
        binding = ActivityDetailAdBinding.inflate(layoutInflater)
        setContentView(binding.root)

        enableEdgeToEdge()
        setupEdgeToEdge()

        // 2. Récupération de l'objet Ad envoyé par l'Adapter
        // On utilise "as? Ad" pour une conversion sécurisée
        val ad = intent.getSerializableExtra("AD_DETAILS") as? Ad

        if (ad != null) {
            // 3. Remplissage des champs textuels
            binding.tvDetailTitle.text = ad.title
            binding.tvDetailPrice.text = "${ad.price} €"
            binding.tvDetailLocation.text = ad.location
            binding.tvDetailDescription.text = ad.description

            // 4. Utilisation de la tâche partagée pour l'image (Question 4)
            if (ad.imageUrl.isNotEmpty()) {
                DownloadImageTask(binding.ivDetailImage).execute(ad.imageUrl)
            }
        }
    }

    private fun setupEdgeToEdge() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}