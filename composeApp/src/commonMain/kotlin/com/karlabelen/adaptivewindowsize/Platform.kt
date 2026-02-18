package com.karlabelen.adaptivewindowsize

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform