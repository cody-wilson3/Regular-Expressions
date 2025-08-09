package org.example.IntegerState

import org.example.InvalidState
import org.example.State

class IntegerStateMachine {
    var state: State<IntegerStateMachine> = IntegerStartState

    fun process(input: String): Boolean {
        val chars = input.map { it.toString() } // split into ["1", "2", "3"]
        for (charStr in chars) {
            state.handle(charStr, this)
            if (state.equals(InvalidState) ) return false
        }
        state.handle(null, this) // indicate end of input
        return state.isValidEnd
    }
}