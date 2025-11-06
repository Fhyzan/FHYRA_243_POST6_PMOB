package com.syafira.post6

import android.app.AlertDialog
import android.content.Context
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.recyclerview.widget.RecyclerView

class PostAdapter(
    private val context: Context,
    private val postList: MutableList<Post>
) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    inner class PostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgPost: ImageView = itemView.findViewById(R.id.imgPost)
        val tvUsername: TextView = itemView.findViewById(R.id.tvUsername)
        val tvCaption: TextView = itemView.findViewById(R.id.tvCaption)
        val btnEdit: Button = itemView.findViewById(R.id.btnEdit)
        val btnDelete: Button = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = postList[position]

        holder.tvUsername.text = post.username
        holder.tvCaption.text = post.caption

        // tampilkan gambar dari galeri atau dari drawable
        if (post.imageUri != null) {
            holder.imgPost.setImageURI(post.imageUri)
        } else {
            holder.imgPost.setImageResource(post.imageResId ?: R.drawable.ic_launcher_background)
        }

        holder.btnEdit.setOnClickListener { editPost(position) }
        holder.btnDelete.setOnClickListener { deletePost(position) }
    }

    override fun getItemCount(): Int = postList.size

    private fun editPost(position: Int) {
        val post = postList[position]
        val dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_edit_post, null)
        val edtUsername = dialogView.findViewById<EditText>(R.id.edtUsername)
        val edtCaption = dialogView.findViewById<EditText>(R.id.edtCaption)

        edtUsername.setText(post.username)
        edtCaption.setText(post.caption)

        AlertDialog.Builder(context)
            .setTitle("Edit Post")
            .setView(dialogView)
            .setPositiveButton("Simpan") { _, _ ->
                post.username = edtUsername.text.toString()
                post.caption = edtCaption.text.toString()
                notifyItemChanged(position)
                Toast.makeText(context, "Post diperbarui", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun deletePost(position: Int) {
        val name = postList[position].username
        postList.removeAt(position)
        notifyItemRemoved(position)
        Toast.makeText(context, "Hapus $name", Toast.LENGTH_SHORT).show()
    }
}