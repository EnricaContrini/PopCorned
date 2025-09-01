package com.example.popcorned.ui.screens.statistic

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Movie
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color as ComposeColor
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.popcorned.data.database.Place

@Composable
fun StatisticScreen(state: List<Place>, navController: NavHostController) {

    //controllo
    if (state.isEmpty()) {
        NoItemsPlaceholder()
        return
    }

    val categoryTotals = state.groupBy { it.category }
        .mapValues { it.value.sumOf { place -> place.rating } }

    // Colori associati alle categorie
    val colors = listOf(
        Color(0xFFf7ac57), Color(0xFFed7aff), Color(0xFFfc72a9), Color(0xFF8aadff), Color(0xFFfcf390), Color(0xFF8dfcd4)

    )


    // Calcola il totale generale
    val totalAmount = categoryTotals.values.sum()

    // Calcolare la percentuale per ogni categoria
    val categoryWithPercentage = categoryTotals.toList().map { (category, total) ->
        val percentage = (total / totalAmount) * 100
        Triple(category, total, percentage) // Ritorna un Triple (categoria, totale, percentuale)
    }

    // Ordinare la lista in base alla percentuale, in ordine decrescente
    val sortedCategoryWithPercentage = categoryWithPercentage.sortedByDescending { it.third }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Visualizza il grafico a torta
        PieChartView(categoryTotals, colors)

        // Distanza tra il grafico e la lista
        Spacer(modifier = Modifier.height(110.dp))

        // Lista delle categorie
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp), // distanza tra le categorie
            contentPadding = PaddingValues(bottom = 80.dp)
        ) {
            items(sortedCategoryWithPercentage) { (category, total, percentage) ->
                val color = colors[categoryTotals.keys.toList().indexOf(category) % colors.size]
                CategoryTotalItem(category, total, percentage, color)
            }
        }
    }
}

@Composable
fun CategoryTotalItem(category: String, total: Double, percentage: Double, color: ComposeColor) {
    Card(
        colors = CardDefaults.cardColors(containerColor = color),
        elevation = CardDefaults.elevatedCardElevation(4.dp),
        modifier = Modifier.fillMaxWidth().padding(6.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = category, style = MaterialTheme.typography.bodyLarge)
            Text(text = "${"%.2f".format(percentage)}%", style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Composable
fun PieChartView(categoryTotals: Map<String, Double>, colors: List<ComposeColor>) {
    val totalAmount = categoryTotals.values.sum()
    val categories = categoryTotals.keys.toList()
    val angles = categoryTotals.values.map { ((it / totalAmount) * 360f).toFloat() }

    // Disegna il grafico a torta
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
    ) {
        androidx.compose.foundation.Canvas(modifier = Modifier.fillMaxSize()) {
            var startAngle = 0f

            categories.forEachIndexed { index, category ->
                val sweepAngle = angles[index]
                val color = colors[index % colors.size]

                drawArc(
                    color = color,
                    startAngle = startAngle,
                    sweepAngle = sweepAngle,
                    useCenter = true,
                    size = size.copy(600f, 600f),
                    topLeft = center.copy(x = center.x - 300f, y = center.y - 100f)
                )

                startAngle += sweepAngle
            }
        }
    }
}




@Composable
fun NoItemsPlaceholder(modifier: Modifier = Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        Icon(
            Icons.Outlined.Movie, "Movie icon",
            modifier = Modifier
                .padding(bottom = 16.dp)
                .size(48.dp),
            tint = Color.Black
        )
        Text(
            "No Movie",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.secondary,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            "Back to the Home and add a new movie.",
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
