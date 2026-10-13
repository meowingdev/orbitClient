package org.orbit.Classes

import io.ktor.websocket.Frame
import kotlinx.serialization.Serializable

@Serializable
data class ReceiveMessageClass(
    val type: String,
    val message: String
)