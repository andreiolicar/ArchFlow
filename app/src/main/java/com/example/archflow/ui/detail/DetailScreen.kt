package com.example.archflow.ui.detail

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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

private data class ReferenceWork(
    val name: String,
    val location: String,
    val imageRes: Int
)

private data class ArchitectureStyleDetail(
    val id: String,
    val number: String,
    val title: String,
    val tagline: String,
    val introduction: String,
    val characteristics: List<String>,
    val referenceWorks: List<ReferenceWork>
)

private val styleDetails = mapOf(
    "gothic" to ArchitectureStyleDetail(
        id = "gothic",
        number = "01",
        title = "GÓTICO",
        tagline = "Verticalidade, luz e monumentalidade.",
        introduction = "Surgida na Europa medieval, a arquitetura gótica buscou criar espaços altos e luminosos, utilizando soluções estruturais que permitiram ampliar aberturas e elevar as construções.",
        characteristics = listOf(
            "Arcos ogivais",
            "Abóbadas nervuradas",
            "Arcobotantes e grandes vitrais"
        ),
        referenceWorks = listOf(
            ReferenceWork("Catedral de Notre-Dame", "Paris, França", R.drawable.gothic_notre_dame),
            ReferenceWork("Catedral de Colônia", "Colônia, Alemanha", R.drawable.gothic_cologne)
        )
    ),
    "classical" to ArchitectureStyleDetail(
        id = "classical",
        number = "02",
        title = "CLÁSSICO",
        tagline = "Proporção, ordem e simetria.",
        introduction = "A arquitetura clássica desenvolveu-se na Antiguidade greco-romana e tornou proporção, equilíbrio e organização formal referências duradouras para a arquitetura ocidental.",
        characteristics = listOf(
            "Colunas e ordens arquitetônicas",
            "Simetria e proporção",
            "Frontões e formas geométricas"
        ),
        referenceWorks = listOf(
            ReferenceWork("Partenon", "Atenas, Grécia", R.drawable.classical_parthenon),
            ReferenceWork("Panteão", "Roma, Itália", R.drawable.classical_pantheon)
        )
    ),
    "brutalist" to ArchitectureStyleDetail(
        id = "brutalist",
        number = "03",
        title = "BRUTALISTA",
        tagline = "Estrutura, materialidade e expressão.",
        introduction = "Associada principalmente à segunda metade do século XX, a arquitetura brutalista destaca a estrutura e os materiais de forma direta, criando volumes marcantes e uma expressão visual robusta.",
        characteristics = listOf(
            "Concreto aparente",
            "Volumes geométricos marcantes",
            "Estrutura e materiais expostos"
        ),
        referenceWorks = listOf(
            ReferenceWork("Barbican Estate", "Londres, Reino Unido", R.drawable.brutalist_barbican),
            ReferenceWork("Habitat 67", "Montreal, Canadá", R.drawable.brutalist_habitat67)
        )
    ),
    "contemporary" to ArchitectureStyleDetail(
        id = "contemporary",
        number = "04",
        title = "CONTEMPORÂNEO",
        tagline = "Tecnologia, liberdade e novas formas.",
        introduction = "A arquitetura contemporânea reúne diferentes abordagens atuais, explorando novas tecnologias, materiais, sustentabilidade e maior liberdade formal na criação dos espaços.",
        characteristics = listOf(
            "Experimentação de formas e materiais",
            "Integração de tecnologia",
            "Busca por eficiência e sustentabilidade"
        ),
        referenceWorks = listOf(
            ReferenceWork("Heydar Aliyev Center", "Baku, Azerbaijão", R.drawable.contemporary_heydar),
            ReferenceWork("The Shard", "Londres, Reino Unido", R.drawable.contemporary_shard)
        )
    )
)

@Composable
fun DetailScreen(
    styleId: String,
    onBack: () -> Unit
) {
    val detail = styleDetails[styleId]

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ArchBackground)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        if (detail == null) {
            NotFoundContent(onBack)
        } else {
            DetailContent(detail, onBack)
        }
    }
}

@Composable
private fun NotFoundContent(onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(28.dp)
            .testTag("detail_not_found")
    ) {
        BackButton(onBack)
        Spacer(modifier = Modifier.height(40.dp))
        Text(
            text = "Estilo não encontrado",
            fontSize = 18.sp,
            color = ArchGraphite,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun DetailContent(detail: ArchitectureStyleDetail, onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 28.dp)
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        BackButton(onBack)
        
        Spacer(modifier = Modifier.height(40.dp))
        
        Text(
            text = detail.number,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = ArchTerracotta
        )
        
        Text(
            text = detail.title,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = ArchGraphite,
            modifier = Modifier.testTag("detail_title")
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Text(
            text = detail.tagline,
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
            color = ArchGraphite
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Text(
            text = detail.introduction,
            fontSize = 15.sp,
            lineHeight = 22.sp,
            color = ArchSecondary
        )
        
        Spacer(modifier = Modifier.height(40.dp))
        HorizontalDivider(color = ArchBorder)
        Spacer(modifier = Modifier.height(32.dp))
        
        EditorialSection(title = "CARACTERÍSTICAS") {
            Column(modifier = Modifier.testTag("detail_characteristics")) {
                detail.characteristics.forEach { characteristic ->
                    Text(
                        text = "— $characteristic",
                        fontSize = 15.sp,
                        color = ArchGraphite,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                }
            }
        }
        
        Spacer(modifier = Modifier.height(40.dp))
        HorizontalDivider(color = ArchBorder)
        Spacer(modifier = Modifier.height(32.dp))
        
        EditorialSection(title = "OBRAS DE REFERÊNCIA") {
            Column(modifier = Modifier.testTag("detail_reference_works")) {
                detail.referenceWorks.forEachIndexed { index, work ->
                    Column(modifier = Modifier.padding(vertical = 12.dp)) {
                        Image(
                            painter = painterResource(id = work.imageRes),
                            contentDescription = "Foto de ${work.name}",
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(16f / 10f)
                                .clip(RoundedCornerShape(8.dp)),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = work.name,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = ArchGraphite
                        )
                        Text(
                            text = work.location,
                            fontSize = 14.sp,
                            color = ArchSecondary
                        )
                    }
                    if (index < detail.referenceWorks.size - 1) {
                        Spacer(modifier = Modifier.height(24.dp))
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.height(40.dp))
    }
}

@Composable
private fun BackButton(onBack: () -> Unit) {
    Text(
        text = "← Voltar",
        color = ArchTerracotta,
        fontSize = 16.sp,
        fontWeight = FontWeight.Medium,
        modifier = Modifier
            .clickable { onBack() }
            .testTag("detail_back")
    )
}

@Composable
private fun EditorialSection(title: String, content: @Composable () -> Unit) {
    Column {
        Text(
            text = title,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp,
            color = ArchGraphite
        )
        Spacer(modifier = Modifier.height(16.dp))
        content()
    }
}
