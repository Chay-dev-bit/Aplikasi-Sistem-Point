package com.example.applicationsystempoint.UI.Switchgame

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.applicationsystempoint.R

@Suppress("DEPRECATION")
class SwitchGameAdapter (
    private val onItemSelection: (SwitchGameUIModel) -> Unit
): ListAdapter<SwitchGameUIModel, SwitchGameAdapter.SwitchGameViewHolder>(
    object : DiffUtil.ItemCallback<SwitchGameUIModel>(){
        override fun areItemsTheSame(
            oldItem: SwitchGameUIModel,
            newItem: SwitchGameUIModel
        ): Boolean {
            return oldItem.id == newItem.id
        }
        override fun areContentsTheSame(
            oldItem: SwitchGameUIModel,
            newItem: SwitchGameUIModel
        ): Boolean {
            return oldItem == newItem
        }
    }
){
    private var currentSelectionPosition: Int = -1 // Gunakan -1 untuk tidak ada selection

    class SwitchGameViewHolder(
        val view: View
    ): RecyclerView.ViewHolder(view)

    fun SwitchGameViewHolder.bind(item: SwitchGameUIModel, position: Int){
        with(itemView){
            val tvTitle = findViewById<TextView>(R.id.tv_title)
            val tvDescription = findViewById<TextView>(R.id.tv_description)
            val ivSelection = findViewById<ImageView>(R.id.iv_select)
            val clItem = findViewById<ConstraintLayout>(R.id.cl_item)

            tvTitle.text = item.title
            tvDescription.text = item.description

            // PENTING: Set tampilan selection berdasarkan state saat ini
            ivSelection.visibility =
                if (item.isSelection)
                    View.VISIBLE
                else
                    View.INVISIBLE

            clItem.setOnClickListener {
                val clickedPosition = position

                // Jika item yang sama diklik, toggle selection
                if (currentSelectionPosition == clickedPosition) {
                    // Unselect item yang sama
                    getItem(clickedPosition).isSelection = false
                    currentSelectionPosition = -1
                    notifyItemChanged(clickedPosition)
                } else {
                    // Ada item lain yang dipilih sebelumnya
                    if (currentSelectionPosition != -1 && currentSelectionPosition < itemCount) {
                        getItem(currentSelectionPosition).isSelection = false
                        val previousPosition = currentSelectionPosition
                        notifyItemChanged(previousPosition)
                    }

                    // Select item baru
                    getItem(clickedPosition).isSelection = true
                    currentSelectionPosition = clickedPosition
                    notifyItemChanged(clickedPosition)
                }

                // Panggil listener
                onItemSelection(getItem(clickedPosition))
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SwitchGameViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_switch_game, parent, false)
        return SwitchGameViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: SwitchGameViewHolder, position: Int) {
        holder.bind(getItem(position), position)
    }

    // Method untuk clear selection dari luar adapter jika diperlukan
    fun clearSelection() {
        if (currentSelectionPosition != -1) {
            getItem(currentSelectionPosition).isSelection = false
            notifyItemChanged(currentSelectionPosition)
            currentSelectionPosition = -1
        }
    }
}