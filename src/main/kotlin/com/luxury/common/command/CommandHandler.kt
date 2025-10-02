package com.luxury.common.command

interface CommandHandler<C : Command<R>, R> {
    fun handle(command: C): R
}