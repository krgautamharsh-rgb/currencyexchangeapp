package com.example.currencyexchangeapp.presentation.ExchangeRateScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.currencyexchangeapp.domain.model.ExchangeRateItem
import com.example.currencyexchangeapp.domain.repo.ExchangeRepository
import com.example.currencyexchangeapp.util.NetworkResponse
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ExchangeScreenViewModel @Inject constructor(
    private val repository: ExchangeRepository
) : ViewModel() {

    private val _exchangeScreenState  = MutableStateFlow(ExchangeScreenState.initialValue())
    val exchangeScreenState = _exchangeScreenState.asStateFlow()
    private var computeJob : Job? = null

    fun computeNewRates(amount: String) {
        _exchangeScreenState.update {
            it.copy(
                amount = amount
            )
        }
        computeJob?.cancel()
        computeJob = viewModelScope.launch {
            delay(300)
            val amountValue = amount.toDoubleOrNull() ?: 0.0
            val rates = exchangeScreenState.value.exchangeRates
            when (rates) {
                is NetworkResponse.Success -> {
                    val newExchangeRateItems = rates.data.map {
                        ExchangeRateItem(
                            amount = it.rate * amountValue,
                            quote = it.quote
                        )
                    }
                    _exchangeScreenState.update {
                        it.copy(
                            amount = amount,
                            exchangeRatesItems = newExchangeRateItems
                        )
                    }
                }

                else -> {}

            }
        }
    }

    fun updateExchangeRates(actions: ExchangeScreenActions.CurrencySelectionChanged){
        viewModelScope.launch {
            val responseState = repository.getExchangeRate(actions.selectedCurrency)
            val exchangeItems = when(responseState){
                is NetworkResponse.Error -> emptyList()
                NetworkResponse.Loading -> emptyList()
                is NetworkResponse.Success -> responseState.data.map {
                    val amount = _exchangeScreenState.value.amount.toDoubleOrNull() ?: 0.0
                    ExchangeRateItem(
                        amount = amount * it.rate,
                        quote = it.quote
                    )
                }
            }

            _exchangeScreenState.update { it.copy(
                exchangeRates =  responseState,
                exchangeRatesItems = exchangeItems
            ) }
        }
    }

    fun onEvent(actions: ExchangeScreenActions){
        when(actions){
            is ExchangeScreenActions.CurrencySelectionChanged -> {
                updateExchangeRates(actions)
            }
            is ExchangeScreenActions.OnAmountChanged -> {
                computeNewRates(actions.amount)
            }

            ExchangeScreenActions.LoadCurrencies -> {
                viewModelScope.launch {
                  val currencies =  repository.getAllCurrencies()
                    _exchangeScreenState.update {
                        it.copy(
                            availableCurrencies = currencies
                        )
                    }
                }
            }
        }
    }
}