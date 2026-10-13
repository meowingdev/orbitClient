package org.orbit

import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.websocket.WebSockets
import io.ktor.client.plugins.websocket.webSocket
import kotlinx.serialization.json.Json
import io.ktor.websocket.Frame
import io.ktor.websocket.readText
import io.ktor.websocket.send
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.*
import org.orbit.Classes.ReceiveMessageClass

fun main() = runBlocking {
    println("enter auth token")
    val authToken = readlnOrNull()?.trim()

    if (authToken.isNullOrEmpty()) {
        println("enter token stupid kid")
        return@runBlocking
    }

    val client = HttpClient(CIO) {
        install(WebSockets)
    }

    try {
        client.webSocket(
            "ws://localhost:8081/auth/login/client"
        ) {
            println("connected to server")
            send("""{"type": "authentication", "authToken": "$authToken"}""")

            for (frame in incoming) {
                val textFrame = frame as? Frame.Text ?: continue
                val text = textFrame.readText()

                val message = try {
                    Json.parseToJsonElement(text) as? JsonObject
                } catch (e: SerializationException) {
                    println(e)
                    println(text)
                    println("error $text")
                    continue
                }

                val command = (message?.get("message") as? JsonPrimitive)?.contentOrNull

                when (command) {
                    "start" -> startOrbitService()
                    "shutoff" -> client.close()
                }
            }
        }
    } finally {
        client.close()
    }
}