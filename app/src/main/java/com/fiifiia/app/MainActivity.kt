
package com.fiifiia.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF080B0B)
private val Panel = Color(0xFF151B19)
private val NeonGreen = Color(0xFFB7FF35)
private val NeonCyan = Color(0xFF00E5F2)
private val White = Color(0xFFF2F5EF)
private val Gray = Color(0xFF9AA69C)

data class ChatMessage(
    val text: String,
    val isUser: Boolean
)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            FiiFiiIAApp()
        }
    }
}

@Composable
fun FiiFiiIAApp() {

    var message by remember { mutableStateOf("") }

    val messages = remember {
        mutableStateListOf<ChatMessage>()
    }

    MaterialTheme(
        colorScheme = darkColorScheme(
            background = Background,
            surface = Panel,
            primary = NeonGreen,
            secondary = NeonCyan
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Background)
                .padding(16.dp)
        ) {

            // BARRE DU HAUT

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(45.dp)
                        .background(
                            NeonGreen.copy(alpha = 0.13f),
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "F",
                        color = NeonGreen,
                        fontSize = 27.sp,
                        fontWeight = FontWeight.Black
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        "FiiFii IA",
                        color = White,
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        "INTELLIGENCE ARTIFICIELLE",
                        color = NeonCyan,
                        fontSize = 9.sp,
                        letterSpacing = 2.sp
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                Text(
                    "●",
                    color = NeonGreen,
                    fontSize = 17.sp
                )
            }

            HorizontalDivider(
                color = NeonGreen.copy(alpha = 0.25f)
            )

            // ZONE DE CONVERSATION

            if (messages.isEmpty()) {

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {

                    Text(
                        "FiiFii IA",
                        color = NeonGreen,
                        fontSize = 35.sp,
                        fontWeight = FontWeight.Black
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        "Que puis-je faire pour toi ?",
                        color = White,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Medium
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        "Pose-moi une question,\npartage une idée ou lance un projet.",
                        color = Gray,
                        fontSize = 14.sp,
                        lineHeight = 21.sp
                    )

                    Spacer(modifier = Modifier.height(28.dp))

                    SuggestionCard(
                        "💬  Discuter avec mon IA"
                    )

                    SuggestionCard(
                        "✍️  Écrire ou corriger un texte"
                    )

                    SuggestionCard(
                        "🌍  Traduire un texte"
                    )

                    SuggestionCard(
                        "📷  Analyser une photo"
                    )
                }

            } else {

                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentPadding = PaddingValues(vertical = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {

                    items(messages) { item ->

                        MessageBubble(item)
                    }
                }
            }

            // BARRE DE SAISIE

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Panel,
                        RoundedCornerShape(22.dp)
                    )
                    .padding(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                BasicTextField(
                    value = message,
                    onValueChange = { message = it },
                    modifier = Modifier
                        .weight(1f)
                        .padding(10.dp),
                    textStyle = androidx.compose.ui.text.TextStyle(
                        color = White,
                        fontSize = 15.sp
                    ),
                    decorationBox = { innerTextField ->

                        Box {
                            if (message.isEmpty()) {
                                Text(
                                    "Écris ton message...",
                                    color = Gray,
                                    fontSize = 14.sp
                                )
                            }

                            innerTextField()
                        }
                    }
                )

                Button(
                    onClick = {
                        if (message.isNotBlank()) {
                            messages.add(
                                ChatMessage(message.trim(), true)
                            )
                            message = ""
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NeonGreen,
                        contentColor = Background
                    ),
                    shape = CircleShape,
                    contentPadding = PaddingValues(0.dp),
                    modifier = Modifier.size(46.dp)
                ) {
                    Text(
                        "➤",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                "FiiFii IA • Votre assistant intelligent",
                color = Gray.copy(alpha = 0.7f),
                fontSize = 10.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}

@Composable
fun SuggestionCard(text: String) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp)
            .background(
                Panel,
                RoundedCornerShape(14.dp)
            )
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text,
            color = White,
            fontSize = 14.sp
        )
    }
}

@Composable
fun MessageBubble(message: ChatMessage) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isUser) {
            Arrangement.End
        } else {
            Arrangement.Start
        }
    ) {

        Box(
            modifier = Modifier
                .widthIn(max = 300.dp)
                .background(
                    if (message.isUser) {
                        Color(0xFF26351B)
                    } else {
                        Panel
                    },
                    RoundedCornerShape(18.dp)
                )
                .padding(14.dp)
        ) {

            Text(
                message.text,
                color = White,
                fontSize = 15.sp
            )
        }
    }
}
