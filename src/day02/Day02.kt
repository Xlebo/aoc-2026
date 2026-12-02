package day02

import getOrFetchInputDataAsString
import getTestInputAsString

fun main() {
    val sequence = "roygbv"

    fun part1(input: String): Int = ("r$input").zipWithNext()
        .fold(0) { acc, pair ->
            acc + ((sequence.indexOf(pair.second) - sequence.indexOf(pair.first)).mod(6)).let { if (it == 0) 6 else it }
        }

    fun part2(input: String): Int = part1(
        input.toList().sortedByDescending { sequence.indexOf(it).let { number -> if (number == 0) 6 else number } }
            .joinToString("")
    )

    val testInput = getTestInputAsString(2, "example")
    val test1 = part1(testInput)
    check(test1 == 16) { "Got $test1" }

    val test2 = part2("rybryb")
    check(test2 == 32) { "Got $test2" }

    val input = getOrFetchInputDataAsString(2)
    println(part1(input))
    println(part2(input))
}
