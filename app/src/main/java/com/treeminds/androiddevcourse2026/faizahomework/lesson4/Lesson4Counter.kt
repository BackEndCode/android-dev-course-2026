package com.treeminds.androiddevcourse2026.faizahomework.lesson4

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.treeminds.androiddevcourse2026.ui.theme.AndroidDevCourse2026Theme
import com.treeminds.androiddevcourse2026.ui.theme.AppTextBodyStyle
import com.treeminds.androiddevcourse2026.ui.theme.AppTextBodyStyleSmall
import com.treeminds.androiddevcourse2026.ui.theme.Purple40

/**
 * Lesson 4.1 — remember + mutableStateOf (Counter)
 *
 * State is data that can change over time.
 * When state changes, Compose redraws (recomposes) the UI that reads it.
 *
 * - remember { ... } keeps the value across recompositions
 * - mutableIntStateOf(0) creates an Int state you can update
 * - count++ updates state → Text shows the new number
 */
@Composable
fun CounterDemo() {
    var count by remember { mutableIntStateOf(0) }
    var name by remember { mutableStateOf("Hello") }
    var colors = remember { mutableListOf<String>() }
    //val colorList = remember {mutableStateListOf("white", "black", "green", "yellow") }


    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            var counter = 0
            Text(
                text = "Count: $count and the counter value is: $name color names $colors",
                style = AppTextBodyStyle,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Tap + or −. The number updates because state changed.",
                style = AppTextBodyStyleSmall,
                color = Purple40
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(onClick = {
                    count--
                    counter--
                }) {
                    Text(text = "−")
                }
                Button(onClick = {
                    count++
                    counter++
                    name = "Hello"
                    name += "Faiza"
                    val colrs = listOf<String>("black", "blue", "white")
                    colors.addAll(colrs)


                   // colorList.addAll(listOf("white", "black", "green", "yellow"))

                }) {
                    Text(text = "+")
                }
                Button(onClick = {
                    count = 0
                    counter = 0
                }) {
                    Text(text = "Reset")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CounterDemoPreview() {
    AndroidDevCourse2026Theme {
        CounterDemo()
    }
}
