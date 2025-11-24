package com.renegatemaster.cleanarchitecture.di

import com.renegatemaster.cleanarchitecture.domain.usecase.GetUserNameUseCase
import com.renegatemaster.cleanarchitecture.domain.usecase.SaveUserNameUseCase
import org.koin.dsl.module

val domainModule = module {

    factory<GetUserNameUseCase> {
        GetUserNameUseCase(get())
    }

    factory<SaveUserNameUseCase> {
        SaveUserNameUseCase(get())
    }
}