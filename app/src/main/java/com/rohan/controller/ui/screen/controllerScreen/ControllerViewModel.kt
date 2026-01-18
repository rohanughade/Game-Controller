package com.rohan.controller.ui.screen.controllerScreen

import androidx.lifecycle.ViewModel
import com.rohan.controller.domain.ControllerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ControllerViewModel @Inject constructor(private val controllerRepo: ControllerRepository) : ViewModel(){
    fun sendButton(id: Int,isDown: Boolean) = controllerRepo.sendButton(id,isDown)
    fun sendAxis(id: Int,x: Float,y: Float) = controllerRepo.sendAxis(id,x,y)
    fun sendShoulderButton(id: Int,buttonId: Int,isDown: Boolean) = controllerRepo.sendShoulderButton(id,buttonId,isDown)
    fun sendDPad(id: Int,isDown: Boolean) = controllerRepo.sendDpad(id,isDown)
}