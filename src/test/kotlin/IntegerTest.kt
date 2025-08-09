package org.example

import org.example.IntegerState.IntegerStateMachine
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class IntegerTest {

    private lateinit var machine: IntegerStateMachine

    @BeforeEach
    fun setUp() {
        machine = IntegerStateMachine()
    }

    private fun runMachineOnInput(input: String): Boolean {
        return machine.process(input)
    }

    @Test
    fun `valid integers`() {
        val validInts = listOf(
            "1",
            "123",
            "3452342352434534524346",
            "9",
            "9876543210"
        )
        validInts.forEach {
            assertTrue(runMachineOnInput(it), "Expected valid integer: $it")
        }
    }

    @Test
    fun `invalid empty string`() {
        assertFalse(runMachineOnInput(""), "Expected invalid empty string")
    }

    @Test
    fun `invalid leading zero`() {
        val invalidLeadingZero = listOf(
            "0",
            "0123",
            "0001"
        )
        invalidLeadingZero.forEach {
            assertFalse(runMachineOnInput(it), "Expected invalid leading zero: $it")
        }
    }

    @Test
    fun `invalid characters`() {
        val invalidChars = listOf(
            "132a",
            "12b3",
            "abc",
            "123!",
            "1_23"
        )
        invalidChars.forEach {
            assertFalse(runMachineOnInput(it), "Expected invalid characters: $it")
        }
    }

    @Test
    fun `single digit zero invalid per spec`() {
        assertFalse(runMachineOnInput("0"), "Expected invalid single zero")
    }

    @Test
    fun `valid max digit length`() {
        val longInt = "1" + "0".repeat(1000)
        assertTrue(runMachineOnInput(longInt), "Expected valid very long integer")
    }

    @Test
    fun `integer with leading spaces invalid`() {
        assertFalse(runMachineOnInput(" 123"))
        assertFalse(runMachineOnInput(" 1"))
    }

    @Test
    fun `integer with trailing spaces invalid`() {
        assertFalse(runMachineOnInput("123 "))
        assertFalse(runMachineOnInput("1 "))
    }

    @Test
    fun `integer with spaces inside invalid`() {
        assertFalse(runMachineOnInput("1 23"))
        assertFalse(runMachineOnInput("12 3"))
    }

    @Test
    fun `integer with newline or tab characters invalid`() {
        assertFalse(runMachineOnInput("123\n"))
        assertFalse(runMachineOnInput("12\t3"))
    }

    @Test
    fun `integer with plus or minus signs invalid`() {
        assertFalse(runMachineOnInput("+123"))
        assertFalse(runMachineOnInput("-123"))
    }

    @Test
    fun `integer with embedded special characters invalid`() {
        assertFalse(runMachineOnInput("12-3"))
        assertFalse(runMachineOnInput("1,234"))
    }

    @Test
    fun `integer very large valid number`() {
        val veryLarge = "9".repeat(10000)
        assertTrue(runMachineOnInput(veryLarge))
    }

    @Test
    fun `integer with zeros in middle valid`() {
        assertTrue(runMachineOnInput("10203"))
        assertTrue(runMachineOnInput("10000000000000000000001"))
    }

    @Test
    fun `integer with zero in middle invalid if leading zero exists`() {
        // Should be invalid due to leading zero
        assertFalse(runMachineOnInput("0123"))
    }

    @Test
    fun `integer with only one digit zero invalid per spec`() {
        assertFalse(runMachineOnInput("0"))
    }

    @Test
    fun `integer with unicode digits invalid`() {
        assertFalse(runMachineOnInput("１２３")) // full-width digits
    }

    @Test
    fun `integer with empty string invalid`() {
        assertFalse(runMachineOnInput(""))
    }

}
