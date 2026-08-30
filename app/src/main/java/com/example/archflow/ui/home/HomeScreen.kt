package com.example.archflow.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.archflow.R

private val ArchBackground = Color(0xFFF4F0E8)
private val ArchGraphite = Color(0xFF252422)
private val ArchTerracotta = Color(0xFFB65F45)
private val ArchSecondary = Color(0xFF746F68)
private val ArchBorder = Color(0xFFD7D0C6)

private data class ArchitectureStyle(
    val number: String,
    val id: String,
    val title: String,
    val description: String,
    val imageRes: Int
)

private val styleList = listOf(
    ArchitectureStyle(
        "01", 
        "gothic", 
        "GÓTICO", 
        "Verticalidade, luz e monumentalidade.",
        R.drawable.gothic_notre_dame
    ),
    ArchitectureStyle(
        "02", 
        "classical", 
        "CLÁSSICO", 
        "Proporção, ordem e simetria.",
        R.drawable.classical_parthenon
    ),
    ArchitectureStyle(
        "03", 
        "brutalist", 
        "BRUTALISTA", 
        "Estrutura, materialidade e expressão.",
        R.drawable.brutalist_barbican
    ),
    ArchitectureStyle(
        "04", 
        "contemporary", 
        "CONTEMPORÂNEO", 
        "Tecnologia, liberdade e novas formas.",
        R.drawable.contemporary_heydar
    )
)

@Composable
fun HomeScreen(
    onSignOut: () -> Unit,
    onNavigateToDetail: (String) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ArchBackground)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 28.dp)
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "ARCHFLOW",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = ArchGraphite,
                    letterSpacing = 3.sp
                )
                TextButton(
                    onClick = onSignOut,
                    modifier = Modifier.testTag("home_signout")
                ) {
                    Text(
                        text = "Sair",
                        color = ArchTerracotta,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            // Introduction
            Box(
                modifier = Modifier
                    .width(40.dp)
                    .height(2.dp)
                    .background(ArchTerracotta)
            )
            
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Evolução Arquitetônica",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = ArchGraphite
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Quatro estilos que transformaram a forma de pensar e construir espaços pelo mundo.",
                fontSize = 15.sp,
                lineHeight = 22.sp,
                color = ArchSecondary
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Editorial List
            styleList.forEach { style ->
                ArchitectureStyleItem(
                    number = style.number,
                    title = style.title,
                    description = style.description,
                    imageRes = style.imageRes,
                    styleId = style.id,
                    onClick = onNavigateToDetail
                )
                HorizontalDivider(color = ArchBorder, thickness = 1.dp)
            }
            
            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Composable
private fun ArchitectureStyleItem(
    number: String,
    title: String,
    description: String,
    imageRes: Int,
    styleId: String,
    onClick: (String) -> Unit
) {
    val contentDescription = when (styleId) {
        "gothic" -> "Arquitetura gótica — Catedral de Notre-Dame"
        "classical" -> "Arquitetura clássica — Partenon"
        "brutalist" -> "Arquitetura brutalista — Barbican Estate"
        "contemporary" -> "Arquitetura contemporânea — Heydar Aliyev Center"
        else -> ""
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("style_$styleId")
            .clickable { onClick(styleId) }
            .padding(vertical = 24.dp)
    ) {
        Text(
            text = number,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = ArchTerracotta
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = title,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = ArchGraphite,
            letterSpacing = 1.sp
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = description,
            fontSize = 14.sp,
            color = ArchSecondary
        )
        Spacer(modifier = Modifier.height(16.dp))
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = contentDescription,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 9f)
                .clip(RoundedCornerShape(8.dp)),
            contentScale = ContentScale.Crop
        )
    }
}
