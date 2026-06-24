package com.example.currencyexchangeapp.data.remote.dto

import com.google.gson.annotations.SerializedName

data class CurrencyDto (
    @field:SerializedName("iso_code")
    val isoCode : String?,
    @field:SerializedName("iso_numeric")
    val isoNumeric: String?,
    @field:SerializedName("name")
    val name : String?,
    @field:SerializedName("symbol")
    val symbol : String?,
    @field:SerializedName("start_date")
    val startDate : String?,
    @field:SerializedName("end_date")
    val endDate : String?
)