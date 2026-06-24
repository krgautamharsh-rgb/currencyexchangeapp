package com.example.currencyexchangeapp.data.repo

import com.example.currencyexchangeapp.data.remote.ApiInterface
import com.example.currencyexchangeapp.data.remote.toCurrency
import com.example.currencyexchangeapp.data.remote.toExchange
import com.example.currencyexchangeapp.domain.model.Currency
import com.example.currencyexchangeapp.domain.model.ExchangeRate
import com.example.currencyexchangeapp.domain.repo.ExchangeRepository
import com.example.currencyexchangeapp.util.NetworkResponse
import java.lang.Exception
import javax.inject.Inject


class ExchangeRepoImpl @Inject constructor(
    private val api: ApiInterface
) : ExchangeRepository {

    override suspend fun getAllCurrencies(): NetworkResponse<List<Currency>> {
        return try {
            val response = api.getAllCurrencies()
            if (response.isSuccessful) {
                val currencies = response.body()
                currencies?.let {
                    NetworkResponse.Success(it.map { it.toCurrency() })
                } ?: NetworkResponse.Error("No currencies found")
            } else {
                NetworkResponse.Error(response.message())
            }

        } catch (e: Exception) {
            NetworkResponse.Error(e.message.toString())
        }
    }

    override suspend fun getExchangeRate(base: String): NetworkResponse<List<ExchangeRate>> {
        return try {
            val response = api.getExchangeRates(base)
            if (response.isSuccessful) {
                val rates = response.body()
                rates?.let {
                    if(rates.isEmpty()){
                        NetworkResponse.Error("empty exchange rates")
                    }
                    else {
                        NetworkResponse.Success(it.map { it.toExchange() })
                    }
                } ?: NetworkResponse.Error("No exchange rates found")
            } else {
                NetworkResponse.Error(response.message())
            }
        } catch (e: Exception) {
            NetworkResponse.Error(e.message.toString())
        }
    }
}