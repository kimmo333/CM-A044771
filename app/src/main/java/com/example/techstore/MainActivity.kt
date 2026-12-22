package com.example.techstore

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.techstore.adapter.ProductAdapter
import com.example.techstore.network.RetrofitClient
import kotlinx.coroutines.launch
import android.content.Intent

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left + 24, systemBars.top + 24, systemBars.right + 24, systemBars.bottom + 24)
            insets
        }

        val rvProducts = findViewById<RecyclerView>(R.id.rvProducts)
        val etSearch = findViewById<EditText>(R.id.etSearch)
        val btnSearch = findViewById<Button>(R.id.btnSearch)
        val btnSmartphones = findViewById<Button>(R.id.btnSmartphones)
        val btnLaptops = findViewById<Button>(R.id.btnLaptops)
        val btnTablets = findViewById<Button>(R.id.btnTablets)

        adapter = ProductAdapter(emptyList()) { product ->
            val intent = Intent(this, ProductDetailActivity::class.java)
            intent.putExtra("PRODUCT", product)
            startActivity(intent)
        }

        rvProducts.layoutManager = LinearLayoutManager(this)
        rvProducts.adapter = adapter

        // Carregar smartphones por defeito ao abrir a app
        loadCategory("smartphones")

        btnSmartphones.setOnClickListener { loadCategory("smartphones") }
        btnLaptops.setOnClickListener { loadCategory("laptops") }
        btnTablets.setOnClickListener { loadCategory("tablets") }

        btnSearch.setOnClickListener {
            val query = etSearch.text.toString().trim()
            if (query.isNotEmpty()) {
                searchProducts(query)
            }
        }
    }

    private fun loadCategory(category: String) {
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.api.getProductsByCategory(category)
                adapter.updateList(response.products)
            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, "Erro ao carregar produtos", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun searchProducts(query: String) {
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.api.searchProducts(query)
                adapter.updateList(response.products)
            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, "Erro na pesquisa", Toast.LENGTH_SHORT).show()
            }
        }
    }
}