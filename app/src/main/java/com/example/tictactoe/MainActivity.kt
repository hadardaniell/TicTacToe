package com.example.tictactoe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Modern Color Palette
val BackgroundColor = Color(0xFF121212)
val CellColor = Color(0xFF1E1E1E)
val CyanNeon = Color(0xFF03DAC5)        // Color for X
val PinkNeon = Color(0xFFCF6679)        // Color for O

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(modifier = Modifier.fillMaxSize(), color = BackgroundColor) {
                TicTacToeGame()
            }
        }
    }
}

@Composable
fun TicTacToeGame() {
    val board = remember { mutableStateListOf<String>().apply { addAll(List(9) { "" }) } }
    var currentPlayer by remember { mutableStateOf("X") }
    var winner by remember { mutableStateOf<String?>(null) }
    val isDraw = winner == null && board.all { it.isNotEmpty() }
    val isGameOver = winner != null || isDraw

    fun checkWin(): String? {
        val winPatterns = listOf(
            listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8),
            listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8),
            listOf(0, 4, 8), listOf(2, 4, 6)
        )
        for (pattern in winPatterns) {
            if (board[pattern[0]].isNotEmpty() &&
                board[pattern[0]] == board[pattern[1]] &&
                board[pattern[0]] == board[pattern[2]]) {
                return board[pattern[0]]
            }
        }
        return null
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        Text(
            text = "Tic Tac Toe",
            fontSize = 42.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color.White,
            modifier = Modifier.padding(bottom = 20.dp)
        )

        // Status Card with Dynamic Colors
        Card(
            colors = CardDefaults.cardColors(containerColor = CellColor),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth(0.8f).padding(bottom = 32.dp)
        ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(16.dp).fillMaxWidth()) {
                Text(
                    text = when {
                        winner != null -> "Player $winner Wins!"
                        isDraw -> "It's a Draw!"
                        else -> "Player $currentPlayer's Turn"
                    },
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    // DYNAMIC COLOR LOGIC HERE:
                    color = when (winner) {
                        "X" -> CyanNeon
                        "O" -> PinkNeon
                        else -> Color.White
                    }
                )
            }
        }

        // Game Grid
        Column(
            modifier = Modifier
                .background(Color.Black, RoundedCornerShape(12.dp))
                .padding(8.dp)
        ) {
            for (i in 0..2) {
                Row {
                    for (j in 0..2) {
                        val index = i * 3 + j
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(100.dp)
                                .padding(4.dp)
                                .background(CellColor, RoundedCornerShape(12.dp))
                                .clickable(enabled = board[index].isEmpty() && !isGameOver) {
                                    board[index] = currentPlayer
                                    val winResult = checkWin()
                                    if (winResult != null) {
                                        winner = winResult
                                    } else {
                                        currentPlayer = if (currentPlayer == "X") "O" else "X"
                                    }
                                }
                        ) {
                            Text(
                                text = board[index],
                                fontSize = 50.sp,
                                fontWeight = FontWeight.Black,
                                color = if (board[index] == "X") CyanNeon else PinkNeon
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        if (isGameOver) {
            Button(
                onClick = {
                    for (i in 0..8) board[i] = ""
                    winner = null
                    currentPlayer = "X"
                },
                colors = ButtonDefaults.buttonColors(containerColor = CyanNeon),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.height(55.dp).fillMaxWidth(0.6f)
            ) {
                Text("Play Again", color = BackgroundColor, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}