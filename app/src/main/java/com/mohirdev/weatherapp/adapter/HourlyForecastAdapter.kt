package com.mohirdev.weatherapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.mohirdev.weatherapp.R
import com.mohirdev.weatherapp.model.HourlyForecast

class HourlyForecastAdapter(
    private val items: List<HourlyForecast>,
    private val onItemClick: (HourlyForecast) -> Unit
) : RecyclerView.Adapter<HourlyForecastAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val llHourlyCard: LinearLayout = view.findViewById(R.id.llHourlyCard)
        val tvTime: TextView = view.findViewById(R.id.tvTime)
        val ivIcon: ImageView = view.findViewById(R.id.ivIcon)
        val tvRainChance: TextView = view.findViewById(R.id.tvRainChance)
        val tvTemp: TextView = view.findViewById(R.id.tvTemp)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_hourly_forecast, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.tvTime.text = item.time
        holder.ivIcon.setImageResource(item.iconRes)
        holder.tvTemp.text = item.temp

        if (item.rainChance != null) {
            holder.tvRainChance.visibility = View.VISIBLE
            holder.tvRainChance.text = item.rainChance
        } else {
            holder.tvRainChance.visibility = View.GONE
        }

        if (item.isSelected) {
            holder.llHourlyCard.setBackgroundResource(R.drawable.bg_hourly_active)
        } else {
            holder.llHourlyCard.setBackgroundResource(R.drawable.bg_hourly_inactive)
        }

        holder.itemView.setOnClickListener {
            items.forEach { it.isSelected = false }
            item.isSelected = true
            notifyDataSetChanged()
            onItemClick(item)
        }
    }

    override fun getItemCount() = items.size
}
