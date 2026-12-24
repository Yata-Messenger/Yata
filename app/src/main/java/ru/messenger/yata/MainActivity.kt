package ru.messenger.yata

import android.os.Bundle
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import ru.messenger.yata.ui.theme.YataTheme

class MainActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val mockChats = arrayListOf(
            Chat(
                id = 1,
                chatName = "Артем Яков",
                avatarUrl = "https://masterpiecer-images.s3.yandex.net/72edb171817311ee9dab222e7fa838a6:upscaled",
                lastSenderName = null,
                messageContent = "Привет! Во сколько сегодня созвон по проекту?",
                messageTime = "16:35",
            ),
            Chat(
                id = 2,
                chatName = "Мария Крайнова",
                avatarUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcST4HVySJkrkxlK83qR2koZzKdgz2lV4w6GMnLCGeR3x0c7ZpAyIJCgW-c&s=10",
                lastSenderName = null,
                messageContent = "Скинула тебе макеты в личку, посмотри, пожалуйста, когда освободишься, там пара правок по отступам",
                messageTime = "14:35",
            ),
            Chat(
                id = 3,
                chatName = "Игорь Петров",
                avatarUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRdE_N3qH86QfIyIYgZPCmPq6CpM4U7g2MzDmyvnrkXf-Hcnv6L4NDRNJUA&s=10",
                lastSenderName = null,
                messageContent = "Билд успешно собрался, заливаю на тест",
                messageTime = "Вчера",
            )
        )

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        val chatAdapter = ChatAdapter(mockChats)
        recyclerView.adapter = chatAdapter

        //Заглушки на кнопки

        val newChatBtn = findViewById<FloatingActionButton>(R.id.fab_new_chat)
        val chatsBtn = findViewById<MaterialCardView>(R.id.nav_chats_container)
        val profileBtn = findViewById<ImageButton>(R.id.nav_profile)

        newChatBtn.setOnClickListener {
            Toast.makeText(this, "Создание нового чата", Toast.LENGTH_SHORT).show()
        }

        chatsBtn.setOnClickListener {
            Toast.makeText(this, "Открыты чаты", Toast.LENGTH_SHORT).show()
        }

        profileBtn.setOnClickListener {
            Toast.makeText(this, "Открыт профиль", Toast.LENGTH_SHORT).show()
        }

    }
}