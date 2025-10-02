package com.luxury.common.command

interface CommandBus {
    fun <C : Command<R>, R> execute(command: C): R
}
