package org.example.FloatingPointValue

import org.example.InvalidState
import org.example.State


object FloatingDotStartState : State<FloatingStateMachine> {
    override fun handle(input: String?, machine: FloatingStateMachine) {
        if (input != null && input.matches(Regex("[0-9]"))) {
            machine.seenDot = true
            machine.state = FloatingDotSeenState
        } else {
            machine.state = InvalidState as State<FloatingStateMachine>
        }
    }

    override val isValidEnd = false
}