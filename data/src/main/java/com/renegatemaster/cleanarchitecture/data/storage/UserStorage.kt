package com.renegatemaster.cleanarchitecture.data.storage

import com.renegatemaster.cleanarchitecture.data.storage.model.User

interface UserStorage {

    fun save(user: User): Boolean

    fun get(): User
}