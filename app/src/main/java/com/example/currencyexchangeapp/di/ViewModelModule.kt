package com.example.currencyexchangeapp.di

import com.example.currencyexchangeapp.data.repo.ExchangeRepoImpl
import com.example.currencyexchangeapp.domain.repo.ExchangeRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped

@Module
@InstallIn(ViewModelComponent::class)
interface ViewModelModule {

    @Binds
    @ViewModelScoped
    fun provideRepository(repoImpl: ExchangeRepoImpl) : ExchangeRepository
}