package com.fake.cheapsharkapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.fake.cheapsharkapp.network.GameDeal

class GameDealAdapter(private val deals: List<GameDeal>) :
    RecyclerView.Adapter<GameDealAdapter.DealViewHolder>() {

    class DealViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val thumb: ImageView = itemView.findViewById(R.id.gameThumb)
        val info: TextView = itemView.findViewById(R.id.gameInfo)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DealViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_game_deal, parent, false)
        return DealViewHolder(view)
    }

    override fun onBindViewHolder(holder: DealViewHolder, position: Int) {
        val deal = deals[position]
        holder.info.text = "${deal.title}\n${deal.salePrice} (was ${deal.normalPrice})"
        Glide.with(holder.itemView)
            .load(deal.thumb)
            .into(holder.thumb)
    }

    override fun getItemCount(): Int = deals.size
}