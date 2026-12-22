package com.thony.msigaming

import android.app.ActivityManager
import android.content.Context
import android.os.BatteryManager
import android.os.Bundle
import android.os.Environment
import android.os.StatFs
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.delay

private val Bg = Color(0xFF090B10)
private val Panel = Color(0xFF151922)
private val Red = Color(0xFFE6002B)
private val Muted = Color(0xFF9AA3B2)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MsiDashboard() }
    }
}

data class MsiModule(val name: String, val detail: String, val icon: ImageVector, val status: String = "Android edition")

@Composable
fun MsiDashboard() {
    val context = LocalContext.current
    var selected by remember { mutableStateOf("Overview") }
    var stats by remember { mutableStateOf(readStats(context)) }
    var boost by remember { mutableStateOf(false) }
    var shizuku by remember { mutableStateOf(shizukuState()) }
    LaunchedEffect(Unit) { while (true) { stats = readStats(context); shizuku = shizukuState(); delay(1500) } }

    val modules = listOf(
        MsiModule("Gaming Mode", "Perfiles de juego y no molestar", Icons.Default.SportsEsports),
        MsiModule("User Scenario", "Extreme · Balance · Silent · Custom", Icons.Default.Tune),
        MsiModule("AI Engine", "Automatización por reglas locales", Icons.Default.AutoAwesome),
        MsiModule("Hardware Monitor", "CPU, memoria, batería y almacenamiento", Icons.Default.Memory),
        MsiModule("MSI Companion", "Panel flotante y accesos durante el juego", Icons.Default.SportsEsports),
        MsiModule("True Color", "Perfiles de color y brillo compatibles", Icons.Default.Palette),
        MsiModule("Mystic Light", "Efectos RGB simulados en la interfaz", Icons.Default.Lightbulb),
        MsiModule("Game Highlights", "Acceso a grabación/captura Android", Icons.Default.Videocam),
        MsiModule("System Diagnosis", "Diagnóstico de batería y almacenamiento", Icons.Default.HealthAndSafety),
        MsiModule("Hardware Diagnosis", "Pruebas informativas de sensores", Icons.Default.FactCheck),
        MsiModule("Performance Analysis", "Registro de métricas y sesiones", Icons.Default.QueryStats),
        MsiModule("WiFi Analysis", "Estado de red y latencia de prueba", Icons.Default.Wifi),
        MsiModule("Smart Priority", "Acceso rápido a ajustes permitidos", Icons.Default.PriorityHigh),
        MsiModule("Smart Image Finder", "Galería y búsqueda local", Icons.Default.Search),
        MsiModule("Noise Cancellation", "Acceso a opciones de audio del sistema", Icons.Default.Mic),
        MsiModule("Live Update", "Versión y comprobación de actualizaciones", Icons.Default.SystemUpdate),
        MsiModule("System Information", "Modelo, Android y datos del dispositivo", Icons.Default.Info),
        MsiModule("General Settings", "Permisos, orientación y preferencias", Icons.Default.Settings)
    )

    MaterialTheme(colorScheme = darkColorScheme(primary = Red, background = Bg, surface = Panel)) {
        Row(Modifier.fillMaxSize().background(Bg).padding(14.dp)) {
            Column(Modifier.width(190.dp).fillMaxHeight().background(Panel, RoundedCornerShape(18.dp)).padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("msi", color = Color.White, fontSize = 34.sp, fontWeight = FontWeight.Black)
                Text("GAMING CENTER", color = Red, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(12.dp))
                listOf("Overview", "Features", "Monitor", "Gaming", "Settings").forEach { item ->
                    Row(Modifier.fillMaxWidth().background(if (selected == item) Red.copy(alpha=.18f) else Color.Transparent, RoundedCornerShape(10.dp)).clickable { selected = item }.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(item, color = if (selected == item) Color.White else Muted, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                    }
                }
                Spacer(Modifier.weight(1f))
                Text("ANDROID EXTREME", color = Muted, fontSize = 10.sp)
                Text("SHIZUKU: $shizuku", color = if (shizuku == "CONNECTED") Color(0xFF52D88A) else Color(0xFFFFB454), fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f).fillMaxHeight()) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) { Text("MSI GAMING ANDROID PRO", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Black); Text("Control center · Samsung Galaxy A16 4G", color = Muted, fontSize = 11.sp) }
                    Text("EXTREME", color = Red, fontWeight = FontWeight.Black, fontSize = 13.sp)
                }
                Spacer(Modifier.height(12.dp))
                if (selected == "Overview" || selected == "Monitor") {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        StatCard("RAM USED", stats.ram, Modifier.weight(1f)); StatCard("STORAGE FREE", stats.storage, Modifier.weight(1f)); StatCard("BATTERY", stats.battery, Modifier.weight(1f)); StatCard("CPU", stats.cpuHint, Modifier.weight(1f))
                    }
                    Spacer(Modifier.height(12.dp))
                }
                if (selected == "Gaming" || selected == "Overview") {
                    Row(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(14.dp)).padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) { Text("GAMING BOOST", color = Color.White, fontWeight = FontWeight.Bold); Text("Atajos seguros y perfil de juego local", color = Muted, fontSize = 11.sp) }
                        Switch(checked = boost, onCheckedChange = { boost = it }, colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = Red))
                    }
                    Spacer(Modifier.height(12.dp))
                }
                Text(if (selected == "Features") "FEATURE SETS" else if (selected == "Settings") "GENERAL SETTINGS" else "MSI FEATURE CENTER", color = Red, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                Spacer(Modifier.height(8.dp))
                LazyVerticalGrid(columns = GridCells.Adaptive(minSize = 175.dp), modifier = Modifier.fillMaxSize(), horizontalArrangement = Arrangement.spacedBy(10.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(modules.filter { selected != "Features" || it.name !in listOf("System Information", "General Settings") }) { module -> ModuleCard(module) }
                }
            }
        }
    }
}

@Composable fun StatCard(label: String, value: String, modifier: Modifier = Modifier) {
    Column(modifier.background(Panel, RoundedCornerShape(12.dp)).padding(12.dp)) { Text(label, color = Muted, fontSize = 9.sp, fontWeight = FontWeight.Bold); Spacer(Modifier.height(5.dp)); Text(value, color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold) }
}

@Composable fun ModuleCard(module: MsiModule) {
    Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(14.dp)).clickable { }.padding(13.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) { Icon(module.icon, null, tint = Red, modifier = Modifier.size(22.dp)); Spacer(Modifier.width(8.dp)); Text(module.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp) }
        Spacer(Modifier.height(8.dp)); Text(module.detail, color = Muted, fontSize = 10.sp); Spacer(Modifier.height(8.dp)); Text(module.status.uppercase(), color = Red, fontSize = 8.sp, fontWeight = FontWeight.Bold)
    }
}

data class DeviceStats(val ram: String, val storage: String, val battery: String, val cpuHint: String)
fun readStats(context: Context): DeviceStats {
    val am = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
    val mi = ActivityManager.MemoryInfo(); am.getMemoryInfo(mi)
    val used = mi.totalMem - mi.availMem
    val ram = "%.1f / %.1f GB".format(used / 1e9, mi.totalMem / 1e9)
    val stat = StatFs(Environment.getDataDirectory().path)
    val free = stat.availableBytes / 1e9
    val storage = "%.1f GB free".format(free)
    val bm = context.getSystemService(Context.BATTERY_SERVICE) as BatteryManager
    val battery = "${bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY)}%"
    return DeviceStats(ram, storage, battery, "N/D")
}
fun shizukuState(): String = try { if (rikka.shizuku.Shizuku.pingBinder()) "CONNECTED" else "NOT CONNECTED" } catch (_: Throwable) { "NOT CONNECTED" }
