package com.example.facerecognitionapp

import android.app.AlertDialog
import android.graphics.BitmapFactory
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.io.File

class GalleryPagerAdapter(
    private val items: MutableList<GalleryItem>,
    private val onDelete: () -> Unit
) : RecyclerView.Adapter<GalleryPagerAdapter.PageViewHolder>() {

    class PageViewHolder(
        itemView: View
    ) : RecyclerView.ViewHolder(itemView) {

        val imageView: ImageView =
            itemView.findViewById(R.id.imageView)

        val textPerson: TextView =
            itemView.findViewById(R.id.textPerson)

        val btnDelete: ImageButton =
            itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PageViewHolder {

        val view =
            LayoutInflater.from(parent.context)
                .inflate(
                    R.layout.page_gallery,
                    parent,
                    false
                )

        return PageViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: PageViewHolder,
        position: Int
    ) {

        val item = items[position]

        holder.textPerson.text =
            item.personName

        val bitmap =
            BitmapFactory.decodeFile(
                item.imagePath
            )

        holder.imageView.setImageBitmap(
            bitmap
        )

        holder.btnDelete.setOnClickListener {

            AlertDialog.Builder(
                holder.itemView.context
            )
                .setTitle("Delete")
                .setMessage(
                    "Delete this image?"
                )
                .setPositiveButton("Yes") { _, _ ->

                    val file =
                        File(item.imagePath)

                    if (file.exists()) {
                        file.delete()
                    }

                    items.removeAt(position)

                    notifyDataSetChanged()

                    onDelete()
                }
                .setNegativeButton(
                    "No",
                    null
                )
                .show()
        }
    }

    override fun getItemCount() =
        items.size
}