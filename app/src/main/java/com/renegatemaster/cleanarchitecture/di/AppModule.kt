package com.renegatemaster.cleanarchitecture.di

import com.renegatemaster.cleanarchitecture.presentation.MainViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    viewModel<MainViewModel> {
        MainViewModel(
            getUserNameUseCase = get(),
            saveUserNameUseCase = get(),
        )
    }
}