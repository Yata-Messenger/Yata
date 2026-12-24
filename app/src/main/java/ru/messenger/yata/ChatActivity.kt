package ru.messenger.yata

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doAfterTextChanged
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.CircleCrop

class ChatActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_chat)

        val backButton: ImageButton = findViewById(R.id.go_back)

        val chatId = intent.getIntExtra("CHAT_ID", -1)
        val chatName = intent.getStringExtra("CHAT_NAME")
        val chatAvatar = intent.getStringExtra("CHAT_AVATAR")

        val nameTextView: TextView = findViewById(R.id.chat_name)
        val avatarImageView: ImageView = findViewById(R.id.user_avatar)

        nameTextView.text = chatName

        Glide.with(this)
            .load(chatAvatar)
            .placeholder(R.drawable.ic_launcher_background)
            .error(R.drawable.images)
            .transform(CircleCrop())
            .into(avatarImageView)

        backButton.setOnClickListener {
            finish()
        }

        val mockMessages = mutableListOf(
            Message(
                1,
                "Привет! Как продвигается правки?",
                "12:00",
                true
            ),
            Message(
                2,
                "Привет! Я почти закончил с работой!",
                "12:02",
                false
            ),
            Message(
                3,
                "Круто! Ты большой молодец!",
                "12:05",
                true
            ),
            Message(
                4,
                "Скинь мне на тест, когда закончишь! \uD83D\uDE09",
                "12:06",
                true
            ),
        )

        val recyclerView = findViewById<RecyclerView>(R.id.messages_recycler)
        val messagesInput = findViewById<EditText>(R.id.message_input)
        val attachButton = findViewById<ImageView>(R.id.attach_button)
        val cameraButton = findViewById<ImageView>(R.id.camera_button)
        val sendButton = findViewById<ImageView>(R.id.send_button)
        val emojiButton = findViewById<ImageView>(R.id.emoji_button)
        val menuButton = findViewById<ImageView>(R.id.menu_button)
        val adapter = MessageAdapter(mockMessages)

        recyclerView.layoutManager = LinearLayoutManager(this).apply {
            stackFromEnd = true
        }

        recyclerView.adapter = adapter

        //Настройка кнопок (замены) при вводе текста

        messagesInput.doAfterTextChanged { editable ->
            val hasText = !editable.isNullOrBlank()
            if (hasText) {
                sendButton.visibility = View.VISIBLE
                attachButton.visibility = View.GONE
                cameraButton.visibility = View.GONE
            } else {
                sendButton.visibility = View.GONE
                attachButton.visibility = View.VISIBLE
                cameraButton.visibility = View.VISIBLE
            }
        }

        //Заглушки на остальные кнопки

        menuButton.setOnClickListener {
            Toast.makeText(this, "Больше информации", Toast.LENGTH_SHORT).show()
        }

        emojiButton.setOnClickListener {
            Toast.makeText(this, "Отправить стикер", Toast.LENGTH_SHORT).show()
        }

        attachButton.setOnClickListener {
            Toast.makeText(this, "Прикрепить файлы", Toast.LENGTH_SHORT).show()
        }

        cameraButton.setOnClickListener {
            Toast.makeText(this, "Записать видеосообщение", Toast.LENGTH_SHORT).show()
        }

        //Код для отправки фальшивого сообщения

        sendButton.setOnClickListener {
            val text = messagesInput.text.toString().trim()
            if (text.isNotEmpty()) {
                mockMessages.add(
                    Message(id = (mockMessages.size + 1),
                        text = text,
                        time = "12:07",
                        isIncoming = false)
                )
                adapter.notifyItemInserted(mockMessages.size - 1)
                recyclerView.scrollToPosition(mockMessages.size - 1)
                messagesInput.text.clear()
            }
        }
    }
}