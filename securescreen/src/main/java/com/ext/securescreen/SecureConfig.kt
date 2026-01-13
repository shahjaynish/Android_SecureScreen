package com.ext.securescreen

data class SecureConfig(
    val preventScreenshots: Boolean = true,
    val detectScreenshots: Boolean = false
)