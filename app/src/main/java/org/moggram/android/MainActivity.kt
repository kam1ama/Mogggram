package org.moggram.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CardGiftcard
import androidx.compose.material.icons.rounded.ChatBubble
import androidx.compose.material.icons.rounded.Stars
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MoggramApp() }
    }
}

@Composable
private fun MoggramApp() {
    var selectedTab by remember { mutableIntStateOf(0) }

    MaterialTheme {
        Scaffold(
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        icon = { androidx.compose.material3.Icon(Icons.Rounded.ChatBubble, contentDescription = null) },
                        label = { Text("Чаты") }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        icon = { androidx.compose.material3.Icon(Icons.Rounded.Stars, contentDescription = null) },
                        label = { Text("Привилегии") }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 2,
                        onClick = { selectedTab = 2 },
                        icon = { androidx.compose.material3.Icon(Icons.Rounded.CardGiftcard, contentDescription = null) },
                        label = { Text("Подарки") }
                    )
                }
            }
        ) { padding ->
            Surface(
                modifier = Modifier.fillMaxSize().padding(padding),
                color = MaterialTheme.colorScheme.background
            ) {
                when (selectedTab) {
                    0 -> PlaceholderPage(
                        title = "MOGGRAM",
                        subtitle = "Твой клиент Telegram",
                        body = "Основа приложения создана. Подключение настоящих чатов появится после интеграции исходного кода Telegram Android."
                    )
                    1 -> PlaceholderPage(
                        title = "Привилегии",
                        subtitle = "Локальная демонстрационная зона",
                        body = "Здесь будут тестовые Stars и визуальный Premium. Эти данные существуют только внутри MOGGRAM и не меняют баланс или подписку Telegram."
                    )
                    else -> PlaceholderPage(
                        title = "Моя коллекция",
                        subtitle = "Подарки MOGGRAM",
                        body = "Здесь появится локальная коллекция демонстрационных подарков."
                    )
                }
            }
        }
    }
}

@Composable
private fun PlaceholderPage(title: String, subtitle: String, body: String) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Spacer(Modifier.height(12.dp))
            Text(title, style = MaterialTheme.typography.headlineLarge)
            Text(subtitle, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
        }
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
            ) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Первый этап", style = MaterialTheme.typography.titleLarge)
                    Text(body, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
        item {
            Text("Версия 0.1.0 • ранняя сборка", style = MaterialTheme.typography.labelMedium)
        }
    }
}
