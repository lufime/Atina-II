package pt.hybrid225.dashboard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF090D14)
private val Panel = Color(0xFF141C28)
private val Panel2 = Color(0xFF1B2635)
private val Accent = Color(0xFF65D7F2)
private val Muted = Color(0xFF9BAABD)
private val Green = Color(0xFF69D6A4)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { HybridDashboard() }
    }
}

@Composable
fun HybridDashboard() {
    MaterialTheme(
        colorScheme = darkColorScheme(
            background = Bg, surface = Panel, primary = Accent,
            onBackground = Color.White, onSurface = Color.White
        )
    ) {
        Column(
            modifier = Modifier.fillMaxSize().background(Bg)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("MYCITROËN", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                    Text("HYBRID 225", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.ExtraBold)
                    Text("C5 Aircross · 2021", color = Muted, fontSize = 13.sp)
                }
                Surface(color = Panel2, shape = CircleShape) {
                    Icon(Icons.Default.DirectionsCar, null, tint = Accent, modifier = Modifier.padding(13.dp).size(27.dp))
                }
            }

            Surface(color = Panel, shape = RoundedCornerShape(24.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("ESTADO DO VEÍCULO", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.4.sp)
                        Spacer(Modifier.weight(1f))
                        Surface(color = Color(0xFF3A3020), shape = RoundedCornerShape(20.dp)) {
                            Text("MODO DEMONSTRAÇÃO", color = Color(0xFFFFCF78), fontSize = 9.sp, modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp), fontWeight = FontWeight.Bold)
                        }
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.size(112.dp)) {
                            CircularProgressIndicator(progress = { 0.68f }, color = Accent, trackColor = Panel2, strokeWidth = 9.dp, modifier = Modifier.fillMaxSize())
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("68%", fontSize = 27.sp, fontWeight = FontWeight.Bold)
                                Text("BATERIA", color = Muted, fontSize = 9.sp)
                            }
                        }
                        Spacer(Modifier.width(20.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
                            Text("Autonomia elétrica", color = Muted, fontSize = 12.sp)
                            Text("42 km", fontSize = 25.sp, fontWeight = FontWeight.Bold)
                            Text("Autonomia total: 610 km", color = Muted, fontSize = 12.sp)
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Bolt, contentDescription = null, tint = Green, modifier = Modifier.size(16.dp))
                                Text("Híbrido plug-in", color = Green, fontSize = 11.sp)
                            }
                        }
                    }
                    Text("Valores ilustrativos. Ainda não ligados ao veículo.", color = Muted, fontSize = 10.sp)
                }
            }

            Text("DADOS HÍBRIDOS", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.4.sp)
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                MetricCard("Combustível", "—", "Ligação pendente", Icons.Default.LocalGasStation, Modifier.weight(1f))
                MetricCard("Carregamento", "—", "Estado indisponível", Icons.Default.BatteryChargingFull, Modifier.weight(1f))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                MetricCard("Consumo elétrico", "—", "Sem dados", Icons.Default.ElectricCar, Modifier.weight(1f))
                MetricCard("Quilometragem", "—", "Sem dados", Icons.Default.Speed, Modifier.weight(1f))
            }

            Text("COMANDOS REMOTOS", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.4.sp)
            Surface(color = Panel, shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("A ligação segura à conta Stellantis ainda não está configurada.", color = Color.White, fontSize = 13.sp)
                    Text("Os comandos permanecem desativados até existir uma integração autenticada e validada.", color = Muted, fontSize = 11.sp)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        DisabledAction("Climatização", Icons.Default.AcUnit, Modifier.weight(1f))
                        DisabledAction("Carregar", Icons.Default.BatteryChargingFull, Modifier.weight(1f))
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        DisabledAction("Trancar", Icons.Default.Lock, Modifier.weight(1f))
                        DisabledAction("Localizar", Icons.Default.LocationOn, Modifier.weight(1f))
                    }
                }
            }

            Surface(color = Panel, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
                Row(Modifier.padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Security, tint = Green, contentDescription = null)
                    Spacer(Modifier.width(10.dp))
                    Column {
                        Text("Segurança primeiro", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                        Text("Sem credenciais guardadas nesta versão de demonstração.", color = Muted, fontSize = 11.sp)
                    }
                }
            }
            Text("MyCitroën Hybrid 225 · versão inicial 0.1.0", color = Muted, fontSize = 10.sp, modifier = Modifier.align(Alignment.CenterHorizontally))
        }
    }
}

@Composable
private fun MetricCard(title: String, value: String, note: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier) {
    Surface(color = Panel, shape = RoundedCornerShape(18.dp), modifier = modifier) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Icon(icon, contentDescription = null, tint = Accent, modifier = Modifier.size(21.dp))
            Text(title, color = Muted, fontSize = 11.sp)
            Text(value, fontSize = 21.sp, fontWeight = FontWeight.Bold)
            Text(note, color = Muted, fontSize = 9.sp)
        }
    }
}

@Composable
private fun DisabledAction(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier) {
    FilledTonalButton(
        onClick = {},
        enabled = false,
        modifier = modifier.height(48.dp),
        shape = RoundedCornerShape(13.dp)
    ) {
        Icon(icon, contentDescription = null, modifier = Modifier.size(17.dp))
        Spacer(Modifier.width(6.dp))
        Text(label, fontSize = 11.sp)
    }
}
