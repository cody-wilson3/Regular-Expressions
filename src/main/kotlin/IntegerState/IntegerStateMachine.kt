package org.example.IntegerState

class IntegerStateMachine {
    var state: State = StartState

    fun process(input: String): Boolean {
        val chars = input.map { it.toString() } // split into ["1", "2", "3"]
        for (charStr in chars) {
            state.handle(charStr, this)
            if (state == InvalidState) return false
        }
        state.handle(null, this) // indicate end of input
        return state.isValidEnd
    }
}