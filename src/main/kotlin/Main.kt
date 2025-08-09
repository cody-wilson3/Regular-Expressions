package org.example

import org.example.FloatingPointValue.FloatingStateMachine
import org.example.IntegerState.IntegerStateMachine
import org.example.Binary.BinaryStateMachine
import org.example.EmailAddress.EmailStateMachine
import org.example.ComplexPassword.PasswordStateMachine


fun main() {
    // Test data
    val integers = listOf("1", "123", "3452342352434534524346", "", "0123", "132a", "0")
    val floats = listOf("1.0", "123.34", "0.20000", "12349871234.12340981234098", ".123", "123", "123.123.", "123.02a", "123.", "012.4")
    val binaries = listOf("1", "11", "101", "111111", "10011010001", "01", "10", "1000010", "100a01")
    val emails = listOf("a@b.c", "joseph.ditton@usu.edu", "{}*$.&$*(@*$%&.*&*", "@b.c", "a@b@c.com", "a.b@b.b.c", "joseph ditton@usu.edu")
    val passwords = listOf("aaaaH!aa", "1234567*9J", "asdpoihj;loikjasdf;ijp;lij2309jasd;lfkm20ij@aH",
        "a", "aaaaaaa!", "aaaHaaaaa", "Abbbbbbb!")

    println("=== Integer Tests ===")
    integers.forEach { println("$it -> ${isValidInteger(it)}") }

    println("\n=== Floating Point Tests ===")
    floats.forEach { println("$it -> ${isValidFloat(it)}") }

    println("\n=== Binary Tests ===")
    binaries.forEach { println("$it -> ${isValidBinary(it)}") }

    println("\n=== Email Tests ===")
    emails.forEach { println("$it -> ${isValidEmail(it)}") }

    println("\n=== Complex Password Tests ===")
    passwords.forEach { println("$it -> ${isValidComplexPassword(it)}") }
}

// ====== Example validator function signatures ======
fun isValidInteger(input: String): Boolean {
    return IntegerStateMachine().process(input)
}

fun isValidFloat(input: String): Boolean {
    return FloatingStateMachine().process(input)
}

fun isValidBinary(input: String): Boolean {
    return BinaryStateMachine().process(input)
}

fun isValidEmail(input: String): Boolean {
    return EmailStateMachine().process(input)
}

fun isValidComplexPassword(input: String): Boolean {
    return PasswordStateMachine().process(input)
}
