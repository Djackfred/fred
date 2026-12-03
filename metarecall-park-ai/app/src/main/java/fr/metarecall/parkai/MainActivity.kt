package fr.metarecall.parkai

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Night = Color(0xFF07131F)
private val Card = Color(0xFF102333)
private val Road = Color(0xFF294252)
private val Mint = Color(0xFF42E6B2)
private val Cyan = Color(0xFF56C8F5)
private val Soft = Color(0xFF9BB0C0)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(
                background = Night, surface = Card, primary = Mint,
                onBackground = Color.White, onSurface = Color.White
            )) {
                ParkScreen { place ->
                    val nav = Intent(Intent.ACTION_VIEW,
                        Uri.parse("google.navigation:q=" + Uri.encode("$place, Dijon")))
                    nav.setPackage("com.google.android.apps.maps")
                    try { startActivity(nav) } catch (_: Exception) {
                        startActivity(Intent(Intent.ACTION_VIEW,
                            Uri.parse("https://www.google.com/maps/search/?api=1&query=" + Uri.encode("$place, Dijon"))))
                    }
                }
            }
        }
    }
}

@Composable
private fun ParkScreen(navigate: (String) -> Unit) {
    var destination by remember { mutableStateOf("Centre-ville, Dijon") }
    var departures by remember { mutableIntStateOf(0) }
    var reportDialog by remember { mutableStateOf(false) }
    var tab by remember { mutableIntStateOf(0) }

    Column(Modifier.fillMaxSize().background(Night)) {
        Row(Modifier.fillMaxWidth().padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(44.dp).background(Mint, CircleShape), contentAlignment = Alignment.Center) {
                Text("P", color = Night, fontSize = 25.sp, fontWeight = FontWeight.Black)
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text("METARECALL", fontWeight = FontWeight.Black, letterSpacing = 2.sp, fontSize = 17.sp)
                Text("PARK AI", color = Mint, fontWeight = FontWeight.Bold, letterSpacing = 3.sp, fontSize = 11.sp)
            }
            Text("DÉMO", color = Mint, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        }

        Column(Modifier.weight(1f).fillMaxWidth().padding(horizontal = 18.dp)) {
            Text("Trouvez. Garez-vous. Profitez.", fontSize = 24.sp, fontWeight = FontWeight.Bold, lineHeight = 29.sp)
            Spacer(Modifier.height(6.dp))
            Text("Votre copilote intelligent du stationnement.", color = Soft, fontSize = 13.sp)
            Spacer(Modifier.height(18.dp))
            Surface(color = Card, shape = RoundedCornerShape(15.dp), modifier = Modifier.fillMaxWidth()) {
                Row(Modifier.padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("⌕", color = Mint, fontSize = 25.sp)
                    Spacer(Modifier.width(10.dp))
                    BasicTextField(value = destination, onValueChange = { destination = it },
                        modifier = Modifier.weight(1f), singleLine = true,
                        textStyle = LocalTextStyle.current.copy(color = Color.White, fontSize = 14.sp))
                }
            }
            Spacer(Modifier.height(14.dp))
            Text("APERÇU DE VOTRE ZONE", color = Soft, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
            Spacer(Modifier.height(8.dp))
            Box(Modifier.fillMaxWidth().height(180.dp).background(Color(0xFF142A39), RoundedCornerShape(18.dp))) {
                Canvas(Modifier.fillMaxSize()) {
                    for (i in 1..5) {
                        val y = size.height * i / 6f
                        drawLine(Road, Offset(0f, y), Offset(size.width, y - 18f), 11f, cap = StrokeCap.Round)
                    }
                    for (i in 1..4) {
                        val x = size.width * i / 5f
                        drawLine(Road, Offset(x, 0f), Offset(x + 20f, size.height), 9f, cap = StrokeCap.Round)
                    }
                }
                MapBadge("P", Mint, Modifier.align(Alignment.TopStart).padding(start = 45.dp, top = 28.dp))
                MapBadge("94", Mint, Modifier.align(Alignment.Center).offset(25.dp, (-12).dp))
                MapBadge("P", Cyan, Modifier.align(Alignment.BottomEnd).padding(end = 50.dp, bottom = 25.dp))
                Text("Carte schématique · Dijon", color = Color.White, fontSize = 10.sp,
                    modifier = Modifier.align(Alignment.BottomStart).padding(10.dp))
            }
            Spacer(Modifier.height(14.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Stat("3", "options proches", Modifier.weight(1f))
                Stat("94 %", "meilleure estimation", Modifier.weight(1f))
                Stat("450 m", "distance", Modifier.weight(1f))
            }
            Spacer(Modifier.height(18.dp))
            Text("Meilleures options", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Spot("Parking Darcy", "Parking couvert · disponibilité à connecter", "450 m", "94 %", Cyan) { navigate("Parking Darcy") }
            Spot("Rue de la Liberté", "Voirie · estimation communautaire", "180 m", "78 %", Mint) { navigate("Rue de la Liberté") }
            Spot("Parking Grangier", "Parking couvert · disponibilité à connecter", "620 m", "71 %", Cyan) { navigate("Parking Grangier") }
            Spacer(Modifier.height(12.dp))
            Button(onClick = { reportDialog = true }, modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = Mint, contentColor = Night)) {
                Text("SIGNALER UNE PLACE QUI SE LIBÈRE", fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
            if (departures > 0) Text("$departures signalement(s) de démonstration enregistré(s).", color = Mint, fontSize = 11.sp)
            Spacer(Modifier.height(8.dp))
            Text("Prototype : les places et probabilités affichées sont fictives. Les données temps réel seront intégrées ultérieurement.",
                color = Soft, fontSize = 10.sp, lineHeight = 14.sp)
        }

        NavigationBar(containerColor = Card) {
            listOf("Carte", "Alertes", "Favoris", "Profil").forEachIndexed { index, label ->
                NavigationBarItem(selected = tab == index, onClick = { tab = index },
                    icon = { Text(listOf("⌖", "♧", "♡", "●")[index], fontSize = 18.sp) },
                    label = { Text(label, fontSize = 10.sp) })
            }
        }
    }

    if (reportDialog) {
        AlertDialog(onDismissRequest = { reportDialog = false },
            title = { Text("Vous quittez votre place ?") },
            text = { Text("Dans cette version de démonstration, le signalement est enregistré localement. Le partage en temps réel sera ajouté avec le serveur communautaire.") },
            confirmButton = { TextButton(onClick = { departures++; reportDialog = false }) { Text("Signaler", color = Mint) } },
            dismissButton = { TextButton(onClick = { reportDialog = false }) { Text("Annuler") } })
    }
}

@Composable
private fun MapBadge(label: String, color: Color, modifier: Modifier = Modifier) {
    Box(modifier.size(34.dp).background(color, CircleShape), contentAlignment = Alignment.Center) {
        Text(label, color = Night, fontWeight = FontWeight.Black, fontSize = 11.sp)
    }
}

@Composable
private fun Stat(value: String, caption: String, modifier: Modifier = Modifier) {
    Column(modifier.background(Card, RoundedCornerShape(13.dp)).padding(10.dp)) {
        Text(value, color = Mint, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        Text(caption, color = Soft, fontSize = 9.sp, lineHeight = 12.sp)
    }
}

@Composable
private fun Spot(name: String, detail: String, distance: String, score: String, tint: Color, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().padding(vertical = 4.dp).background(Card, RoundedCornerShape(14.dp))
        .clickable(onClick = onClick).padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(40.dp).background(Color(0xFF1A3548), RoundedCornerShape(11.dp)), contentAlignment = Alignment.Center) {
            Text("P", color = tint, fontWeight = FontWeight.Black, fontSize = 18.sp)
        }
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text(name, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            Text(detail, color = Soft, fontSize = 9.sp)
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(score, color = Mint, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Text(distance, color = Soft, fontSize = 10.sp)
        }
    }
}
