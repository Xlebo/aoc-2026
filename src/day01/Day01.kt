package day01

import getOrFetchInputData
import getTestInput

fun main() {
    fun part1(input: List<String>): Long = input.map { it.toInt() }.groupingBy { it }.eachCount().toList().sortedByDescending { it.second }.take(3).fold(1L) { acc, pair -> acc * pair.first }


    fun part2(input: List<String>): Long = input.map { it.toInt() }.groupingBy { it }.eachCount().toList().sortedBy { it.second }.take(3).fold(1L) { acc, pair -> acc * pair.first }


    val testInput = getTestInput(1, "example")
    val test1 = part1(testInput)
    check(test1 == 186276L) { "Got $test1" }

    val test2 = part2(testInput)
    check(test2 == 193050L) { "Got $test2" }

    val input = getOrFetchInputData(1)
    println(part1(input))
    println(part2(input))
}
