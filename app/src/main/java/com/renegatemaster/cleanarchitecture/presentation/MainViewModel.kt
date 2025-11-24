package com.renegatemaster.cleanarchitecture.presentation

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.renegatemaster.cleanarchitecture.domain.model.SaveUserNameParam
import com.renegatemaster.cleanarchitecture.domain.model.UserName
import com.renegatemaster.cleanarchitecture.domain.usecase.GetUserNameUseCase
import com.renegatemaster.cleanarchitecture.domain.usecase.SaveUserNameUseCase

class MainViewModel(
    private val getUserNameUseCase: GetUserNameUseCase,
    private val saveUserNameUseCase: SaveUserNameUseCase,
) : ViewModel() {

    private var mutableState = MutableLiveData<String>()
    val state: LiveData<String> = mutableState

    init {
        Log.d("!!!", "VM created")
    }

    override fun onCleared() {
        Log.d("!!!", "VM cleared")
        super.onCleared()
    }

    fun save(text: String) {
        val param = SaveUserNameParam(name = text)
        val result: Boolean = saveUserNameUseCase.execute(param = param)
        mutableState.value = "Saved result: $result"
    }

    fun load() {
        val userName: UserName = getUserNameUseCase.execute()
        mutableState.value = "${userName.firstName} ${userName.lastName}"
    }
}