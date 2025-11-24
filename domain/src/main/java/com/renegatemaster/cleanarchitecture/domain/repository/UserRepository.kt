package com.renegatemaster.cleanarchitecture.domain.repository

import com.renegatemaster.cleanarchitecture.domain.model.SaveUserNameParam
import com.renegatemaster.cleanarchitecture.domain.model.UserName

interface UserRepository {

    fun saveName(saveParam: SaveUserNameParam): Boolean

    fun getName(): UserName
}