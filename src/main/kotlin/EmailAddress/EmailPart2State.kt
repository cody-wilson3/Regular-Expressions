package org.example.EmailAddress

import org.example.InvalidState
import org.example.State

object EmailPart2State : State<EmailStateMachine> {
    override fun handle(input: String?, machine: EmailStateMachine) {
        when {
            input == null -> machine.state = InvalidState as State<EmailStateMachine>
            input == " " || input == "@" -> machine.state = InvalidState as State<EmailStateMachine>
            input == "." -> {
                if (machine.part2Length == 0 || machine.seenDot) {
                    machine.state = InvalidState as State<EmailStateMachine>
                } else {
                    machine.seenDot = true
                    machine.state = EmailPart3State
                }
            }
            else -> machine.part2Length++
        }
    }

    override val isValidEnd = false
}