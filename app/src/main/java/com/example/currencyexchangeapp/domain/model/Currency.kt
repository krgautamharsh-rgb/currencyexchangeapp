package com.example.currencyexchangeapp.domain.model

data class Currency (
    val isoCode : String,
    val isoNumeric: String,
    val name : String,
    val symbol : String,
    val startDate : String,
    val endDate : String
)