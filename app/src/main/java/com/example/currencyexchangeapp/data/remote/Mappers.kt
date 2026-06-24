package com.example.currencyexchangeapp.data.remote

import com.example.currencyexchangeapp.data.remote.dto.CurrencyDto
import com.example.currencyexchangeapp.data.remote.dto.ExchangeRateDto
import com.example.currencyexchangeapp.domain.model.Currency
import com.example.currencyexchangeapp.domain.model.ExchangeRate

fun CurrencyDto.toCurrency() = Currency(
    isoCode = this.isoCode ?: "",
    isoNumeric = this.isoNumeric ?: "",
    name = this.name ?: "",
    symbol = this.symbol ?: "",
    startDate = this.startDate ?: "",
    endDate = this.endDate ?: ""
)

fun ExchangeRateDto.toExchange() = ExchangeRate(
    date = this.date ?: "",
    base = this.base ?: "",
    quote = this.quote ?: "",
    rate = this.rate ?: 1.0
)