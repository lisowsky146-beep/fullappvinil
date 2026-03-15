package com.example.vinylcollection.ui.screens.estimation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.vinylcollection.ui.components.InfoCard
import com.example.vinylcollection.ui.viewmodel.VinylViewModel

@Composable
fun EstimationScreen(
    viewModel: VinylViewModel,
    innerPadding: PaddingValues
) {
    val records by viewModel.records.collectAsState()
    val total = records.mapNotNull { it.estimatedMedian }.sum()
    val totalMin = records.mapNotNull { it.estimatedMin }.sum()
    val totalMax = records.mapNotNull { it.estimatedMax }.sum()
    val pricedCount = records.count { it.estimatedMedian != null }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        InfoCard("Всего записей", records.size.toString())
        InfoCard("Оценённых релизов", pricedCount.toString())
        InfoCard("Минимальная стоимость", "$" + "%.2f".format(totalMin))
        InfoCard("Средняя стоимость", "$" + "%.2f".format(total))
        InfoCard("Максимальная стоимость", "$" + "%.2f".format(totalMax))
    }
}
