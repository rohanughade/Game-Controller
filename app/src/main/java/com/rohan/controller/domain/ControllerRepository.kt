package com.rohan.controller.domain

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

interface ControllerRepository {
    val isHandShakeDone: StateFlow<Boolean>
    fun connect(ip:String)
    fun sendButton(id: Int,isDown: Boolean)
    fun sendAxis(id: Int,x: Float,y: Float)
    fun sendDpad(id: Int,isDown: Boolean)
    fun sendShoulderButton(shoulderId: Int,buttonId: Int,isDown: Boolean)
}


