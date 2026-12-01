package net.olegg.aoc.year2026.day1

import net.olegg.aoc.someday.SomeDay
import net.olegg.aoc.year2026.DayOf2026

/**
 * See [Year 2026, Day 1](https://adventofcode.com/2026/day/1)
 */
object Day1 : DayOf2026(1) {
  override fun first(): Any? {
    return lines.mapNotNull { it.toLongOrNull() }
      .groupingBy { it }
      .eachCount()
      .toList()
      .sortedBy { it.second }
      .map { it.first }
      .takeLast(3)
      .reduce(Long::times)
  }

  override fun second(): Any? {
    return lines.mapNotNull { it.toLongOrNull() }
      .groupingBy { it }
      .eachCount()
      .toList()
      .sortedBy { it.second }
      .map { it.first }
      .take(3)
      .reduce(Long::times)
  }
}

fun main() = SomeDay.mainify(Day1)
