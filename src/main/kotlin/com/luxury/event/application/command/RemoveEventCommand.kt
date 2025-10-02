package com.luxury.event.application.command

import com.luxury.common.command.Command
import java.util.UUID

class RemoveEventCommand (
    val id: UUID? = null
): Command<UUID>