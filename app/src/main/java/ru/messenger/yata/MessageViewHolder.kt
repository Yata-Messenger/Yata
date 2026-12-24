package ru.messenger.yata

import android.view.LayoutInflater
import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MessageViewHolder(view: View) : RecyclerView.ViewHolder(view) {
    private val textView: TextView = view.findViewById(R.id.tvMessageText)
    private val timeView: TextView = view.findViewById(R.id.tvMessageTime)

    fun bind(message: Message) {
        textView.text = message.text
        timeView.text = message.time
    }
}