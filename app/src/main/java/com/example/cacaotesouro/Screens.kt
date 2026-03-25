package com.example.cacaotesouro

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ── Tela Inicial ──────────────────────────────────────────
@Composable
fun HomeScreen(onStart: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("🗺️ Caça ao Tesouro", fontSize = 28.sp)
        Spacer(modifier = Modifier.height(32.dp))
        Button(onClick = onStart) {
            Text("Iniciar Caça ao Tesouro")
        }
    }
}

// ── Tela de Pista Genérica ────────────────────────────────
@Composable
fun ClueScreen(
    clueNumber: Int,
    clueText: String,
    answer: String,
    onNext: () -> Unit,
    onBack: () -> Unit
) {
    var userAnswer by remember { mutableStateOf("") }
    var showError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Pista $clueNumber", fontSize = 22.sp)
        Spacer(modifier = Modifier.height(16.dp))
        Text(clueText, fontSize = 16.sp)
        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = userAnswer,
            onValueChange = {
                userAnswer = it
                showError = false
            },
            label = { Text("Sua resposta") },
            modifier = Modifier.fillMaxWidth()
        )

        if (showError) {
            Spacer(modifier = Modifier.height(8.dp))
            Text("❌ Resposta incorreta! Tente novamente.", color = MaterialTheme.colorScheme.error)
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(onClick = onBack) { Text("Voltar") }
            Button(onClick = {
                if (userAnswer.trim().lowercase() == answer.lowercase()) {
                    onNext()
                } else {
                    showError = true
                }
            }) { Text("Próxima Pista") }
        }
    }
}

// ── Tela do Tesouro ───────────────────────────────────────
@Composable
fun TreasureScreen(elapsedSeconds: Long, onRestart: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("🏆", fontSize = 64.sp)
        Spacer(modifier = Modifier.height(16.dp))
        Text("Parabéns! Você encontrou o tesouro!", fontSize = 22.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Tempo: ${elapsedSeconds}s", fontSize = 16.sp)
        Spacer(modifier = Modifier.height(32.dp))
        Button(onClick = onRestart) { Text("Jogar Novamente") }
    }
}