package ru.messenger.yata

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.CenterCrop
import com.bumptech.glide.load.resource.bitmap.CircleCrop
import com.bumptech.glide.load.resource.bitmap.RoundedCorners

class ChatViewHolder(chatView: View) : RecyclerView.ViewHolder(chatView) {

    private val chatName: TextView = chatView.findViewById(R.id.user_name)
    private val contentMessage: TextView = chatView.findViewById(R.id.message_content)
    private val messageTime: TextView = chatView.findViewById(R.id.message_time)
    private val chatAvatar: ImageView = chatView.findViewById(R.id.user_img)

    fun bind(model: Chat) {
        chatName.text = model.chatName
        contentMessage.text = model.messageContent
        messageTime.text = model.messageTime

        Glide.with(itemView)
            .load(model.avatarUrl)
            .placeholder(R.drawable.images)
            .transform(CircleCrop())
            .into(chatAvatar)
    }
}