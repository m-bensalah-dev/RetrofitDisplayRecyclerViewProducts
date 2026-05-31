package com.example.practiceapi

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide // Make sure to import Glide

class ProductAdapter(private val productList :List<Product>): RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    class ProductViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val title = itemView.findViewById<TextView>(R.id.myTitle)
        val price = itemView.findViewById<TextView>(R.id.myPrice)
        val description = itemView.findViewById<TextView>(R.id.myDescription)
        val image = itemView.findViewById<ImageView>(R.id.myImage)
    }

    override fun getItemCount(): Int {
        return productList.size
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int){
        val currentProduct = productList[position]

        holder.title.text = currentProduct.title
        // Fixed: Converted to String so the TextView doesn't crash
        holder.price.text = currentProduct.price.toString()
        holder.description.text = currentProduct.description

        // Glide implementation
        Glide.with(holder.itemView.context)
            .load(currentProduct.imageUrl)
            .into(holder.image)
    }
}