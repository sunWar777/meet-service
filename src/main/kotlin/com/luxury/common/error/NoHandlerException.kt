package com.luxury.common.error

class NoHandlerException(type: Class<*>) :
    IllegalStateException("No handler for ${type.name}")