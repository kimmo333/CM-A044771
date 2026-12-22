package com.example.techstore

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.example.techstore.model.Product

class ProductDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_product_detail)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left + 32, systemBars.top + 32, systemBars.right + 32, systemBars.bottom + 32)
            insets
        }

        val product = intent.getSerializableExtra("PRODUCT") as? Product

        val imgProduct = findViewById<ImageView>(R.id.imgDetailProduct)
        val tvTitle = findViewById<TextView>(R.id.tvDetailTitle)
        val tvBrand = findViewById<TextView>(R.id.tvDetailBrand)
        val tvPrice = findViewById<TextView>(R.id.tvDetailPrice)
        val tvRating = findViewById<TextView>(R.id.tvDetailRating)
        val tvDescription = findViewById<TextView>(R.id.tvDetailDescription)
        val btnAddToCart = findViewById<Button>(R.id.btnAddToCart)
        val btnFavorite = findViewById<Button>(R.id.btnFavorite)

        if (product != null) {
            tvTitle.text = product.title
            tvBrand.text = "Marca: ${product.brand ?: "N/A"} | Categoria: ${product.category}"
            tvPrice.text = String.format("%.2f €", product.price)
            tvRating.text = "Avaliação: ${product.rating} / 5.0"
            tvDescription.text = product.description

            Glide.with(this)
                .load(product.thumbnail)
                .into(imgProduct)

            btnAddToCart.setOnClickListener {
                Toast.makeText(this, "${product.title} adicionado ao carrinho!", Toast.LENGTH_SHORT).show()
            }

            btnFavorite.setOnClickListener {
                Toast.makeText(this, "${product.title} marcado como favorito!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}