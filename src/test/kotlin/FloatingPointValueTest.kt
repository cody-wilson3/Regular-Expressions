package org.example

import org.example.FloatingPointValue.FloatingStateMachine
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class FloatingPointValueTest {

    private lateinit var machine: FloatingStateMachine

    @BeforeEach
    fun setUp() {
        machine = FloatingStateMachine()
    }

    private fun runMachineOnInput(input: String): Boolean {
        return machine.process(input)
    }

    @Test
    fun `valid floating points`() {
        val validFloats = listOf(
            "1.0",
            "123.34",
            "0.20000",
            "12349871234.12340981234098",
            ".123"
        )
        validFloats.forEach {
            assertTrue(runMachineOnInput(it), "Expected valid float: $it")
        }
    }

    @Test
    fun `invalid no period`() {
        val invalidNoPeriod = listOf(
            "123",
            "0",
            "9",
            "4567"
        )
        invalidNoPeriod.forEach {
            assertFalse(runMachineOnInput(it), "Expected invalid (no period): $it")
        }
    }

    @Test
    fun `invalid too many periods`() {
        val invalidManyPeriods = listOf(
            "123.123.",
            "1..2",
            "0.1.2"
        )
        invalidManyPeriods.forEach {
            assertFalse(runMachineOnInput(it), "Expected invalid (multiple periods): $it")
        }
    }

    @Test
    fun `invalid invalid characters`() {
        val invalidChars = listOf(
            "123.02a",
            "12b.3",
            "1.2.3c",
            "abc.def"
        )
        invalidChars.forEach {
            assertFalse(runMachineOnInput(it), "Expected invalid (invalid char): $it")
        }
    }

    @Test
    fun `invalid trailing period`() {
        val invalidTrailing = listOf(
            "123.",
            "0.",
            "."
        )
        invalidTrailing.forEach {
            assertFalse(runMachineOnInput(it), "Expected invalid (trailing period): $it")
        }
    }

    @Test
    fun `invalid zero start not followed by period`() {
        val invalidZeroStart = listOf(
            "012.4",
            "00.1",
            "01.1"
        )
        invalidZeroStart.forEach {
            assertFalse(runMachineOnInput(it), "Expected invalid (0 start not followed by period): $it")
        }
    }

    @Test
    fun `empty string invalid`() {
        assertFalse(runMachineOnInput(""), "Expected invalid (empty string)")
    }

    @Test
    fun `single period invalid`() {
        assertFalse(runMachineOnInput("."), "Expected invalid (single period)")
    }

    @Test
    fun `floating point with leading zeros and period valid only if second char is period`() {
        assertTrue(runMachineOnInput("0.1"))
        assertTrue(runMachineOnInput("0.0001"))
        assertFalse(runMachineOnInput("00.1"))
        assertFalse(runMachineOnInput("01.1"))
        assertFalse(runMachineOnInput("0001.1"))
    }

    @Test
    fun `floating point with multiple zeros after decimal`() {
        assertTrue(runMachineOnInput("1.0000000"))
        assertTrue(runMachineOnInput("0.000000"))
        assertTrue(runMachineOnInput(".000000"))
    }

    @Test
    fun `floating point with very long decimal part`() {
        val longDecimal = "1." + "9".repeat(1000)
        assertTrue(runMachineOnInput(longDecimal))
    }

    @Test
    fun `floating point with period at start and end invalid`() {
        assertFalse(runMachineOnInput(".123."))
    }

    @Test
    fun `floating point with spaces invalid`() {
        assertFalse(runMachineOnInput("1. 23"))
        assertFalse(runMachineOnInput(" 1.23"))
        assertFalse(runMachineOnInput("1.23 "))
    }

    @Test
    fun `floating point with tab or newline characters invalid`() {
        assertFalse(runMachineOnInput("1.\t23"))
        assertFalse(runMachineOnInput("1.\n23"))
    }

    @Test
    fun `floating point with negative sign invalid (not in spec)`() {
        assertFalse(runMachineOnInput("-1.23"))
        assertFalse(runMachineOnInput("-0.23"))
    }

    @Test
    fun `floating point with plus sign invalid (not in spec)`() {
        assertFalse(runMachineOnInput("+1.23"))
    }

    @Test
    fun `floating point with exponent notation invalid (not in spec)`() {
        assertFalse(runMachineOnInput("1.23e10"))
        assertFalse(runMachineOnInput("1.23E-10"))
    }

    @Test
    fun `floating point with letters embedded invalid`() {
        assertFalse(runMachineOnInput("1.a23"))
        assertFalse(runMachineOnInput("1.2b3"))
    }

    @Test
    fun `floating point empty string invalid`() {
        assertFalse(runMachineOnInput(""))
    }

}
