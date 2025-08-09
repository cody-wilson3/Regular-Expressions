package org.example

import org.example.EmailAddress.EmailStateMachine
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class EmailStateMachineTest {

    private lateinit var machine: EmailStateMachine

    @BeforeEach
    fun setUp() {
        machine = EmailStateMachine()
    }

    private fun runMachineOnInput(input: String): Boolean {
        return machine.process(input)
    }

    @Test
    fun `valid emails`() {
        val validEmails = listOf(
            "a@b.c",
            "joseph.ditton@usu.edu",
            "{}*$.&$*(@*$%&.*&*",
            "user_name123@domain.co",
            "email+alias@domain.com"
        )
        validEmails.forEach {
            assertTrue(runMachineOnInput(it), "Expected valid email: $it")
        }
    }

    @Test
    fun `invalid emails due to missing part1`() {
        val invalid = listOf(
            "@b.c",
            "@domain.com"
        )
        invalid.forEach {
            assertFalse(runMachineOnInput(it), "Expected invalid (empty part1): $it")
        }
    }

    @Test
    fun `invalid emails due to multiple at symbols`() {
        val invalid = listOf(
            "a@b@c.com",
            "user@@domain.com"
        )
        invalid.forEach {
            assertFalse(runMachineOnInput(it), "Expected invalid (multiple @): $it")
        }
    }

    @Test
    fun `invalid emails due to multiple periods after at`() {
        val invalid = listOf(
            "a.b@b.b.c",
            "user@domain..com"
        )
        invalid.forEach {
            assertFalse(runMachineOnInput(it), "Expected invalid (multiple periods after @): $it")
        }
    }

    @Test
    fun `invalid emails due to spaces`() {
        val invalid = listOf(
            "joseph ditton@usu.edu",
            "user @domain.com",
            "user@ domain.com",
            "user@domain .com"
        )
        invalid.forEach {
            assertFalse(runMachineOnInput(it), "Expected invalid (spaces present): $it")
        }
    }

    @Test
    fun `invalid emails due to empty part2 or part3`() {
        val invalid = listOf(
            "a@.c",
            "a@b.",
            "a@.com",
            "a@b."
        )
        invalid.forEach {
            assertFalse(runMachineOnInput(it), "Expected invalid (empty part2 or part3): $it")
        }
    }

    @Test
    fun `empty string is invalid`() {
        assertFalse(runMachineOnInput(""), "Expected invalid (empty string)")
    }

    @Test
    fun `email with unusual but allowed characters`() {
        val valid = listOf(
            "{}*$.&$*(@*$%&.*&*",
            "user!#$%&'*+/=?^_`{|}~@domain.com"
        )
        valid.forEach {
            assertTrue(runMachineOnInput(it), "Expected valid unusual chars: $it")
        }
    }

    @Test
    fun `email with multiple dots in part1 allowed`() {
        // Dots before @ are allowed (per your rules)
        assertTrue(runMachineOnInput("john.doe.smith@domain.com"))
    }

    @Test
    fun `email with underscore and plus in part1 allowed`() {
        assertTrue(runMachineOnInput("user_name+alias@domain.com"))
    }

    @Test
    fun `email with dash in domain allowed`() {
        assertTrue(runMachineOnInput("user@my-domain.com"))
    }

    @Test
    fun `email with trailing dot after part3 invalid`() {
        assertFalse(runMachineOnInput("user@domain.com."))
    }

    @Test
    fun `email with dot immediately after @ invalid`() {
        assertFalse(runMachineOnInput("user@.domain.com"))
    }

    @Test
    fun `email with multiple dots but only one after at valid`() {
        assertTrue(runMachineOnInput("user.name@domain.com"))
    }

    @Test
    fun `email with @ at the end invalid`() {
        assertFalse(runMachineOnInput("user@domain.com@"))
    }

    @Test
    fun `email with no dot after @ invalid`() {
        assertFalse(runMachineOnInput("user@domaincom"))
    }

    @Test
    fun `email with spaces in part1 invalid`() {
        assertFalse(runMachineOnInput("user name@domain.com"))
    }

    @Test
    fun `email with spaces in part2 invalid`() {
        assertFalse(runMachineOnInput("user@domain com"))
    }


    @Test
    fun `email with unicode characters allowed except spaces`() {
        // Assuming unicode allowed except spaces & @ rules
        assertTrue(runMachineOnInput("ユーザー@ドメイン.com"))
        assertFalse(runMachineOnInput("ユーザー @ドメイン.com")) // space invalid
    }

    @Test
    fun `email with special characters except @ and space allowed`() {
        val allowedSpecials = listOf("!", "#", "$", "%", "&", "'", "*", "+", "-", "/", "=", "?", "^", "_", "`", "{", "|", "}", "~", ".")
        allowedSpecials.forEach { special ->
            val email = "user\$specialname@domain.com"
            assertTrue(runMachineOnInput(email), "Expected valid email with special char $special: $email")
        }
    }

    @Test
    fun `email with consecutive dots after @ invalid`() {
        assertFalse(runMachineOnInput("user@domain..com"))
    }

    @Test
    fun `email with dot at start of part3 invalid`() {
        assertFalse(runMachineOnInput("user@domain..com"))
    }

    @Test
    fun `email with empty part3 invalid`() {
        assertFalse(runMachineOnInput("user@domain."))
    }

}
