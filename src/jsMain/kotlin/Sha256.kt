package org.example

import kotlinx.coroutines.await
import org.khronos.webgl.ArrayBuffer
import org.khronos.webgl.Int8Array
import kotlin.js.Promise

@Suppress("UNCHECKED_CAST_TO_EXTERNAL_INTERFACE")
suspend fun sha256(data: ByteArray): ByteArray =
	(js("window.crypto") as Crypto).subtle.digest("SHA-256", data.toArrayBuffer()).await().toByteArray()

private external interface Crypto {
	val subtle: SubtleCrypto
	fun randomUUID(): String
}

private external interface SubtleCrypto {
	fun digest(algorithm: String, data: ArrayBuffer): Promise<ArrayBuffer>
}

private fun ArrayBuffer.toByteArray(): ByteArray = Int8Array(this).unsafeCast<ByteArray>()

private fun ByteArray.toArrayBuffer(): ArrayBuffer = Int8Array(this.toTypedArray()).buffer
