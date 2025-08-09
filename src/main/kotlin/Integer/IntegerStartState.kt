package org.example.IntegerState

import org.example.InvalidState
import org.example.State


// Start state: expects first digit 1-9
object IntegerStartState : State<IntegerStateMachine> {
    override fun handle(input: String?, machine: IntegerStateMachine) {
        when {
            input == null -> machine.state = InvalidState as State<IntegerStateMachine>
            input.matches(Regex("[1-9]")) -> machine.state = IntegerOtherDigitsState
            else -> machine.state = InvalidState as State<IntegerStateMachine>
        }
    }

    override val isValidEnd = false
}