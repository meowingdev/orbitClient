package org.orbit

import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.websocket.WebSockets
import io.ktor.client.plugins.websocket.webSocket
import io.ktor.websocket.Frame
import io.ktor.websocket.readText
import io.ktor.websocket.send
import kotlinx.coroutines.runBlocking


fun main() = runBlocking {
    val authToken = "6ZVtZE12le9tVuREwjidUHfoBjDjrUuCZa0mMf3wCOONpvAYxV6a8LlPAY9cc99oG5SoBN3f3q6q2-5BzdkONA"
    val client = HttpClient(CIO) {
        install(WebSockets)
    }

    try {
        client.webSocket(
            "ws://localhost:8081/authClient"
        ) {
            println("connected to server")
            send("""{"type": "authentication", "authToken": "$authToken"}""")

            for (frame in incoming) {
                val textFrame = frame as? Frame.Text ?: continue
                val text = textFrame.readText()

                println("Server: $text")
            }
        }
    } finally {
        client.close()
    }
}