package com.example.proyekkursus

import ExerciseItem
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ExerciseAdapter(
    private val context: Context,
    private val list: List<ExerciseItem>,
    private val onClick: (ExerciseItem) -> Unit
) : RecyclerView.Adapter<ExerciseAdapter.ExerciseViewHolder>() {

    inner class ExerciseViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.imgExercise)
        val title: TextView = view.findViewById(R.id.txtExerciseTitle)
        val desc: TextView = view.findViewById(R.id.txtExerciseDesc)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExerciseViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_exercise, parent, false)
        return ExerciseViewHolder(view)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ExerciseViewHolder, position: Int) {
        val item = list[position]
        holder.img.setImageResource(item.imageResId)
        holder.title.text = item.title
        holder.desc.text = item.description

        holder.itemView.setOnClickListener { onClick(item) }
    }
}
