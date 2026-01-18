package com.rohan.controller.data

import com.rohan.controller.domain.ControllerRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

class ControllerRepositoryImp @Inject constructor(private val gamePadClient: GamePadClient,
) : ControllerRepository {
    private val _connectState = MutableStateFlow(false)
    override val isHandShakeDone: StateFlow<Boolean> = _connectState.asStateFlow()
    override fun connect(ip: String) {
        _connectState.value = false
        gamePadClient.onHandshakeSuccess={
            _connectState.value = true
        }
        gamePadClient.onError = {
            _connectState.value = false
        }

        gamePadClient.connect(ip)
    }

    override fun sendButton(id: Int, isDown: Boolean) {
        gamePadClient.sendButton(id,isDown)
    }

    override fun sendAxis(id: Int, x: Float, y: Float) {
        gamePadClient.sendAxis(id,x,y)
    }

    override fun sendDpad(id: Int, isDown: Boolean) {
        gamePadClient.sendDpad(id,isDown)
    }

    override fun sendShoulderButton(
        shoulderId: Int,
        buttonId: Int,
        isDown: Boolean
    ) {
        gamePadClient.sendShoulderButton(shoulderId,buttonId,isDown)
    }
}