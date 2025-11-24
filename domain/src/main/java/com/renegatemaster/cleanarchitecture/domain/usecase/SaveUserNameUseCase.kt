package com.renegatemaster.cleanarchitecture.domain.usecase

import com.renegatemaster.cleanarchitecture.domain.model.SaveUserNameParam
import com.renegatemaster.cleanarchitecture.domain.repository.UserRepository

class SaveUserNameUseCase(private val userRepository: UserRepository) {

    fun execute(param: SaveUserNameParam): Boolean {
        val result = userRepository.saveName(saveParam = param)
        return result
    }
}