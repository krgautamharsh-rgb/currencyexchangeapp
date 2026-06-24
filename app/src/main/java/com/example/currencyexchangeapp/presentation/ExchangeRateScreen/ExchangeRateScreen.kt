package com.example.currencyexchangeapp.presentation.ExchangeRateScreen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.currencyexchangeapp.domain.model.Currency
import com.example.currencyexchangeapp.domain.model.ExchangeRate
import com.example.currencyexchangeapp.domain.model.ExchangeRateItem
import com.example.currencyexchangeapp.util.NetworkResponse

@Composable
fun ExchangeRateScreen(modifier: Modifier = Modifier) {

    val viewModel = hiltViewModel<ExchangeScreenViewModel>()
    val state by viewModel.exchangeScreenState.collectAsStateWithLifecycle()

    ExchangeRateComposable(state,viewModel::onEvent,modifier.systemBarsPadding())
}


@Composable
fun ExchangeRateComposable(state : ExchangeScreenState, onEvent : (ExchangeScreenActions) -> Unit, modifier: Modifier = Modifier) {

    LaunchedEffect(Unit) {
        onEvent(ExchangeScreenActions.LoadCurrencies)
    }

    var showDropDown by remember { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Decimal
                ),
                modifier = Modifier.padding(10.dp),
                value = state.amount,
                onValueChange = { onEvent(ExchangeScreenActions.OnAmountChanged(it)) }
            )

            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.weight(1f)
            ) {
                Row {
                    state.selectedCurrency?.let{Text(text = it)}
                    Icon(
                        imageVector = Icons.Default.ArrowDropDown,
                        contentDescription = "Select currency",
                        modifier = Modifier.clickable(
                            onClick = { showDropDown = !showDropDown }
                        )
                    )
                }
                DropdownMenu(
                    expanded = showDropDown,
                    onDismissRequest = { showDropDown = false },

                    ) {
                    val currencies = state.availableCurrencies
                    when (currencies) {
                        is NetworkResponse.Error -> Text("Failed to load")
                        NetworkResponse.Loading -> Text("Loading")
                        is NetworkResponse.Success -> {
                            currencies.data.forEach {
                                DropdownMenuItem(
                                    text = { Text(it.name) },
                                    onClick = {
                                        onEvent(
                                            ExchangeScreenActions.CurrencySelectionChanged(
                                                it.isoCode
                                            )
                                        )
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
        val exchangeRatesState = state.exchangeRates
        when(exchangeRatesState){
            is NetworkResponse.Error -> Text("error to load exchange rates")
            NetworkResponse.Loading -> Text("Loading")
            is NetworkResponse.Success -> {
               Grid(state.exchangeRatesItems)
            }
        }
    }
}

@Composable
fun Grid(list : List<ExchangeRateItem>, modifier: Modifier = Modifier) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(
            count = list.size
        ){ index ->
            val data = list[index]
            CellItem(data)
        }
    }
}

@Composable
fun CellItem(exchangeRateItem: ExchangeRateItem,modifier: Modifier = Modifier) {
    Card {
        Column(modifier = Modifier.padding(10.dp)) {
            Text(exchangeRateItem.amount.toString())
            Text(exchangeRateItem.quote)
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun prevCellItem(modifier: Modifier = Modifier) {
    CellItem(ExchangeRateItem(24.0,"adfaf"))
}


@Preview(showBackground = true)
@Composable
private fun prevExchangeRateComposable() {
    ExchangeRateComposable(
        ExchangeScreenState(
            amount = "2.0",
            selectedCurrency = "USD",
            availableCurrencies = NetworkResponse.Success(listOf(Currency(
                isoCode = "adfa",
                isoNumeric = "adfa",
                name = "afad",
                symbol = "dsfa",
                startDate = "sfad",
                endDate = "sdfa"
            ))),
            exchangeRates = NetworkResponse.Success(listOf(ExchangeRate(
                date = "adfasf",
                base = "asfa",
                quote = "afa",
                rate = 3.2
            ))),
            exchangeRatesItems = listOf(
                ExchangeRateItem(
                    amount = 12.0,
                    quote = "af"
                )
            )
        ),
        onEvent = {  },
    )
}

