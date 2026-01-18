package com.rohan.controller.ui.screen.connectionScreen

import androidx.lifecycle.ViewModel
import com.rohan.controller.domain.ControllerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ConnectionViewModel @Inject constructor(private val controllerRepo: ControllerRepository) : ViewModel() {
    val isHandShakeDone = controllerRepo.isHandShakeDone
    fun connect(ip: String){
        controllerRepo.connect(ip)
    }



}