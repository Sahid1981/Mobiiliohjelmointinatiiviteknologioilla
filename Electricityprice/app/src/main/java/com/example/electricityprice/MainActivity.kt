package com.example.electricityprice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge   
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Checkbox
import com.example.electricityprice.ui.theme.ElectricitypriceTheme
import kotlin.math.roundToInt


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ElectricitypriceTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CalculateElectricityPrice(modifier = Modifier.padding(innerPadding),)
                }
            }
        }
    }
}

@Composable
fun CalculateElectricityPrice(modifier: Modifier = Modifier) {
    var consumption: String by remember {mutableStateOf("")}
    var price: Int by remember { mutableIntStateOf(10) }
    var vat: Boolean by remember { mutableStateOf(false) }
    val pkwh: Float = price.toFloat()
    val kwh: Float = consumption.replace(',','.').toFloatOrNull() ?: 0.0f
    val result = pkwh / 100 * kwh * if (vat) 1.10f else 1.24F


    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier.padding(8.dp)
    ) {
        Text(
            text = "Cost of electricity",
            color = MaterialTheme.colorScheme.primary,
            fontSize = MaterialTheme.typography.titleLarge.fontSize,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = consumption,
            onValueChange = { consumption = it },
            label = { Text(text = "Consumption in Kwh") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Text(text = "Price/kWh %.2f".format(price / 100.0))
        Slider(
            value = price.toFloat(),
            onValueChange = { price = it.roundToInt() },
            valueRange = 0f..300f
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = vat,
                onCheckedChange = { vat = it }
            )
            Text(text = "VAT 10%")
        }
        Surface(
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text(
                text = "%.2f€".format(result),
                color = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.padding(12.dp)
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ElectricitypriceTheme {
        CalculateElectricityPrice()
    }
}