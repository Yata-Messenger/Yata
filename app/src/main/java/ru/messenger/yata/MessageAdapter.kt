package ru.messenger.yata

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class MessageAdapter(private val messages: List<Message>) :
    RecyclerView.Adapter<MessageViewHolder>() {

        companion object {
            private const val TYPE_INCOMING = 0
            private const val TYPE_OUTCOMING = 1
        }

    override fun getItemViewType(position: Int): Int {
        return if (messages[position].isIncoming) {
            TYPE_INCOMING
        } else {
            TYPE_OUTCOMING
        }
    }

    override fun getItemCount(): Int = messages.size

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MessageViewHolder {
        val layoutRes = when (viewType) {
            TYPE_INCOMING -> R.layout.item_message_incoming
            TYPE_OUTCOMING -> R.layout.item_message_outcoming
            else -> throw IllegalArgumentException("Unknown viewtype")
        }
        val view = LayoutInflater.from(parent.context).inflate(layoutRes, parent, false)
        return MessageViewHolder(view)
    }

    override fun onBindViewHolder(holder: MessageViewHolder, position: Int) {
        holder.bind(messages[position])
    }


}