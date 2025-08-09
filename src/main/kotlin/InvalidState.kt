package org.example

object InvalidState : State<Any> {
    override fun handle(input: String?, machine: Any) {}
    override val isValidEnd = false
}
