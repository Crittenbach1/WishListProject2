package com.example.wishlist
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView



    class WishAdapter(private val wishes: MutableList<Wish>) : RecyclerView.Adapter<WishAdapter.ViewHolder>() {
        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val context = parent.context
            val v = LayoutInflater.from(parent.context).inflate(R.layout.wish_item, parent, false)
            return ViewHolder(v)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val wish = wishes[position]
            holder.nameTextView.text = wish.name
            holder.priceTextView.text = wish.price
            holder.URLTextView.text = wish.url
        }

        override fun getItemCount(): Int {
            return wishes.size
        }

        fun addWish(wish: Wish) {
            wishes.add(wish)
            notifyItemInserted(wishes.size - 1)
        }
        class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

            val nameTextView: TextView
            val priceTextView: TextView
            val URLTextView: TextView


            init {
                nameTextView = itemView.findViewById(R.id.nameTv)
                priceTextView = itemView.findViewById(R.id.priceTv)
                URLTextView = itemView.findViewById(R.id.URLTv)
            }
        }
    }
