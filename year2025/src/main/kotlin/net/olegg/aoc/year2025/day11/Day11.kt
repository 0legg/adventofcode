package net.olegg.aoc.year2025.day11

import net.olegg.aoc.someday.SomeDay
import net.olegg.aoc.utils.toPair
import net.olegg.aoc.year2025.DayOf2025

/**
 * See [Year 2025, Day 11](https://adventofcode.com/2025/day/11)
 */
object Day11 : DayOf2025(11) {
  override fun first(): Any? {
    val connections = lines.associate { line ->
      val (head, tail) = line.split(": ").toPair()
      head to tail.split(" ")
    }

    val queue = ArrayDeque(listOf(listOf("you")))
    val seen = mutableSetOf<List<String>>()
    while (queue.isNotEmpty()) {
      val curr = queue.removeFirst()
      if (!seen.add(curr)) {
        continue
      }
      if (curr.last() == "out") {
        continue
      }

      queue += connections.getOrDefault(curr.last(), emptyList())
        .filter { it !in curr }
        .map { curr + it }
    }
    return seen.count { it.last() == "out" }
  }
}

fun main() = SomeDay.mainify(Day11)
