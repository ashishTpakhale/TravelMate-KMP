package com.ash.travelmate.di

import com.ash.data.di.dataModule
import com.ash.domain.di.domainModule
import com.ash.presentation.di.presentationModule

val appModule = listOf(
    presentationModule, domainModule, dataModule
)