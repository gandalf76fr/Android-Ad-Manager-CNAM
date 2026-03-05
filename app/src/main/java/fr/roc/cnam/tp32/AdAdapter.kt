package fr.roc.cnam.tp32

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import fr.roc.cnam.tp32.databinding.ItemAdBinding

interface OnAdDeletedListener {
    fun onAdDeleteRequested(adId: Int, position: Int)
}

class AdAdapter(
    private val ads: MutableList<Ad>,
    private val deleteListener: OnAdDeletedListener
) : RecyclerView.Adapter<AdAdapter.AdViewHolder>() {

    class AdViewHolder(val binding: ItemAdBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AdViewHolder {
        val binding = ItemAdBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return AdViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AdViewHolder, position: Int) {
        val currentAd = ads[position]

        // Mapping des données (ViewBinding)
        holder.binding.tvAdTitle.text = currentAd.title
        holder.binding.tvAdPrice.text = "${currentAd.price} €"
        holder.binding.tvAdLocation.text = currentAd.location
        holder.binding.ivAdImage.setImageResource(R.mipmap.ic_launcher)

        if (currentAd.imageUrl.isNotEmpty()) {
            DownloadImageTask(holder.binding.ivAdImage).execute(currentAd.imageUrl)
        }

        // Clic pour détails (Question 5)
        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, DetailAdActivity::class.java)
            intent.putExtra("AD_DETAILS", currentAd)
            holder.itemView.context.startActivity(intent)
        }

        // Clic pour suppression (Question 5 & 6)
        holder.binding.btnDelete.setOnClickListener {
            val currentPos = holder.bindingAdapterPosition
            if (currentPos != RecyclerView.NO_POSITION) {
                deleteListener.onAdDeleteRequested(ads[currentPos].id, currentPos)
            }
        }
    }

    override fun getItemCount(): Int = ads.size
}