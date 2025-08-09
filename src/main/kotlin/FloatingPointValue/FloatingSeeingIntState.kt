package org.example.FloatingPointValue

import org.example.InvalidState
import org.example.State


object FloatingSeeingIntState : State<FloatingStateMachine> {
    override fun handle(input: String?, machine: FloatingStateMachine) {
        when {
            input == null -> machine.state = InvalidState as State<FloatingStateMachine>
            input.matches(Regex("[0-9]")) -> {} // Stay in same state
            input == "." && !machine.seenDot -> {
                machine.seenDot = true
                machine.state = FloatingDotSeenState
            }
            else -> machine.state = InvalidState as State<FloatingStateMachine>
        }
    }

    override val isValidEnd = false
}