package com.example.currencyexchangeapp.data.remote

import com.example.currencyexchangeapp.data.remote.dto.CurrencyDto
import com.example.currencyexchangeapp.data.remote.dto.ExchangeRateDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiInterface {

    @GET("currencies")
    suspend fun getAllCurrencies() : Response<List<CurrencyDto>>

    @GET("rates")
    suspend fun getExchangeRates(
        @Query("base") base : String
    ) : Response<List<ExchangeRateDto>>

    companion object {
        const val BASE_URL = "https://api.frankfurter.dev/v2/"
    }

}


/* https://api.frankfurter.dev/v2/currencies */

/* https://api.frankfurter.dev/v2/rates */

/* https://api.frankfurter.dev/v2/rates?base=USD */