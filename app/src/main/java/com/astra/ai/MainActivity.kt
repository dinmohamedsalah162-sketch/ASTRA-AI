package com.astra.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Deep = Color(0xFF090B18)
private val Panel = Color(0xFF15182B)
private val Violet = Color(0xFF9274FF)
private val Cyan = Color(0xFF56D9F5)
private val Muted = Color(0xFF9BA3BD)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AstraApp() }
    }
}

private data class AstraTool(
    val title: String,
    val subtitle: String,
    val icon: ImageVector
)

@Composable
fun AstraApp() {
    var selectedTool by remember { mutableStateOf<String?>(null) }
    val tools = listOf(
        AstraTool("Screen Assistant", "Select, read and copy", Icons.Default.CropFree),
        AstraTool("Problem Solver", "Math and complex questions", Icons.Default.Calculate),
        AstraTool("Chat Translation", "Translate text on screen", Icons.Default.Translate),
        AstraTool("Voice Translation", "Live speech translation", Icons.Default.RecordVoiceOver),
        AstraTool("Video Dubbing", "Translated audio experience", Icons.Default.VideoLibrary),
        AstraTool("Ask ASTRA", "Talk to your AI assistant", Icons.Default.AutoAwesome)
    )

    MaterialTheme(
        colorScheme = darkColorScheme(
            background = Deep,
            surface = Panel,
            primary = Violet,
            secondary = Cyan
        )
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Deep
        ) {
            if (selectedTool == null) {
                HomeScreen(tools) { selectedTool = it }
            } else {
                ToolScreen(selectedTool!!) { selectedTool = null }
            }
        }
    }
}

@Composable
private fun HomeScreen(tools: List<AstraTool>, onToolClick: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF11152B), Deep, Color(0xFF090B18))
                )
            )
            .padding(horizontal = 20.dp, vertical = 22.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(
                        Brush.linearGradient(listOf(Violet, Cyan)),
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.AutoAwesome, null, tint = Color.White)
            }
            Spacer(Modifier.width(12.dp))
            Column {
                Text("ASTRA AI", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Text("YOUR INTELLIGENT COMPANION", fontSize = 9.sp, color = Muted, letterSpacing = 1.5.sp)
            }
            Spacer(Modifier.weight(1f))
            Icon(Icons.Default.Settings, contentDescription = "Settings", tint = Muted)
        }

        Spacer(Modifier.height(28.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        listOf(Color(0xFF29204F), Color(0xFF172D48), Color(0xFF171A31))
                    ),
                    RoundedCornerShape(26.dp)
                )
                .padding(20.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                Box(
                    modifier = Modifier
                        .size(116.dp)
                        .background(
                            Brush.radialGradient(listOf(Color(0xFFB8A6FF), Violet, Color(0xFF35316D))),
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.AutoAwesome, null, tint = Color.White, modifier = Modifier.size(48.dp))
                }
                Spacer(Modifier.height(14.dp))
                Text("Hello, I'm ASTRA.", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.SemiBold)
                Text(
                    "What can I help you with today?",
                    color = Color(0xFFD0D3E4),
                    fontSize = 13.sp
                )
                Spacer(Modifier.height(16.dp))
                Button(
                    onClick = { onToolClick("Ask ASTRA") },
                    colors = ButtonDefaults.buttonColors(containerColor = Violet),
                    shape = RoundedCornerShape(50.dp)
                ) {
                    Icon(Icons.Default.Mic, null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Talk to ASTRA")
                }
            }
        }

        Spacer(Modifier.height(25.dp))
        Text("SMART TOOLS", color = Muted, fontSize = 11.sp, letterSpacing = 2.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(tools) { tool ->
                ToolCard(tool) { onToolClick(tool.title) }
            }
        }

        Text(
            "ASTRA AI  •  FOUNDATION BUILD 0.1.0",
            color = Color(0xFF626B86),
            fontSize = 9.sp,
            letterSpacing = 1.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 12.dp)
        )
    }
}

@Composable
private fun ToolCard(tool: AstraTool, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(132.dp)
            .background(Panel, RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .padding(15.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Box(
            modifier = Modifier
                .size(39.dp)
                .background(Color(0xFF292447), RoundedCornerShape(13.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(tool.icon, null, tint = Cyan, modifier = Modifier.size(21.dp))
        }
        Column {
            Text(tool.title, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
            Spacer(Modifier.height(3.dp))
            Text(tool.subtitle, color = Muted, fontSize = 10.sp, lineHeight = 14.sp)
        }
    }
}

@Composable
private fun ToolScreen(title: String, onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Deep)
            .padding(22.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
            }
            Text(title, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(28.dp))
        Box(
            modifier = Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(22.dp)).padding(20.dp)
        ) {
            Column {
                Text("Coming in the next build", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(8.dp))
                Text(
                    "This module is part of the ASTRA AI foundation. We will connect its Android permissions and AI engine in the next development steps.",
                    color = Muted,
                    fontSize = 13.sp,
                    lineHeight = 20.sp
                )
            }
        }
    }
}
