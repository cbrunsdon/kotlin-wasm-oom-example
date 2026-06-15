package org.example.oom

class WasmPlatform: Platform {
    override val name: String
        get() = "any name"
}

actual fun getPlatform(): Platform = WasmPlatform()