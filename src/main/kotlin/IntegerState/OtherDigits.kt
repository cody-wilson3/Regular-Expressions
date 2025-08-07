package org.example.IntegerState

// Valid state: accepts more digits 0-9
object OtherDigitsState : State {
    override fun handle(input: String?, machine: IntegerStateMachine) {
        when {
            input == null -> return // valid
            input.matches(Regex("[0-9]")) -> return // stay in ValidState
            else -> machine.state = InvalidState
        }
    }

    override val isValidEnd = true
}