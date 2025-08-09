package org.example

interface State<M> {
    fun handle(input: String?, machine: M)
    val isValidEnd: Boolean
}
