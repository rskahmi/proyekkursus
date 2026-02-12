package com.example.proyekkursus

import VideoItem
import android.content.Context
import android.media.MediaMetadataRetriever
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class VideoAdapter(
    private val context: Context,
    private val videoList: List<VideoItem>,
    private val onItemClick: (VideoItem) -> Unit
) : RecyclerView.Adapter<VideoAdapter.VideoViewHolder>() {

    inner class VideoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgThumb: ImageView = itemView.findViewById(R.id.imgThumbnail)
        val txtTitle: TextView = itemView.findViewById(R.id.txtTitle)
        val txtDuration: TextView = itemView.findViewById(R.id.txtDuration)
        val txtDeskripsi: TextView = itemView.findViewById(R.id.txtDeskripsi)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VideoViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_video, parent, false)
        return VideoViewHolder(view)
    }

    override fun getItemCount(): Int = videoList.size

    override fun onBindViewHolder(holder: VideoViewHolder, position: Int) {
        val item = videoList[position]
        holder.imgThumb.setImageResource(item.thumbnailResId)
        holder.txtTitle.text = item.title
        holder.txtDeskripsi.text = item.description

        // Durasi video dari resource
        holder.txtDuration.text = "Durasi: 03:00 Seconds"

        holder.itemView.setOnClickListener { onItemClick(item) }
    }
}

