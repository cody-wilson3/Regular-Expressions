package org.example.FloatingPointValue

import org.example.InvalidState
import org.example.State


class FloatingStateMachine {
    var state: State<FloatingStateMachine> = FloatingStartState
    var seenDot: Boolean = false

    fun process(input: String): Boolean {
        // Reset dot state
        FloatingDotSeenState.hasSeenDigitAfterDot = false
        state = FloatingStartState
        seenDot = false

        val chars = input.map { it.toString() }
        for (c in chars) {
            state.handle(c, this)
            if (state == InvalidState as State<FloatingStateMachine>) return false
        }
        state.handle(null, this)
        return state.isValidEnd && seenDot
    }
}