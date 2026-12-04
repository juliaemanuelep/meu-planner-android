package com.juliaemanuelep.meuplanner3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.*

private val Ink = Color(0xFF20252B)
private val Muted = Color(0xFF737B84)
private val Canvas = Color(0xFFF5F6F7)
private val Accent = Color(0xFF557C70)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PlannerApp() }
    }
}

@Composable
fun PlannerApp() {
    val nav = rememberNavController()
    val items = listOf("Início", "Tarefas", "Agenda", "Metas", "Mais")
    val icons = listOf(Icons.Default.Home, Icons.Default.CheckCircle, Icons.Default.CalendarMonth, Icons.Default.Flag, Icons.Default.Menu)
    Scaffold(
        containerColor = Canvas,
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                items.forEachIndexed { index, label ->
                    val route = listOf("home", "tasks", "calendar", "goals", "more")[index]
                    NavigationBarItem(
                        selected = nav.currentBackStackEntryAsState().value?.destination?.route == route,
                        onClick = { nav.navigate(route) { launchSingleTop = true; popUpTo("home") { saveState = true } } },
                        icon = { Icon(icons[index], contentDescription = label) },
                        label = { Text(label, fontSize = 10.sp) },
                        colors = NavigationBarItemDefaults.colors(selectedIconColor = Accent, indicatorColor = Accent.copy(alpha = .12f), selectedTextColor = Accent)
                    )
                }
            }
        }
    ) { padding ->
        NavHost(navController = nav, startDestination = "home", modifier = Modifier.padding(padding)) {
            composable("home") { HomeScreen() }
            composable("tasks") { ModuleScreen("Tarefas", "Organize suas atividades e prioridades.") }
            composable("calendar") { ModuleScreen("Agenda", "Visualize seus compromissos.") }
            composable("goals") { ModuleScreen("Metas", "Acompanhe suas metas e etapas.") }
            composable("more") { ModuleScreen("Mais", "Hábitos, finanças, relatórios e configurações.") }
        }
    }
}

@Composable
private fun HomeScreen() {
    Column(Modifier.fillMaxSize().padding(horizontal = 22.dp, vertical = 24.dp)) {
        Text("MEU PLANNER", color = Accent, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
        Spacer(Modifier.height(8.dp))
        Text("Seu dia, com mais
clareza.", color = Ink, fontSize = 30.sp, lineHeight = 36.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(24.dp))
        Card(shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = Color.White), modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp)) {
                Text("VISÃO GERAL", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                Spacer(Modifier.height(12.dp))
                Text("Vamos começar?", color = Ink, fontSize = 21.sp, fontWeight = FontWeight.SemiBold)
                Text("Seu resumo de tarefas, agenda e metas aparecerá aqui.", color = Muted, fontSize = 14.sp)
            }
        }
        Spacer(Modifier.height(18.dp))
        Text("SEUS ESPAÇOS", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
        Spacer(Modifier.height(10.dp))
        listOf("Tarefas" to "Planeje o que precisa ser feito", "Agenda" to "Organize seus compromissos", "Metas" to "Acompanhe sua evolução").forEach { (title, desc) ->
            Card(Modifier.fillMaxWidth().padding(bottom = 10.dp), shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(42.dp).background(Accent.copy(alpha = .12f), RoundedCornerShape(14.dp)), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Circle, contentDescription = null, tint = Accent)
                    }
                    Spacer(Modifier.width(14.dp))
                    Column {
                        Text(title, color = Ink, fontWeight = FontWeight.SemiBold)
                        Text(desc, color = Muted, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

@Composable
private fun ModuleScreen(title: String, description: String) {
    Column(Modifier.fillMaxSize().padding(24.dp)) {
        Text(title, color = Ink, fontSize = 28.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))
        Text(description, color = Muted, fontSize = 15.sp)
        Spacer(Modifier.height(24.dp))
        Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(20.dp)) {
            Text("Esta área será desenvolvida nas próximas etapas.", Modifier.padding(20.dp), color = Muted)
        }
    }
}
