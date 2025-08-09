package org.example.ComplexPassword

import org.example.InvalidState
import org.example.State

class PasswordStateMachine {
    var state: State<PasswordStateMachine> = PasswordStartState
    var hasCapital = false
    var hasSpecial = false
    var lastChar: String = ""

    fun process(input: String): Boolean {
        if (input.length < 8) return false

        state = PasswordStartState
        hasCapital = false
        hasSpecial = false
        lastChar = ""

        val chars = input.map { it.toString() }
        for (c in chars) {
            state.handle(c, this)
            if (state == InvalidState as State<PasswordStateMachine>) return false
        }

        state.handle(null, this)

        return state.isValidEnd &&
                hasCapital &&
                hasSpecial &&
                !lastChar.matches(Regex("[!@#\$%&*]"))
    }
}
