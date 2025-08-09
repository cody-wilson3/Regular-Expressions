package org.example

import org.example.ComplexPassword.PasswordStateMachine
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class ComplexPasswordStateMachineTest {

    private lateinit var machine: PasswordStateMachine

    @BeforeEach
    fun setUp() {
        machine = PasswordStateMachine()
    }

    private fun runMachineOnInput(input: String): Boolean {
        return machine.process(input)
    }

    @Test
    fun `valid passwords`() {
        val validPasswords = listOf(
            "aaaaH!aa",
            "1234567*9J",
            "asdpoihj;loikjasdf;ijp;lij2309jasd;lfkm20ij@aH",
            "GoodPass#9X",
            "HELLO@1234"
        )
        validPasswords.forEach {
            assertTrue(runMachineOnInput(it), "Expected valid: $it")
        }
    }

    @Test
    fun `invalid passwords due to length`() {
        val invalidShort = listOf(
            "a",
            "A!a",
            "1234H!7"
        )
        invalidShort.forEach {
            assertFalse(runMachineOnInput(it), "Expected invalid (too short): $it")
        }
    }

    @Test
    fun `invalid passwords missing uppercase`() {
        val noUppercase = listOf(
            "aaaaaaa!",
            "1234567*9",
            "special!chars9"
        )
        noUppercase.forEach {
            assertFalse(runMachineOnInput(it), "Expected invalid (no uppercase): $it")
        }
    }

    @Test
    fun `invalid passwords missing special character`() {
        val noSpecial = listOf(
            "aaaHaaaaa",
            "Password1234",
            "HELLOworld"
        )
        noSpecial.forEach {
            assertFalse(runMachineOnInput(it), "Expected invalid (no special char): $it")
        }
    }

    @Test
    fun `invalid passwords ending with special character`() {
        val endsWithSpecial = listOf(
            "aaaaaaa!",
            "Abbbbbbb!",
            "GoodPass#",
            "HELLO@"
        )
        endsWithSpecial.forEach {
            assertFalse(runMachineOnInput(it), "Expected invalid (ends with special char): $it")
        }
    }

    @Test
    fun `invalid passwords containing spaces`() {
        val withSpaces = listOf(
            "Pass word1!",
            "Hello World!",
            "Aa !12345"
        )
        withSpaces.forEach {
            assertFalse(runMachineOnInput(it), "Expected invalid (contains space): $it")
        }
    }

    @Test
    fun `password with multiple special characters and uppercase`() {
        assertTrue(runMachineOnInput("A!b@c#d\$e%f&g*h"))
    }

    @Test
    fun `password with special character only at the start`() {
        assertTrue(runMachineOnInput("!Abcdefgh1"))

    }

        @Test
        fun `password with special character only in the middle`() {
            assertTrue(runMachineOnInput("Abc!defgh1"))
        }

        @Test
        fun `password with digits only and missing uppercase`() {
            assertFalse(runMachineOnInput("1234567!9"))
        }

        @Test
        fun `password with special characters only and missing uppercase`() {
            assertFalse(runMachineOnInput("!@#$%&*!"))
        }

        @Test
        fun `password with uppercase and digits but no special characters`() {
            assertFalse(runMachineOnInput("Abcdefgh1234"))
        }

        @Test
        fun `password ending with whitespace`() {
            assertFalse(runMachineOnInput("Abcdefgh! "))
        }

        @Test
        fun `password exactly 8 chars, valid`() {
            assertTrue(runMachineOnInput("A!bcdefg"))
        }

        @Test
        fun `password exactly 7 chars, invalid`() {
            assertFalse(runMachineOnInput("A!bcdef"))
        }

        @Test
        fun `password with repeating special chars but valid ending`() {
            assertTrue(runMachineOnInput("AA!!!aaa1"))
        }

        @Test
        fun `password with special char in middle and uppercase at end`() {
            assertTrue(runMachineOnInput("aaa!aaaaZ"))
        }



    }
