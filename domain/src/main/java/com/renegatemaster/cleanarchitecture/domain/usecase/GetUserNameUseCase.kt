package com.renegatemaster.cleanarchitecture.domain.usecase

import com.renegatemaster.cleanarchitecture.domain.model.UserName
import com.renegatemaster.cleanarchitecture.domain.repository.UserRepository

class GetUserNameUseCase(private val userRepository: UserRepository) {

    fun execute(): UserName {
        return userRepository.getName()
    }
}