package ru.college.lostandfound

import android.app.AlertDialog
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AnnouncementAdapter(
    private var items: MutableList<Announcement>,
    private val onStatusChanged: (String) -> Unit
) : RecyclerView.Adapter<AnnouncementAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvType: TextView = view.findViewById(R.id.tvType)
        val tvTitle: TextView = view.findViewById(R.id.tvTitle)
        val tvPlace: TextView = view.findViewById(R.id.tvPlace)
        val tvStatus: TextView = view.findViewById(R.id.tvStatus)
        val btnMarkReturned: Button = view.findViewById(R.id.btnMarkReturned)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_announcment, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]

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
                        item.isReturned = true
                        notifyItemChanged(position)
                        onStatusChanged(item.id)
                    }
                    .setNegativeButton("Отмена", null)
                    .show()
            }
        }
    }

    override fun getItemCount() = items.size
}