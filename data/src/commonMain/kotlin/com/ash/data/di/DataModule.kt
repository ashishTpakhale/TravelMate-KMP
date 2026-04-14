package com.ash.data.di

import com.ash.data.datasource.DummyDataSource
import com.ash.data.repository.ListingRepositoryImpl
import com.ash.domain.repository.ListingRepository
import org.koin.dsl.module

val dataModule= module {
    single { DummyDataSource() }

    single<ListingRepository> {
        ListingRepositoryImpl(get())
    }
}