package org.example.EmailAddress

import org.example.InvalidState
import org.example.State

object EmailPart3State : State<EmailStateMachine> {
    override fun handle(input: String?, machine: EmailStateMachine) {
        when {
            input == null -> {
                if (machine.part3Length == 0) {
                    machine.state = InvalidState as State<EmailStateMachine>
                }
            }
            input == " " || input == "@" || input == "." -> machine.state = InvalidState as State<EmailStateMachine>
            else -> machine.part3Length++
        }
    }

    override val isValidEnd: Boolean
        get() = true
}