package com.syafira.post6

import android.net.Uri

data class Post(
    var username: String,
    var caption: String,
    var imageUri: Uri? = null,     // kalau gambar dari galeri
    var imageResId: Int? = null    // kalau gambar dari drawable (opsional)
)
