package com.example.currencyexchangeapp.domain.repo

import com.example.currencyexchangeapp.domain.model.Currency
import com.example.currencyexchangeapp.domain.model.ExchangeRate
import com.example.currencyexchangeapp.util.NetworkResponse

interface ExchangeRepository {

    suspend fun getAllCurrencies() : NetworkResponse<List<Currency>>

    suspend fun getExchangeRate(base : String) : NetworkResponse<List<ExchangeRate>>
}