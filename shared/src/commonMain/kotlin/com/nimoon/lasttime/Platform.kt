package com.nimoon.lasttime

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform