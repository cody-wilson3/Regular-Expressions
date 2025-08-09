package org.example.ComplexPassword

import org.example.InvalidState
import org.example.State


object PasswordStartState : State<PasswordStateMachine> {
    override fun handle(input: String?, machine: PasswordStateMachine) {
        if (input == null) {
            machine.state = InvalidState as State<PasswordStateMachine>
            return
        }

        when {
            input == " " -> machine.state = InvalidState as State<PasswordStateMachine>
            input.matches(Regex("[A-Z]")) -> machine.hasCapital = true
            input.matches(Regex("[!@#\$%&*]")) -> machine.hasSpecial = true
        }

        machine.lastChar = input
        machine.state = PasswordInProgressState
    }

    override val isValidEnd = false
}