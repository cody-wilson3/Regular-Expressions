package org.example.Binary

import org.example.InvalidState
import org.example.State

object BinaryInBinaryState : State<BinaryStateMachine> {
    override fun handle(input: String?, machine: BinaryStateMachine) {
        when (input) {
            null -> {} // End of input
            "1" -> {
                machine.lastWasOne = true
            }
            "0" -> {
                machine.lastWasOne = false
            }
            else -> machine.state = InvalidState as State<BinaryStateMachine>
        }
    }

    override val isValidEnd: Boolean
        get() = true
}