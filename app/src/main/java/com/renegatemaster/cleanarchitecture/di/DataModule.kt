package com.renegatemaster.cleanarchitecture.di

import com.renegatemaster.cleanarchitecture.data.repository.UserRepositoryImpl
import com.renegatemaster.cleanarchitecture.data.storage.UserStorage
import com.renegatemaster.cleanarchitecture.data.storage.sharedprefs.SharedPrefUserStorage
import com.renegatemaster.cleanarchitecture.domain.repository.UserRepository
import org.koin.dsl.module

val dataModule = module {

    single<UserStorage> {
        SharedPrefUserStorage(context = get())
    }

    single<UserRepository> {
        UserRepositoryImpl(userStorage = get())
    }
}