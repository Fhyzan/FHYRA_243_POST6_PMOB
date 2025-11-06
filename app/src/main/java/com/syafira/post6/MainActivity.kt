package com.syafira.post6

import android.app.AlertDialog
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.syafira.post6.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var postAdapter: PostAdapter
    private lateinit var storyAdapter: StoryAdapter
    private val postList = mutableListOf<Post>()
    private val storyList = mutableListOf<Story>()

    private var selectedImageUri: Uri? = null
    private var imgPreview: ImageView? = null

    // 🔹 Ambil gambar dari galeri
    private val pickImage =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            if (uri != null) {
                selectedImageUri = uri
                imgPreview?.setImageURI(uri)
            } else {
                Toast.makeText(this, "Tidak ada gambar dipilih", Toast.LENGTH_SHORT).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 🔸 Isi Story (contoh)
        storyList.add(Story("Syafira", R.drawable.story1))
        storyList.add(Story("Aulia", R.drawable.story2))
        storyList.add(Story("Nizam", R.drawable.story3))
        storyList.add(Story("Budi", R.drawable.story4))
        storyList.add(Story("Budi", R.drawable.story4))
        storyList.add(Story("Budi", R.drawable.story4))

        storyAdapter = StoryAdapter(this, storyList)
        binding.recyclerStories.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.recyclerStories.adapter = storyAdapter

        // 🔸 Setup Post RecyclerView
        postAdapter = PostAdapter(this, postList)
        binding.recyclerPosts.layoutManager = LinearLayoutManager(this)
        binding.recyclerPosts.adapter = postAdapter

        // 🔸 Tombol tambah postingan
        binding.btnAdd.setOnClickListener {
            showAddDialog()
        }
    }

    // 🔹 Dialog Tambah Post
    private fun showAddDialog() {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_post, null)
        val edtUsername = dialogView.findViewById<EditText>(R.id.edtUsername)
        val edtCaption = dialogView.findViewById<EditText>(R.id.edtCaption)
        val btnPilihGambar = dialogView.findViewById<Button>(R.id.btnPilihGambar)
        imgPreview = dialogView.findViewById(R.id.imgPreview)

        btnPilihGambar.setOnClickListener {
            pickImage.launch("image/*")
        }

        AlertDialog.Builder(this)
            .setTitle("Tambah Post")
            .setView(dialogView)
            .setPositiveButton("Simpan") { _, _ ->
                val username = edtUsername.text.toString()
                val caption = edtCaption.text.toString()

                if (username.isEmpty() || caption.isEmpty()) {
                    Toast.makeText(this, "Lengkapi semua data", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                if (selectedImageUri == null) {
                    Toast.makeText(this, "Pilih gambar terlebih dahulu", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                postList.add(Post(username, caption, imageUri = selectedImageUri))
                postAdapter.notifyItemInserted(postList.size - 1)
                Toast.makeText(this, "Post ditambahkan!", Toast.LENGTH_SHORT).show()
                selectedImageUri = null
            }
            .setNegativeButton("Batal", null)
            .show()
    }
}
