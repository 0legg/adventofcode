package net.olegg.aoc.year2026.day6

import net.olegg.aoc.someday.SomeDay
import net.olegg.aoc.utils.parseInts
import net.olegg.aoc.year2026.DayOf2026

/**
 * See [Year 2026, Day 6](https://adventofcode.com/2026/day/6)
 */
object Day6 : DayOf2026(6) {
  override fun first(): Any? {
    val conns = lines.map { it.parseInts("-", ",") }
      .flatMap { line -> line.drop(1).flatMap { listOf(line.first() to it, it to line.first()) } }
      .groupingBy { it.first }
      .fold(emptySet<Int>()) { acc, (_, to) -> acc + to }

    val depths = conns
      .filter { it.value.size < 4 }
      .mapValues { 0 }
      .toMutableMap()

    val queue = ArrayDeque(depths.toList())
    while (queue.isNotEmpty()) {
      val (curr, depth) = queue.removeFirst()

      val next = conns[curr]
        .orEmpty()
        .filter { it !in depths }
        .map { it to depth + 1 }

      queue += next
      depths += next
    }

    return depths.maxBy { it.value }.key
  }
}

fun main() = SomeDay.mainify(Day6)
