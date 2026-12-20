package com.example.jsonlab18

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AccountAdapter(private var items: List<Account>) :
    RecyclerView.Adapter<AccountAdapter.VH>() {

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val owner: TextView = view.findViewById(R.id.tvOwner)
        val balance: TextView = view.findViewById(R.id.tvBalance)
        val bank: TextView = view.findViewById(R.id.tvBank)
        val cards: TextView = view.findViewById(R.id.tvCards)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_account, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.owner.text = item.owner
        holder.balance.text = item.balance.toString()
        holder.bank.text = item.bank.name
        holder.cards.text = holder.itemView.context.getString(R.string.cards_count, item.cards.size)
    }

    override fun getItemCount(): Int = items.size

    fun submitList(newItems: List<Account>) {
        items = newItems
        notifyDataSetChanged()
    }
}
