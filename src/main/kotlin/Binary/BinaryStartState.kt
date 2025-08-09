package org.example.Binary

import org.example.InvalidState
import org.example.State

object BinaryStartState : State<BinaryStateMachine> {
    override fun handle(input: String?, machine: BinaryStateMachine) {
        when (input) {
            "1" -> {
                machine.lastWasOne = true
                machine.state = BinaryInBinaryState
            }
            "0" -> machine.state = InvalidState as State<BinaryStateMachine>
            else -> machine.state = InvalidState as State<BinaryStateMachine>
        }
    }

    override val isValidEnd = false
}