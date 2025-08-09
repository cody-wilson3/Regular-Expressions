package org.example.EmailAddress

import org.example.InvalidState
import org.example.State

class EmailStateMachine {
    var state: State<EmailStateMachine> = EmailStartState
    var seenAt = false
    var seenDot = false
    var part1Length = 0
    var part2Length = 0
    var part3Length = 0

    fun process(input: String): Boolean {
        // Reset state
        state = EmailStartState
        seenAt = false
        seenDot = false
        part1Length = 0
        part2Length = 0
        part3Length = 0

        val chars = input.map { it.toString() }
        for (c in chars) {
            state.handle(c, this)
            if (state == InvalidState as State<EmailStateMachine>) return false
        }
        state.handle(null, this) // signal end of input
        return state.isValidEnd &&
                seenAt &&
                seenDot &&
                part1Length > 0 &&
                part2Length > 0 &&
                part3Length > 0
    }
}