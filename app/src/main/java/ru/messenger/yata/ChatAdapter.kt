package ru.messenger.yata

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class ChatAdapter(
    private val chats: List<Chat>
) : RecyclerView.Adapter<ChatViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.chat_item, parent, false)
        return ChatViewHolder(view)
    }

    override fun onBindViewHolder(holder: ChatViewHolder, position: Int) {
        holder.bind(chats[position])

        val chat = chats[position]

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val chatIntent = Intent(context, ChatActivity::class.java).apply {
                putExtra("CHAT_ID", chat.id)
                putExtra("CHAT_NAME", chat.chatName)
                putExtra("CHAT_AVATAR", chat.avatarUrl)
            }
            context.startActivity(chatIntent)
        }
    }

    override fun getItemCount(): Int {
        return chats.size
    }
}