package com.example.chplay

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ParentAdapter(
    private val context: Context,
    private val sectionList: List<SectionModel>
) : RecyclerView.Adapter<ParentAdapter.SectionViewHolder>() {

    inner class SectionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvSectionTitle)
        val rvChild: RecyclerView = itemView.findViewById(R.id.rvChildApps)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SectionViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_section, parent, false)
        return SectionViewHolder(view)
    }

    override fun onBindViewHolder(holder: SectionViewHolder, position: Int) {
        val section = sectionList[position]
        holder.tvTitle.text = section.title

        // Setup Adapter cho Child RecyclerView
        val childAdapter = ChildAdapter(section.type, section.apps)
        holder.rvChild.adapter = childAdapter

        // Kiểm tra loại Section để set LayoutManager (Dọc hay Ngang)
        if (section.type == SectionModel.TYPE_VERTICAL) {
            // Dọc: Chặn scroll của con để nó cuộn theo cha (tuỳ chọn)
            // Trong trường hợp bài này, Suggested App vẫn là list dọc, ta dùng LinearLayoutManager
            holder.rvChild.layoutManager = LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false)
        } else {
            // Ngang: Horizontal Scroll
            holder.rvChild.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        }
    }

    override fun getItemCount(): Int = sectionList.size
}