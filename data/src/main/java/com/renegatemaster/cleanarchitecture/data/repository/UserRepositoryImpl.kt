package com.renegatemaster.cleanarchitecture.data.repository

import com.renegatemaster.cleanarchitecture.data.storage.model.User
import com.renegatemaster.cleanarchitecture.data.storage.UserStorage
import com.renegatemaster.cleanarchitecture.domain.model.SaveUserNameParam
import com.renegatemaster.cleanarchitecture.domain.model.UserName
import com.renegatemaster.cleanarchitecture.domain.repository.UserRepository

class UserRepositoryImpl(private val userStorage: UserStorage) : UserRepository {

    override fun saveName(saveParam: SaveUserNameParam): Boolean {
        val user = mapToStorage(saveParam)
        return userStorage.save(user)
    }

    override fun getName(): UserName {
        val user = userStorage.get()
        return mapToDomain(user)
    }

    private fun mapToStorage(saveParam: SaveUserNameParam): User {
        return User(firstName = saveParam.name, lastName = "")
    }

    private fun mapToDomain(user: User): UserName {
        return UserName(firstName = user.firstName, lastName = user.lastName)
    }
}