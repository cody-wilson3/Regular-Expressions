package org.example.IntegerState

//import org.example.Integer.IntegerInvalidState
import org.example.InvalidState
import org.example.State

// Valid state: accepts more digits 0-9
object IntegerOtherDigitsState : State<IntegerStateMachine> {
    override fun handle(input: String?, machine: IntegerStateMachine) {
        when {
            input == null -> return // valid
            input.matches(Regex("[0-9]")) -> return // stay in ValidState
            else -> machine.state = InvalidState as State<IntegerStateMachine>
        }
    }

    override val isValidEnd = true
}