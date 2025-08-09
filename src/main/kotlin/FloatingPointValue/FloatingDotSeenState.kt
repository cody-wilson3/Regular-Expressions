package org.example.FloatingPointValue

import org.example.InvalidState
import org.example.State


object FloatingDotSeenState : State<FloatingStateMachine> {
    var hasSeenDigitAfterDot = false

    override fun handle(input: String?, machine: FloatingStateMachine) {
        if (input == null) {
            if (hasSeenDigitAfterDot) {
                // Accept
            } else {
                machine.state = InvalidState as State<FloatingStateMachine>
            }
        } else if (input.matches(Regex("[0-9]"))) {
            hasSeenDigitAfterDot = true
        } else {
            machine.state = InvalidState as State<FloatingStateMachine>
        }
    }

    override val isValidEnd: Boolean
        get() = hasSeenDigitAfterDot
}