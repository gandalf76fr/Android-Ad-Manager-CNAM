package fr.roc.cnam.tp32

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import fr.roc.cnam.tp32.databinding.ActivityMainBinding
import org.json.JSONArray

/**
 * Activité principale gérant l'IHM et coordonnant les actions via le Repository.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val ads = mutableListOf<Ad>()
    private lateinit var adapter: AdAdapter
    private val repository = AdRepository()

    // Launcher pour l'ajout d'annonce (Question 3 & 6)
    private val addAdLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            val newAd = result.data?.getSerializableExtra("NEW_AD") as? Ad
            // Utilisation de la syntaxe lambda traînante
            newAd?.let { ad ->
                ActionTask { repository.addAd(ad) }.execute()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        enableEdgeToEdge()
        setupEdgeToEdge()

        // Initialisation de l'Adapter (Question 2 & 5)
        adapter = AdAdapter(ads, object : OnAdDeletedListener {
            override fun onAdDeleteRequested(adId: Int, position: Int) {
                // Ici on passe la position, puis la lambda
                ActionTask(position) { repository.deleteAd(adId) }.execute()
            }
        })

        binding.rvAds.adapter = adapter
        binding.rvAds.layoutManager = LinearLayoutManager(this)

        // Chargement initial (Question 4)
        FetchTask().execute()

        // --- ÉCOUTEURS DE BOUTONS ---
        binding.btnGoToAdd.setOnClickListener {
            addAdLauncher.launch(Intent(this, AddAdActivity::class.java))
        }

        binding.btnLoadREST.setOnClickListener { FetchTask().execute() }

        binding.btnClearAll.setOnClickListener {
            ActionTask { repository.clearAll() }.execute()
        }

        binding.btnSeedData.setOnClickListener { SeedTask().execute() }
    }

    /**
     * Tâche générique pour les actions CRUD (Create, Update, Delete).
     *
     */
    private inner class ActionTask(
        val position: Int = -1,
        val action: () -> Boolean // La lambda est maintenant en dernier
    ) : android.os.AsyncTask<Unit, Unit, Boolean>() {

        override fun onPreExecute() { binding.progressBar.visibility = View.VISIBLE }

        override fun doInBackground(vararg p: Unit?): Boolean = action()

        override fun onPostExecute(success: Boolean) {
            binding.progressBar.visibility = View.GONE
            if (success) {
                if (position != -1) {
                    ads.removeAt(position)
                    adapter.notifyItemRemoved(position)
                } else {
                    FetchTask().execute() // Rafraîchissement global pour Add ou Clear
                }
            } else {
                Toast.makeText(this@MainActivity, "Échec de l'opération réseau", Toast.LENGTH_SHORT).show()
            }
        }
    }

    /**
     * Tâche dédiée à la récupération des données (GET).
     */
    private inner class FetchTask : android.os.AsyncTask<Unit, Unit, List<Ad>?>() {
        override fun onPreExecute() {
            binding.progressBar.visibility = View.VISIBLE
            binding.tvAdError.visibility = View.GONE
        }
        override fun doInBackground(vararg p: Unit?): List<Ad>? = repository.fetchAds()
        override fun onPostExecute(result: List<Ad>?) {
            binding.progressBar.visibility = View.GONE
            if (result != null) {
                ads.clear()
                ads.addAll(result)
                adapter.notifyDataSetChanged()
            } else {
                binding.tvAdError.visibility = View.VISIBLE
            }
        }
    }

    /**
     * Tâche de réinitialisation via JSON local (Question 6).
     */
    private inner class SeedTask : android.os.AsyncTask<Unit, Unit, Boolean>() {
        override fun onPreExecute() { binding.progressBar.visibility = View.VISIBLE }
        override fun doInBackground(vararg p: Unit?): Boolean {
            repository.clearAll()
            val jsonString = assets.open("mock_ads.json").bufferedReader().use { it.readText() }
            val jsonArray = JSONArray(jsonString)
            for (i in 0 until jsonArray.length()) {
                val item = jsonArray.getJSONObject(i)
                val ad = Ad(0, item.getString("title"), item.getString("description"),
                    item.getDouble("price").toFloat(), item.getString("location"), item.getString("imageUrl"))
                repository.addAd(ad)
            }
            return true
        }
        override fun onPostExecute(s: Boolean) {
            binding.progressBar.visibility = View.GONE
            FetchTask().execute()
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