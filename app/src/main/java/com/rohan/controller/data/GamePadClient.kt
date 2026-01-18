package com.rohan.controller.data

import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.WebSocket
import okhttp3.WebSocketListener
import okio.ByteString
import okio.ByteString.Companion.toByteString

object GamePadClient {
    @Volatile
    private var webSocket: WebSocket?=null
   private val client = OkHttpClient()
    var onHandshakeSuccess: (() -> Unit)? = null
    var onError:((String)-> Unit)?=null
    private var handshakeDone = false


    fun connect(serverIp: String,port: Int=8080){
        val request = Request.Builder()
            .url("ws://$serverIp:$port/controller")
            .build()

       webSocket= client.newWebSocket(request,object : WebSocketListener() {
            override fun onOpen(webSocket: WebSocket, response: Response) {
                sendHandShake()
                println("connected successfully")

            }

            override fun onClosed(webSocket: WebSocket, code: Int, reason: String) {
                println("connection closed cause of $reason")
            }

            override fun onMessage(webSocket: WebSocket, bytes: ByteString) {
                val data = bytes.toByteArray()
                when(data[0].toInt() and 0xFF){
                    0xFF->{
                        println("handshake success")
                        handshakeDone = true
                        onHandshakeSuccess?.invoke()
                    }
                }
            }

           override fun onFailure(webSocket: WebSocket, t: Throwable, response: Response?) {
               onError?.invoke(t.message?:"Unknown error")
           }

           override fun onClosing(webSocket: WebSocket, code: Int, reason: String) {
               handshakeDone = false
           }



        })


    }

  private  fun sendBinaryData(data: ByteArray){
        val byteString = data.toByteString(0, data.size)
        webSocket?.send(byteString)
    }



   private fun makeButtonPacket(buttonId: Int,isDown: Boolean): ByteArray{
        return byteArrayOf(
            0x01.toByte(),
            buttonId.toByte(),
            (if (isDown)1 else 0).toByte(),
            0x00.toByte()
        )
    }

   private fun floatToInt(value: Float): Short{
        val clamped = value.coerceIn(-1.0f, 1.0f)
        val scaled = (clamped*32767).toInt()
        return scaled.toShort()
    }

   private fun makeAxisPacket(id: Int,x: Float,y: Float): ByteArray{
       val valx = floatToInt(x)
       val valy = floatToInt(y)
        return byteArrayOf(
            0x02.toByte(),
            id.toByte(),
            (valx.toInt() shr 8 ).toByte(),
            (valx.toInt() and  0xFF ).toByte(),
            (valy.toInt() shr 8 ).toByte(),
            (valy.toInt() and  0xFF ).toByte(),

            0x00.toByte(),
            0x00.toByte()
        )
    }

    fun sendAxis(id: Int,x: Float,y: Float){
        val packet = makeAxisPacket(id,x,y)
        sendBinaryData(packet)
    }
    fun sendButton(buttonId: Int,isDown: Boolean){
        val packet = makeButtonPacket(buttonId,isDown)
        sendBinaryData(packet)
    }

   private fun makeDPad(buttonId: Int,isDown: Boolean): ByteArray{
        return byteArrayOf(
            0x03.toByte(),
            buttonId.toByte(),
            (if (isDown)1 else 0).toByte(),
            0x00.toByte()
        )
    }

    private fun makeShoulderButton(shoulderId:Int,buttonId: Int,isDown: Boolean): ByteArray{
        return byteArrayOf(
            0x04.toByte(),
            shoulderId.toByte(),
            buttonId.toByte(),
            (if (isDown)1 else 0).toByte(),
            0x00.toByte(),
            0x00.toByte()

        )
    }
    fun sendShoulderButton(shoulderId: Int,buttonId: Int,isDown: Boolean){
        val packet = makeShoulderButton(shoulderId,buttonId,isDown)
        sendBinaryData(packet)
    }

    fun sendDpad(buttonId: Int,isDown: Boolean){
        val packet = makeDPad(buttonId,isDown)
        sendBinaryData(packet)

    }

   private fun sendHandShake(){
        val packet = byteArrayOf(
            0x00.toByte(),
            0x01.toByte()
        )
        sendBinaryData(packet)

    }


}