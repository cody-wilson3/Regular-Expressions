package org.example.IntegerState

interface State {
    fun handle(input: String?, machine: IntegerStateMachine)
    val isValidEnd: Boolean
}