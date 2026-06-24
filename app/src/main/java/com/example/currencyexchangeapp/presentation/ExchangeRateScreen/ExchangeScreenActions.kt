package com.example.currencyexchangeapp.presentation.ExchangeRateScreen

sealed class ExchangeScreenActions {

    data class OnAmountChanged(val amount : String) : ExchangeScreenActions()
    data class CurrencySelectionChanged(val selectedCurrency : String) : ExchangeScreenActions()

    object LoadCurrencies : ExchangeScreenActions()
}