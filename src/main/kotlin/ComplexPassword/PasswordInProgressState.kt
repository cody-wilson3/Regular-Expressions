package org.example.ComplexPassword

import org.example.InvalidState
import org.example.State

object PasswordInProgressState : State<PasswordStateMachine> {
    override fun handle(input: String?, machine: PasswordStateMachine) {
        if (input == null) return

        if (input == " ") {
            machine.state = InvalidState as State<PasswordStateMachine>
            return
        }

        if (input.matches(Regex("[A-Z]"))) machine.hasCapital = true
        if (input.matches(Regex("[!@#\$%&*]"))) machine.hasSpecial = true

        machine.lastChar = input
    }

    override val isValidEnd: Boolean
        get() = true // actual logic handled by final check
}