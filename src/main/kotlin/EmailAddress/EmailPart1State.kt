package org.example.EmailAddress

import org.example.InvalidState
import org.example.State


object EmailPart1State : State<EmailStateMachine> {
    override fun handle(input: String?, machine: EmailStateMachine) {
        when {
            input == null -> machine.state = InvalidState as State<EmailStateMachine>
            input == " " -> machine.state = InvalidState as State<EmailStateMachine>
            input == "@" -> {
                if (machine.part1Length == 0 || machine.seenAt) {
                    machine.state = InvalidState as State<EmailStateMachine>
                } else {
                    machine.seenAt = true
                    machine.state = EmailPart2State
                }
            }
            else -> machine.part1Length++
        }
    }

    override val isValidEnd = false
}