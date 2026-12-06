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
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF090D14)
private val Panel = Color(0xFF141C28)
private val Panel2 = Color(0xFF1B2635)
private val Accent = Color(0xFF65D7F2)
private val Muted = Color(0xFF9BAABD)
private val Green = Color(0xFF69D6A4)
private val Amber = Color(0xFFFFCF78)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { HybridDashboard() }
    }
}

@Composable
fun HybridDashboard() {
    var selectedTab by remember { mutableIntStateOf(0) }
    MaterialTheme(colorScheme = darkColorScheme(
        background = Bg, surface = Panel, primary = Accent,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Column(Modifier.fillMaxSize().background(Bg)) {
            Column(
                modifier = Modifier.weight(1f).verticalScroll(rememberScrollState())
                    .padding(horizontal = 18.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Header()
                when (selectedTab) {
                    0 -> HomePage()
                    1 -> EnergyPage()
                    2 -> TripsPage()
                    3 -> VehiclePage()
                    else -> SettingsPage()
                }
                Text(
                    "MyCitroën Hybrid 225 · versão 0.4.0",
                    color = Muted, fontSize = 10.sp,
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            }
            NavigationBar(containerColor = Panel, contentColor = Muted) {
                val labels = listOf("Início", "Energia", "Viagens", "Veículo", "Opções")
                val icons = listOf(Icons.Default.Home, Icons.Default.Bolt, Icons.Default.Route, Icons.Default.DirectionsCar, Icons.Default.Settings)
                labels.forEachIndexed { index, label ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        icon = { Icon(icons[index], contentDescription = label) },
                        label = { Text(label, fontSize = 9.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Accent,
                            selectedTextColor = Accent,
                            indicatorColor = Panel2,
                            unselectedIconColor = Muted,
                            unselectedTextColor = Muted
                        )
                    )
                }
            }
        }
    }
}

@Composable
private fun Header() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text("MYCITROËN", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
            Text("HYBRID 225", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.ExtraBold)
            Text("C5 Aircross · 2021", color = Muted, fontSize = 13.sp)
        }
        Surface(color = Panel2, shape = CircleShape) {
            Icon(Icons.Default.DirectionsCar, null, tint = Accent, modifier = Modifier.padding(13.dp).size(27.dp))
        }
    }
}

@Composable
private fun DemoBanner() {
    Surface(color = Color(0xFF3A3020), shape = RoundedCornerShape(18.dp)) {
        Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Info, null, tint = Amber, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(9.dp))
            Column {
                Text("MODO DE DEMONSTRAÇÃO", color = Amber, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                Text("Os dados e estados ainda não vêm do veículo.", color = Muted, fontSize = 10.sp)
            }
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(text.uppercase(), color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.4.sp)
}

@Composable
private fun HomePage() {
    DemoBanner()
    Surface(color = Panel, shape = RoundedCornerShape(24.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                SectionTitle("Estado do veículo")
                Spacer(Modifier.weight(1f))
                Text("●  DESLIGADO", color = Amber, fontSize = 9.sp, fontWeight = FontWeight.Bold)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.size(112.dp)) {
                    CircularProgressIndicator(progress = { 0.68f }, color = Accent, trackColor = Panel2, strokeWidth = 9.dp, modifier = Modifier.fillMaxSize())
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("68%", fontSize = 27.sp, fontWeight = FontWeight.Bold)
                        Text("BATERIA", color = Muted, fontSize = 9.sp)
                    }
                }
                Spacer(Modifier.width(18.dp))
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Autonomia elétrica", color = Muted, fontSize = 12.sp)
                    Text("42 km", fontSize = 25.sp, fontWeight = FontWeight.Bold)
                    Text("Autonomia total: 610 km", color = Muted, fontSize = 11.sp)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Bolt, null, tint = Green, modifier = Modifier.size(15.dp))
                        Text(" Híbrido plug-in", color = Green, fontSize = 11.sp)
                    }
                }
            }
            Text("Valores meramente ilustrativos.", color = Muted, fontSize = 10.sp)
        }
    }
    SectionTitle("Resumo híbrido")
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        MetricCard("Combustível", "—", "Ligação pendente", Icons.Default.LocalGasStation, Modifier.weight(1f))
        MetricCard("Carregamento", "—", "Sem ligação", Icons.Default.BatteryChargingFull, Modifier.weight(1f))
    }
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        MetricCard("Consumo elétrico", "—", "Sem dados", Icons.Default.ElectricCar, Modifier.weight(1f))
        MetricCard("Quilometragem", "—", "Sem dados", Icons.Default.Speed, Modifier.weight(1f))
    }
    SectionTitle("Acesso rápido")
    FeatureCard("Carregamento", "Estado, horários e histórico de carga", Icons.Default.BatteryChargingFull)
    FeatureCard("Viagens e consumos", "Percursos, distância e eficiência", Icons.Default.Route)
    FeatureCard("Manutenção", "Revisões, óleo, pneus e alertas", Icons.Default.Build)
    FeatureCard("Localização", "Última posição conhecida do veículo", Icons.Default.LocationOn)
    RemotePanel()
    SecurityNote()
}

@Composable
private fun EnergyPage() {
    DemoBanner()
    SectionTitle("Energia e carregamento")
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        MetricCard("Bateria", "—", "Estado indisponível", Icons.Default.BatteryFull, Modifier.weight(1f))
        MetricCard("Autonomia EV", "— km", "Sem dados reais", Icons.Default.ElectricCar, Modifier.weight(1f))
    }
    SectionTitle("Consumo elétrico")
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        MetricCard("Médio", "— kWh/100 km", "Por distância percorrida", Icons.Default.ShowChart, Modifier.weight(1f))
        MetricCard("Última viagem", "— kWh", "Energia utilizada", Icons.Default.Route, Modifier.weight(1f))
    }
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        MetricCard("Este mês", "— kWh", "Consumo acumulado", Icons.Default.CalendarMonth, Modifier.weight(1f))
        MetricCard("Modo elétrico", "— %", "Quota de condução EV", Icons.Default.Bolt, Modifier.weight(1f))
    }
    FeatureCard("Estado da carga", "Percentagem, potência e tempo estimado", Icons.Default.BatteryChargingFull)
    FeatureCard("Programar carregamento", "Horários preferenciais e tarifa económica", Icons.Default.Schedule)
    FeatureCard("Histórico de carregamentos", "Sessões, duração e energia adicionada", Icons.Default.History)
    FeatureCard("Comparar consumos", "Condução elétrica e híbrida lado a lado", Icons.Default.CompareArrows)
    Text("Os valores reais serão apresentados após ligação autenticada. Não são estimativas nem dados simulados.", color = Muted, fontSize = 11.sp)
}

@Composable
private fun TripsPage() {
    DemoBanner()
    SectionTitle("Viagens e eficiência")
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        MetricCard("Última viagem", "— km", "Sem registos", Icons.Default.Route, Modifier.weight(1f))
        MetricCard("Consumo elétrico", "— kWh/100 km", "Média por viagem", Icons.Default.ElectricCar, Modifier.weight(1f))
    }
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        MetricCard("Energia usada", "— kWh", "Último percurso", Icons.Default.Bolt, Modifier.weight(1f))
        MetricCard("Combustível", "— L/100 km", "Média em modo híbrido", Icons.Default.LocalGasStation, Modifier.weight(1f))
    }
    SectionTitle("Consumo por viagem")
    Text("Cada percurso terá o seu próprio resumo, separado dos totais mensais.", color = Muted, fontSize = 11.sp)
    TripConsumptionCard("Viagem mais recente", "Data e hora por confirmar")
    TripConsumptionCard("Viagem anterior", "Data e hora por confirmar")
    TripConsumptionCard("Percurso anterior", "Data e hora por confirmar")
    SectionTitle("Comparação de condução")
    FeatureCard("Modo 100% elétrico", "Consumo em kWh e kWh/100 km por viagem", Icons.Default.Bolt)
    FeatureCard("Modo híbrido", "Combustível em litros e L/100 km por viagem", Icons.Default.SyncAlt)
    FeatureCard("Histórico de viagens", "Data, distância, duração e tipo de condução", Icons.Default.History)
    FeatureCard("Análise de eficiência", "Percentagem elétrica e consumo combinado", Icons.Default.Insights)
    FeatureCard("Viagens favoritas", "Guardar percursos frequentes", Icons.Default.StarBorder)
    FeatureCard("Exportar dados", "Preparar relatório de viagens", Icons.Default.FileDownload)
}

@Composable
private fun TripConsumptionCard(title: String, subtitle: String) {
    Surface(color = Panel, shape = RoundedCornerShape(17.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text(title, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                    Text(subtitle, color = Muted, fontSize = 10.sp)
                }
                Icon(Icons.Default.Route, null, tint = Accent)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TripValue("Distância", "— km", Modifier.weight(1f))
                TripValue("Duração", "— min", Modifier.weight(1f))
                TripValue("Modo EV", "— %", Modifier.weight(1f))
            }
            HorizontalDivider(color = Panel2)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TripValue("Energia", "— kWh", Modifier.weight(1f))
                TripValue("Consumo EV", "— kWh/100 km", Modifier.weight(1f))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TripValue("Combustível", "— L", Modifier.weight(1f))
                TripValue("Consumo híbrido", "— L/100 km", Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun TripValue(label: String, value: String, modifier: Modifier) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Text(label, color = Muted, fontSize = 9.sp)
        Text(value, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun VehiclePage() {
    DemoBanner()
    SectionTitle("O meu C5 Aircross")
    FeatureCard("Estado geral", "Motor, bateria, combustível e avisos", Icons.Default.FactCheck)
    FeatureCard("Pneus", "Pressão e alertas, quando suportados", Icons.Default.TireRepair)
    FeatureCard("Manutenção", "Próxima revisão e histórico de intervenções", Icons.Default.Build)
    FeatureCard("Documentos", "Seguro, inspeção e notas do veículo", Icons.Default.Description)
    FeatureCard("Comandos remotos", "Climatização, trancar e localizar", Icons.Default.Lock)
    RemotePanel()
}

@Composable
private fun SettingsPage() {
    SectionTitle("Preferências e ligação")
    FeatureCard("Conta Stellantis", "Configurar ligação segura à conta", Icons.Default.AccountCircle)
    FeatureCard("Notificações", "Alertas de carga, manutenção e estado", Icons.Default.Notifications)
    FeatureCard("Unidades", "Quilómetros, consumo e temperatura", Icons.Default.Tune)
    FeatureCard("Privacidade e segurança", "Credenciais e permissões da aplicação", Icons.Default.Security)
    FeatureCard("Sobre a aplicação", "Versão, informação e suporte", Icons.Default.Info)
    Surface(color = Panel, shape = RoundedCornerShape(18.dp)) {
        Column(Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text("Ligação ainda não configurada", fontWeight = FontWeight.SemiBold)
            Text("Não introduzas aqui a tua palavra-passe nem o PIN. A autenticação terá de ser feita através de um fluxo seguro e validado.", color = Muted, fontSize = 11.sp)
        }
    }
}

@Composable
private fun RemotePanel() {
    SectionTitle("Comandos remotos")
    Surface(color = Panel, shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("A ligação segura à conta Stellantis ainda não está configurada.", color = Color.White, fontSize = 13.sp)
            Text("Os comandos ficam bloqueados até existir uma integração autenticada e validada.", color = Muted, fontSize = 11.sp)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                DisabledAction("Climatizar", Icons.Default.AcUnit, Modifier.weight(1f))
                DisabledAction("Carregar", Icons.Default.BatteryChargingFull, Modifier.weight(1f))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                DisabledAction("Trancar", Icons.Default.Lock, Modifier.weight(1f))
                DisabledAction("Localizar", Icons.Default.LocationOn, Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun SecurityNote() {
    Surface(color = Panel, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Security, tint = Green, contentDescription = null)
            Spacer(Modifier.width(10.dp))
            Column {
                Text("Segurança primeiro", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                Text("Sem credenciais guardadas nesta versão.", color = Muted, fontSize = 11.sp)
            }
        }
    }
}

@Composable
private fun FeatureCard(title: String, description: String, icon: ImageVector) {
    Surface(color = Panel, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(color = Panel2, shape = RoundedCornerShape(12.dp)) {
                Icon(icon, null, tint = Accent, modifier = Modifier.padding(10.dp).size(21.dp))
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(title, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                Text(description, color = Muted, fontSize = 10.sp)
            }
            Icon(Icons.Default.ChevronRight, null, tint = Muted)
        }
    }
}

@Composable
private fun MetricCard(title: String, value: String, note: String, icon: ImageVector, modifier: Modifier) {
    Surface(color = Panel, shape = RoundedCornerShape(17.dp), modifier = modifier) {
        Column(Modifier.padding(13.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Icon(icon, null, tint = Accent, modifier = Modifier.size(20.dp))
            Text(title, color = Muted, fontSize = 10.sp)
            Text(value, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text(note, color = Muted, fontSize = 9.sp)
        }
    }
}

@Composable
private fun DisabledAction(label: String, icon: ImageVector, modifier: Modifier) {
    FilledTonalButton(onClick = {}, enabled = false, modifier = modifier.height(46.dp), shape = RoundedCornerShape(12.dp)) {
        Icon(icon, null, modifier = Modifier.size(16.dp))
        Spacer(Modifier.width(5.dp))
        Text(label, fontSize = 10.sp)
    }
}
