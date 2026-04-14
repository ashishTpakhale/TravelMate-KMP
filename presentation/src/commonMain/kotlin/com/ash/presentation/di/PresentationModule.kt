package com.ash.presentation.di

import com.ash.presentation.listings.TravelListingViewModel
import org.koin.dsl.module
import org.koin.core.module.dsl.viewModel

val presentationModule = module {
    viewModel {
        TravelListingViewModel(get())
    }
}