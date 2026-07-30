package com.mohirdev.weatherapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.mohirdev.weatherapp.R
import com.mohirdev.weatherapp.model.WeeklyForecast

class WeeklyForecastAdapter(
    private val items: List<WeeklyForecast>
) : RecyclerView.Adapter<WeeklyForecastAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvDay: TextView = view.findViewById(R.id.tvDay)
        val ivIcon: ImageView = view.findViewById(R.id.ivIcon)
        val tvMinTemp: TextView = view.findViewById(R.id.tvMinTemp)
        val tvMaxTemp: TextView = view.findViewById(R.id.tvMaxTemp)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_weekly_forecast, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.tvDay.text = item.day
        holder.ivIcon.setImageResource(item.iconRes)
        holder.tvMinTemp.text = item.minTemp
        holder.tvMaxTemp.text = item.maxTemp
    }

    override fun getItemCount() = items.size
}
