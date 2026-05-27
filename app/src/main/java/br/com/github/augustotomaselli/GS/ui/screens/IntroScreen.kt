package br.com.github.augustotomaselli.GS.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

// Classe auxiliar para organizar os dados dos slides
data class IntroPage(
    val title: String,
    val description: String,
    val icon: ImageVector,
    val color: Color
)

@Composable
fun IntroScreen(navController: NavController) {
    // Lista de "Slides" da introdução (Agora com ícones nativos)
    val pages = listOf(
        IntroPage(
            "Bem-vindo ao EcoOcean",
            "Sua plataforma para ajudar a preservar a vida marinha através da tecnologia.",
            Icons.Default.Star,
            Color(0xFF0277BD)
        ),
        IntroPage(
            "Mapeie a Poluição",
            "Encontrou lixo no mar? Identifique o local e o nível de gravidade no nosso mapa.",
            Icons.Default.LocationOn, // Ícone atualizado
            Color(0xFF00838F)
        ),
        IntroPage(
            "Seja um Voluntário",
            "Junte-se a missões de limpeza locais e acompanhe seu impacto no planeta.",
            Icons.Default.Favorite, // Ícone atualizado
            Color(0xFF2E7D32)
        )
    )

    // Estado que controla em qual slide estamos (0, 1 ou 2)
    var currentPage by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Área do Conteúdo (Slide)
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.Center
        ) {
            // Ícone do slide atual
            Icon(
                imageVector = pages[currentPage].icon,
                contentDescription = null,
                modifier = Modifier.size(120.dp),
                tint = pages[currentPage].color
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Título e Descrição com animação simples de troca
            Text(
                text = pages[currentPage].title,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = pages[currentPage].color,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = pages[currentPage].description,
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Indicadores de página (as bolinhas embaixo do texto)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                pages.forEachIndexed { index, _ ->
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .background(
                                color = if (index == currentPage) pages[currentPage].color else Color.LightGray,
                                shape = CircleShape
                            )
                    )
                }
            }
        }

        // Área dos Botões
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Botão Voltar (Só aparece a partir do segundo slide)
            if (currentPage > 0) {
                OutlinedButton(
                    onClick = { currentPage-- },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Voltar")
                }
            } else {
                // Espaçador para manter o botão "Próximo" na direita no primeiro slide
                Spacer(modifier = Modifier.weight(1f))
            }


            Button(
                onClick = {
                    if (currentPage < pages.size - 1) {
                        currentPage++
                    } else {
                        // Se for o último slide, vai para a Home
                        navController.navigate("home") {
                            popUpTo("intro") { inclusive = true }
                        }
                    }
                },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = pages[currentPage].color)
            ) {
                Text(if (currentPage == pages.size - 1) "Começar" else "Próximo")
            }
        }
    }
}