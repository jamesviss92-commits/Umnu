package com.umnu.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { UmnuApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UmnuApp() {
    var task by remember { mutableStateOf("") }
    var level by remember { mutableStateOf("1–5 классы") }
    var answer by remember { mutableStateOf(false) }

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = androidx.compose.ui.graphics.Color(0xFF3157D5),
            secondary = androidx.compose.ui.graphics.Color(0xFF13A88A),
            background = androidx.compose.ui.graphics.Color(0xFFF6F7FB)
        )
    ) {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = { Text("Умный", fontWeight = FontWeight.Bold) }
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text("Учиться понимать — проще, чем кажется", fontSize = 23.sp, fontWeight = FontWeight.Bold)
                Text("Помощник ученику и родителю: разберём задание шаг за шагом.")
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("Класс или уровень", fontWeight = FontWeight.SemiBold)
                        listOf("1–5 классы", "6–11 классы", "Колледж / техникум", "Высшее образование").forEach {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                RadioButton(selected = level == it, onClick = { level = it })
                                Text(it)
                            }
                        }
                    }
                }
                OutlinedTextField(
                    value = task,
                    onValueChange = { task = it; answer = false },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Введи условие задания") },
                    placeholder = { Text("Например: 24 : 6 + 3 × 2") },
                    minLines = 4
                )
                Button(
                    onClick = { answer = task.isNotBlank() },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = task.isNotBlank()
                ) { Text("Разобрать задание") }
                if (answer) {
                    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
                        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("Задание принято", fontWeight = FontWeight.Bold)
                            Text("Уровень: $level")
                            Text("Текст: $task")
                            Text("Демонстрационный экран готов. Подключение ИИ-решателя и распознавания фото — следующий этап разработки.")
                        }
                    }
                }
                OutlinedButton(onClick = { task = ""; answer = false }, modifier = Modifier.fillMaxWidth()) {
                    Text("Очистить")
                }
                Text("Версия 0.1.0 · Первый прототип", style = MaterialTheme.typography.labelSmall)
            }
        }
    }
}
