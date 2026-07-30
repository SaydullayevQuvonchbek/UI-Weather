package com.mohirdev.weatherapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.mohirdev.weatherapp.R
import com.mohirdev.weatherapp.model.CityWeather

class CityAdapter(
    private val items: List<CityWeather>,
    private val onCitySelected: (CityWeather) -> Unit
) : RecyclerView.Adapter<CityAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvCityName: TextView = view.findViewById(R.id.tvCityName)
        val tvCityCondition: TextView = view.findViewById(R.id.tvCityCondition)
        val tvCityTemp: TextView = view.findViewById(R.id.tvCityTemp)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_city, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.tvCityName.text = item.name
        holder.tvCityCondition.text = "${item.condition} | ${item.highLow}"
        holder.tvCityTemp.text = item.temperature
        holder.itemView.setOnClickListener {
            onCitySelected(item)
        }
    }

    override fun getItemCount() = items.size
}
