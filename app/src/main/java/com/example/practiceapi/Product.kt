package com.example.practiceapi

import com.google.gson.annotations.SerializedName

data class Product(
    val title: String,
    val price: Double,
    val description: String,
    @SerializedName("image") val imageUrl: String
)