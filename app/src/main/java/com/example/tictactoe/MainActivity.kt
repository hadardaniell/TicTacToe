package com.example.tictactoe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TicTacToeGame()
        }
    }
}

@Composable
fun TicTacToeGame() {
    // מצב של הלוח
    var board by remember { mutableStateOf(Array(9) { "" }) }
    var currentPlayer by remember { mutableStateOf("X") }
    var status by remember { mutableStateOf("Player X turn") }
    var gameOver by remember { mutableStateOf(false) }

    // פונקציה לבדוק ניצחון
    fun checkWin(): Boolean {
        val wins = listOf(
            listOf(0,1,2), listOf(3,4,5), listOf(6,7,8),
            listOf(0,3,6), listOf(1,4,7), listOf(2,5,8),
            listOf(0,4,8), listOf(2,4,6)
        )
        return wins.any { board[it[0]] == currentPlayer && board[it[1]] == currentPlayer && board[it[2]] == currentPlayer }
    }

    // פונקציה לאתחול המשחק
    fun resetGame() {
        board = Array(9) { "" }
        currentPlayer = "X"
        status = "Player X turn"
        gameOver = false
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        Text(
            text = status,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 20.dp)
        )

        // הלוח
        for (i in 0..2) {
            Row {
                for (j in 0..2) {
                    val index = i*3 + j
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(100.dp)
                            .border(2.dp, Color.Black, RoundedCornerShape(4.dp))
                            .background(Color.LightGray)
                            .clickable(enabled = !gameOver && board[index].isEmpty()) {
                                board[index] = currentPlayer
                                if (checkWin()) {
                                    status = "Player $currentPlayer won!"
                                    gameOver = true
                                } else if (board.all { it.isNotEmpty() }) {
                                    status = "It's a Draw!"
                                    gameOver = true
                                } else {
                                    currentPlayer = if (currentPlayer == "X") "O" else "X"
                                    status = "Player $currentPlayer turn"
                                }
                            }
                            .padding(16.dp)
                    ) {
                        Text(text = board[index], fontSize = 32.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (gameOver) {
            Button(onClick = { resetGame() }) {
                Text("Play Again")
            }
        }
    }
}
