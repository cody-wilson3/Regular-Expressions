package org.example

import org.example.Binary.BinaryStartState
import org.example.Binary.BinaryStateMachine
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

// Mock or import your BinaryStateMachine and InvalidState accordingly

class BinaryTest {

    private lateinit var machine: BinaryStateMachine

    @BeforeEach
    fun setUp() {
        machine = BinaryStateMachine()
        machine.state = BinaryStartState // Assuming you have a StartState object for initial state
        machine.lastWasOne = false
    }

    private fun runMachineOnInput(input: String): Boolean {
        input.map { it.toString() }.forEach { c ->
            machine.state.handle(c, machine)
            if (machine.state == InvalidState as State<BinaryStateMachine>) return false
        }
        machine.state.handle(null, machine) // signal end of input
        // Valid if FSM ended in a valid state and lastWasOne is true
        return (machine.state.isValidEnd && machine.lastWasOne)
    }

    @Test
    fun `valid single one`() {
        assertTrue(runMachineOnInput("1"))
    }

    @Test
    fun `valid multiple ones`() {
        assertTrue(runMachineOnInput("111"))
    }

    @Test
    fun `valid mixed binary starting and ending with one`() {
        assertTrue(runMachineOnInput("10101"))
        assertTrue(runMachineOnInput("10011010001"))
    }

    @Test
    fun `invalid starting with zero`() {
        assertFalse(runMachineOnInput("0"))
        assertFalse(runMachineOnInput("01"))
    }

    @Test
    fun `invalid ending with zero`() {
        assertFalse(runMachineOnInput("10"))
        assertFalse(runMachineOnInput("1000010"))
    }

    @Test
    fun `invalid characters`() {
        assertFalse(runMachineOnInput("100a01"))
        assertFalse(runMachineOnInput("11b"))
    }

    @Test
    fun `empty string invalid`() {
        assertFalse(runMachineOnInput(""))
    }

    @Test
    fun `valid very long binary`() {
        val longBinary = "1" + "0".repeat(1000) + "1"
        assertTrue(runMachineOnInput(longBinary))
    }

    @Test
    fun `single zero is invalid`() {
        assertFalse(runMachineOnInput("0"))
    }

    @Test
    fun `two zeros invalid`() {
        assertFalse(runMachineOnInput("00"))
    }

    @Test
    fun `binary with only zeros invalid`() {
        assertFalse(runMachineOnInput("0000000"))
    }

    @Test
    fun `binary with valid start and end but zeros in middle`() {
        assertTrue(runMachineOnInput("1000001"))
    }

    @Test
    fun `binary with alternating ones and zeros`() {
        assertTrue(runMachineOnInput("1010101"))
    }

    @Test
    fun `binary with leading zeros then valid start`() {
        // Should fail immediately on first zero
        assertFalse(runMachineOnInput("00101"))
    }

    @Test
    fun `binary with trailing zeros then valid end`() {
        // Ends with zero → invalid
        assertFalse(runMachineOnInput("1010000"))
    }

    @Test
    fun `binary with spaces is invalid`() {
        assertFalse(runMachineOnInput("1 0 1"))
    }

    @Test
    fun `binary with newline character is invalid`() {
        assertFalse(runMachineOnInput("10\n1"))
    }

    @Test
    fun `binary with tab character is invalid`() {
        assertFalse(runMachineOnInput("10\t1"))
    }

    @Test
    fun `binary very long invalid string (ends with zero)`() {
        val longInvalid = "1" + "0".repeat(1000) + "0"
        assertFalse(runMachineOnInput(longInvalid))
    }

    @Test
    fun `binary very long valid string`() {
        val longValid = "1" + "1".repeat(10000) + "1"
        assertTrue(runMachineOnInput(longValid))
    }

}
