package com.example.wishlist

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.EditText
import android.widget.Button
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private lateinit var adapter: WishAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val nameEditText = findViewById<EditText>(R.id.nameInput)
        val priceEditText = findViewById<EditText>(R.id.PriceInput)
        val urlEditText = findViewById<EditText>(R.id.UrlInput)
        val submitButton = findViewById<Button>(R.id.button)
        val list = findViewById<RecyclerView>(R.id.wishListRv)

        adapter = WishAdapter(mutableListOf())
        list.layoutManager = LinearLayoutManager(this)
        list.adapter = adapter

        submitButton.setOnClickListener {
            android.widget.Toast.makeText(this, "Add clicked", android.widget.Toast.LENGTH_SHORT).show()

            val name  = nameEditText.text.toString().trim()
            val price = priceEditText.text.toString().trim()
            val url   = urlEditText.text.toString().trim()

            if (name.isNotEmpty() && price.isNotEmpty() && url.isNotEmpty()) {
                adapter.addWish(Wish(name, price, url))
                nameEditText.text.clear(); priceEditText.text.clear(); urlEditText.text.clear()
            }
        }





        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}