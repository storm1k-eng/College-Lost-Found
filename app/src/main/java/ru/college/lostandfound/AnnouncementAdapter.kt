package ru.college.lostandfound

import android.app.AlertDialog
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import ru.college.lostandfound.Announcement
import ru.college.lostandfound.R

class AnnouncementAdapter(
    private val onStatusChanged: (String) -> Unit,
    private val onListUpdated: (Int) -> Unit
) : RecyclerView.Adapter<AnnouncementAdapter.ViewHolder>() {

    private var allItems: List<Announcement> = emptyList()
    private var displayItems: MutableList<Announcement> = mutableListOf()
    private var currentMode: String = "ALL"

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvType: TextView = view.findViewById(R.id.tvType)
        val tvTitle: TextView = view.findViewById(R.id.tvTitle)
        val tvPlace: TextView = view.findViewById(R.id.tvPlace)
        val tvStatus: TextView = view.findViewById(R.id.tvStatus)
        val btnMarkReturned: Button = view.findViewById(R.id.btnMarkReturned)
    }

    fun setData(items: List<Announcement>) {
        allItems = items
        filterList(currentMode)
    }

    fun filterList(mode: String) {
        currentMode = mode
        displayItems = when (mode) {
            "ACTIVE" -> allItems.filter { !it.isReturned }.toMutableList()
            "RETURNED" -> allItems.filter { it.isReturned }.toMutableList()
            else -> allItems.toMutableList()
        }
        notifyDataSetChanged()
        onListUpdated(displayItems.size)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_announcement, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = displayItems[position]

        holder.tvType.text = item.type
        holder.tvTitle.text = item.title
        holder.tvPlace.text = "Место: ${item.place}"

        if (item.isReturned) {
            holder.tvStatus.visibility = View.VISIBLE
            holder.btnMarkReturned.visibility = View.GONE
            holder.tvTitle.alpha = 0.5f
        } else {
            holder.tvStatus.visibility = View.GONE
            holder.btnMarkReturned.visibility = View.VISIBLE
            holder.tvTitle.alpha = 1.0f

            holder.btnMarkReturned.setOnClickListener {
                AlertDialog.Builder(holder.itemView.context)
                    .setTitle("Подтверждение")
                    .setMessage("Вы уверены, что хотите отметить вещь как возвращённую?")
                    .setPositiveButton("Подтвердить") { _, _ ->
                        val id = item.id
                        onStatusChanged(id)

                        val updatedItem = allItems.find { it.id == id }
                        updatedItem?.isReturned = true

                        filterList(currentMode)
                    }
                    .setNegativeButton("Отмена", null)
                    .show()
            }
        }
    }

    override fun getItemCount() = displayItems.size
}