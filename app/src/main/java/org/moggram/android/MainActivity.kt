package org.moggram.android

import android.content.Context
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
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Stars
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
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
                    NavigationBarItem(selected = selectedTab == 0, onClick = { selectedTab = 0 },
                        icon = { androidx.compose.material3.Icon(Icons.Rounded.ChatBubble, contentDescription = null) },
                        label = { Text("Чаты") })
                    NavigationBarItem(selected = selectedTab == 1, onClick = { selectedTab = 1 },
                        icon = { androidx.compose.material3.Icon(Icons.Rounded.Stars, contentDescription = null) },
                        label = { Text("Stars") })
                    NavigationBarItem(selected = selectedTab == 2, onClick = { selectedTab = 2 },
                        icon = { androidx.compose.material3.Icon(Icons.Rounded.CardGiftcard, contentDescription = null) },
                        label = { Text("Подарки") })
                    NavigationBarItem(selected = selectedTab == 3, onClick = { selectedTab = 3 },
                        icon = { androidx.compose.material3.Icon(Icons.Rounded.Settings, contentDescription = null) },
                        label = { Text("Админ") })
                }
            }
        ) { padding ->
            Surface(Modifier.fillMaxSize().padding(padding), color = MaterialTheme.colorScheme.background) {
                when (selectedTab) {
                    0 -> InfoPage("MOGGRAM", "Твой независимый клиент Telegram",
                        "Это стартовый интерфейс. Настоящие чаты появятся после интеграции официального исходного кода Telegram Android.")
                    1 -> PrivilegesPage()
                    2 -> GiftsPage()
                    else -> AdminPage()
                }
            }
        }
    }
}

@Composable
private fun InfoPage(title: String, subtitle: String, body: String) {
    LazyColumn(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item { Spacer(Modifier.height(8.dp)); Text(title, style = MaterialTheme.typography.headlineLarge) }
        item { Text(subtitle, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary) }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("MOGGRAM • 0.2.0", style = MaterialTheme.typography.titleLarge)
                    Text(body, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}

@Composable
private fun PrivilegesPage() {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("moggram_local_demo", Context.MODE_PRIVATE) }
    var stars by remember { mutableIntStateOf(prefs.getInt("demo_stars", 0)) }
    var premium by remember { mutableStateOf(prefs.getBoolean("demo_premium", false)) }
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Привилегии", style = MaterialTheme.typography.headlineLarge)
        Text("Только локальная демонстрация — не баланс Telegram.", color = MaterialTheme.colorScheme.primary)
        Card {
            Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("MOGGRAM Stars", style = MaterialTheme.typography.titleMedium)
                Text("$stars", style = MaterialTheme.typography.displaySmall)
                Text("Демо-баланс хранится только на этом устройстве.")
            }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Button(onClick = { stars = (stars + 100).coerceAtMost(1_000_000); prefs.edit().putInt("demo_stars", stars).apply() }) { Text("+100") }
            Button(onClick = { stars = (stars + 1000).coerceAtMost(1_000_000); prefs.edit().putInt("demo_stars", stars).apply() }) { Text("+1000") }
            Button(onClick = { stars = 0; prefs.edit().putInt("demo_stars", 0).apply() }) { Text("Сброс") }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Column(Modifier.weight(1f)) {
                Text("MOGGRAM Premium", style = MaterialTheme.typography.titleMedium)
                Text(if (premium) "Демо-статус включён" else "Демо-статус выключен")
            }
            Switch(checked = premium, onCheckedChange = {
                premium = it
                prefs.edit().putBoolean("demo_premium", it).apply()
            })
        }
    }
}

@Composable
private fun GiftsPage() {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("moggram_local_demo", Context.MODE_PRIVATE) }
    var gifts by remember { mutableIntStateOf(prefs.getInt("demo_gifts", 0)) }
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Моя коллекция", style = MaterialTheme.typography.headlineLarge)
        Text("Демо-подарки MOGGRAM", color = MaterialTheme.colorScheme.primary)
        Text("Предметов в коллекции: $gifts", style = MaterialTheme.typography.titleLarge)
        Button(onClick = { gifts++; prefs.edit().putInt("demo_gifts", gifts).apply() }) { Text("Добавить демо-подарок") }
        Button(onClick = { gifts = 0; prefs.edit().putInt("demo_gifts", 0).apply() }) { Text("Очистить коллекцию") }
        Text("Эти предметы видны только в локальной демонстрации MOGGRAM.")
    }
}

@Composable
private fun AdminPage() {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("moggram_local_demo", Context.MODE_PRIVATE) }
    var confirmation by remember { mutableStateOf("Изменения применяются только локально.") }
    var amount by remember { mutableStateOf("500") }
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("Админ-панель", style = MaterialTheme.typography.headlineLarge)
        Text("Управление демонстрационными привилегиями", color = MaterialTheme.colorScheme.primary)
        OutlinedTextField(value = amount, onValueChange = { amount = it.filter { char -> char.isDigit() }.take(7) },
            label = { Text("Количество демо-Stars") }, modifier = Modifier.fillMaxWidth())
        Button(onClick = {
            val value = amount.toIntOrNull()
            if (value != null && value in 1..1_000_000) {
                val total = (prefs.getInt("demo_stars", 0) + value).coerceAtMost(1_000_000)
                prefs.edit().putInt("demo_stars", total).apply()
                confirmation = "Добавлено $value демо-Stars. Новый баланс: $total."
            } else confirmation = "Введи число от 1 до 1 000 000."
        }) { Text("Выдать себе демо-Stars") }
        Button(onClick = {
            prefs.edit().putBoolean("demo_premium", true).apply()
            confirmation = "Локальный демо-Premium включён."
        }) { Text("Включить демо-Premium") }
        Button(onClick = {
            val count = prefs.getInt("demo_gifts", 0) + 1
            prefs.edit().putInt("demo_gifts", count).apply()
            confirmation = "Добавлен демо-подарок. Всего: $count."
        }) { Text("Добавить демо-подарок") }
        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)) {
            Text(confirmation, Modifier.padding(16.dp))
        }
        Text("Важно: админ-панель не меняет серверные данные Telegram, реальные Stars, покупки или подписки.",
            style = MaterialTheme.typography.bodySmall)
    }
}
