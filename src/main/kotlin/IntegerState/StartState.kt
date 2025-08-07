package org.example.IntegerState


// Start state: expects first digit 1-9
object StartState : State {
    override fun handle(input: String?, machine: IntegerStateMachine) {
        when {
            input == null -> machine.state = InvalidState
            input.matches(Regex("[1-9]")) -> machine.state = ValidState
            else -> machine.state = InvalidState
        }
    }

    override val isValidEnd = false
}