package org.example.Binary

import org.example.InvalidState
import org.example.State

class BinaryStateMachine {
    var state: State<BinaryStateMachine> = BinaryStartState
    var lastWasOne: Boolean = false

    fun process(input: String): Boolean {
        state = BinaryStartState
        lastWasOne = false

        val chars = input.map { it.toString() }
        for (c in chars) {
            state.handle(c, this)
            if (state == InvalidState as State<BinaryStateMachine>) return false
        }
        state.handle(null, this) // end of input
        return state.isValidEnd && lastWasOne
    }
}