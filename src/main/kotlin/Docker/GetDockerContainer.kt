package org.orbit.Docker

import io.ktor.client.HttpClient
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*

suspend fun getDockerContainer() {
    val client = HttpClient {}

    val response: HttpResponse = client.request("")
}