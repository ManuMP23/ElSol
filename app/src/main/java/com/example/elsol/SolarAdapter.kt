package com.example.elsol

import android.app.AlertDialog
import android.view.LayoutInflater
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

data class SolarItem(val imageRes: Int, var title: String)

class SolarAdapter(private val items: MutableList<SolarItem>) :
    RecyclerView.Adapter<SolarAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.imageView)
        val title: TextView = view.findViewById(R.id.textViewTitle)
        val menuButton: ImageButton = view.findViewById(R.id.btnMenu)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_solar, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.image.setImageResource(item.imageRes)
        holder.title.text = item.title

        holder.menuButton.setOnClickListener { v ->
            showPopupMenu(v, position)
        }
    }

    private fun showPopupMenu(view: View, position: Int) {
        val popup = PopupMenu(view.context, view)
        val inflater: MenuInflater = popup.menuInflater
        inflater.inflate(R.menu.item_menu, popup.menu)

        popup.setOnMenuItemClickListener { menuItem: MenuItem ->
            when (menuItem.itemId) {
                R.id.action_rename -> renameItem(view, position)
                R.id.action_copy -> copyItem(position)
                R.id.action_cut -> moveItem(position)
                R.id.action_delete -> deleteItem(position)
                R.id.action_move -> moveItem(position)
            }
            true
        }
        popup.show()
    }

    private fun renameItem(view: View, position: Int) {
        val editText = EditText(view.context)
        editText.setText(items[position].title)

        AlertDialog.Builder(view.context)
            .setTitle("Renombrar")
            .setView(editText)
            .setPositiveButton("Guardar") { _, _ ->
                items[position].title = editText.text.toString()
                notifyItemChanged(position)
                Toast.makeText(view.context, "Renombrado", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun copyItem(position: Int) {
        val item = items[position]
        val newItem = item.copy(title = "${item.title} (copia)")
        items.add(position + 1, newItem)
        notifyItemInserted(position + 1)
    }

    private fun deleteItem(position: Int) {
        items.removeAt(position)
        notifyItemRemoved(position)
    }

    private fun moveItem(position: Int) {
        if (position < items.size - 1) {
            val item = items.removeAt(position)
            items.add(position + 1, item)
            notifyItemMoved(position, position + 1)
        } else {
            Toast.makeText(
                null,
                "No se puede mover más abajo",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun getItemCount() = items.size
}
