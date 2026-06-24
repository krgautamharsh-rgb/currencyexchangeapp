package com.example.currencyexchangeapp.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ExchangeRateDto(
    @field:SerializedName("date")
    val date : String?,
    @field:SerializedName("base")
    val base : String?,
    @field:SerializedName("quote")
    val quote : String?,
    @field:SerializedName("rate")
    val rate : Double?
)
