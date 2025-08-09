package org.example.EmailAddress

import org.example.InvalidState
import org.example.State


object EmailStartState : State<EmailStateMachine> {
    override fun handle(input: String?, machine: EmailStateMachine) {
        when {
            input == null -> machine.state = InvalidState as State<EmailStateMachine>
            input == " " || input == "@" -> machine.state = InvalidState as State<EmailStateMachine>
            else -> {
                machine.part1Length++
                machine.state = EmailPart1State
            }
        }
    }

    override val isValidEnd = false
}