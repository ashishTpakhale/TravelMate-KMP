package com.ash.domain.di

import com.ash.domain.repository.ListingRepository
import com.ash.domain.usecases.GetAllListingUseCase
import org.koin.dsl.module

val domainModule = module {
    factory{
        GetAllListingUseCase(get<ListingRepository>())
    }
}