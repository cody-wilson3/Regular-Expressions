package org.example.IntegerState

// Invalid state
object InvalidState : State {
    override fun handle(input: String?, machine: IntegerStateMachine) {
        // Stay invalid
    }

    override val isValidEnd = false
}