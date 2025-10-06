package hu.hdmi.kopapirollo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import hu.hdmi.kopapirollo.ui.theme.KoPapirOlloTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KoPapirOlloTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    GameScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

enum class Choice(val display: String) {
    KO("Kő"),
    PAPIR("Papír"),
    OLLO("Olló")
}

fun getRandomChoice(): Choice {
    return Choice.entries[Random.nextInt(3)]
}

fun getResult(player: Choice, computer: Choice): String {
    return if (player == computer) {
        "Döntetlen"
    } else if (
        (player == Choice.KO && computer == Choice.OLLO) ||
        (player == Choice.PAPIR && computer == Choice.KO) ||
        (player == Choice.OLLO && computer == Choice.PAPIR)
    ) {
        "Nyertél"
    } else {
        "Vesztettél"
    }
}

@Composable
fun GameScreen(modifier: Modifier = Modifier) {
    var playerChoice by remember { mutableStateOf<Choice?>(null) }
    var computerChoice by remember { mutableStateOf<Choice?>(null) }
    var result by remember { mutableStateOf("") }
    var winCount by remember { mutableIntStateOf(0) }

    fun getBackgroundColor(result: String): Color {
        return when (result) {
            "Nyertél" -> Color(0xFFB9F6CA)
            "Vesztettél" -> Color(0xFFFF8A80)
            "Döntetlen" -> Color.Gray
            else -> Color.White
        }
    }

    val backgroundColor = getBackgroundColor(result)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Győzelmek: $winCount", modifier = Modifier.padding(bottom = 24.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(onClick = {
                val player = Choice.KO
                val computer = getRandomChoice()
                val res = getResult(player, computer)
                playerChoice = player
                computerChoice = computer
                result = res
                if (res == "Nyertél") winCount++
            }) {
                Text("🪨")
            }
            Button(onClick = {
                val player = Choice.PAPIR
                val computer = getRandomChoice()
                val res = getResult(player, computer)
                playerChoice = player
                computerChoice = computer
                result = res
                if (res == "Nyertél") winCount++
            }) {
                Text("✋")
            }
            Button(onClick = {
                val player = Choice.OLLO
                val computer = getRandomChoice()
                val res = getResult(player, computer)
                playerChoice = player
                computerChoice = computer
                result = res
                if (res == "Nyertél") winCount++
            }) {
                Text("✂️️")
            }
        }
        Spacer(modifier = Modifier.height(32.dp))
        if (playerChoice != null && computerChoice != null) {
            Text("Játékos választása: ${playerChoice!!.display}")
            Text("Gép választása: ${computerChoice!!.display}")
            Text("Eredmény: $result")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    KoPapirOlloTheme {
        GameScreen()
    }
}