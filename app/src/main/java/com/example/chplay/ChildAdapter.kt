package com.example.chplay

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ChildAdapter(
    private val viewTypeStyle: Int,
    private val appList: List<AppModel>
) : RecyclerView.Adapter<ChildAdapter.AppViewHolder>() {

    inner class AppViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgIcon: ImageView = itemView.findViewById(R.id.imgAppIcon)
        val tvTitle: TextView = itemView.findViewById(R.id.tvAppTitle)
        val tvCategory: TextView = itemView.findViewById(R.id.tvCategory)
        val tvRating: TextView? = itemView.findViewById(R.id.tvRating)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AppViewHolder {
        val layoutId = if (viewTypeStyle == SectionModel.TYPE_VERTICAL) {
            R.layout.item_app_vertical
        } else {
            R.layout.item_app_horizontal
        }
        val view = LayoutInflater.from(parent.context).inflate(layoutId, parent, false)
        return AppViewHolder(view)
    }

    override fun onBindViewHolder(holder: AppViewHolder, position: Int) {
        val app = appList[position]
        holder.tvTitle.text = app.title
        holder.tvCategory.text = app.category
        holder.imgIcon.setImageResource(app.imageRes)

        // Nếu layout dọc thì set thêm rating
        if (viewTypeStyle == SectionModel.TYPE_VERTICAL) {
            holder.tvRating?.text = "${app.rating} ★"
        }
    }

    override fun getItemCount(): Int = appList.size
}