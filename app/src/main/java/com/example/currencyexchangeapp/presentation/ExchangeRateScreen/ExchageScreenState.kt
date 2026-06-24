package com.example.currencyexchangeapp.presentation.ExchangeRateScreen

import androidx.compose.runtime.Immutable
import com.example.currencyexchangeapp.domain.model.Currency
import com.example.currencyexchangeapp.domain.model.ExchangeRate
import com.example.currencyexchangeapp.domain.model.ExchangeRateItem
import com.example.currencyexchangeapp.util.NetworkResponse

@Immutable
data class ExchangeScreenState (
    val amount : String,
    val selectedCurrency : String?= null,
    val availableCurrencies : NetworkResponse<List<Currency>>,
    val exchangeRates : NetworkResponse<List<ExchangeRate>>,
    val exchangeRatesItems : List<ExchangeRateItem>
) {
    companion object {
        fun initialValue() = ExchangeScreenState(
            amount = "",
            availableCurrencies = NetworkResponse.Success(emptyList()),
            exchangeRatesItems = emptyList(),
            exchangeRates =  NetworkResponse.Success(emptyList())
        )
    }
}