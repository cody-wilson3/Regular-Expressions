package org.example.FloatingPointValue

import org.example.InvalidState
import org.example.State


object FloatingStartState : State<FloatingStateMachine> {
    override fun handle(input: String?, machine: FloatingStateMachine) {
        when {
            input == null -> machine.state = InvalidState as State<FloatingStateMachine>
            input.matches(Regex("[1-9]")) -> machine.state = FloatingSeeingIntState
            input == "0" -> machine.state = FloatingZeroFirstState
            input == "." -> machine.state = FloatingDotStartState
            else -> machine.state = InvalidState as State<FloatingStateMachine>
        }
    }

    override val isValidEnd = false
}