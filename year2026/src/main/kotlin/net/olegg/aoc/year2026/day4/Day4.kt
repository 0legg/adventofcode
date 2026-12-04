package net.olegg.aoc.year2026.day4

import net.olegg.aoc.someday.SomeDay
import net.olegg.aoc.utils.transpose
import net.olegg.aoc.year2026.DayOf2026

/**
 * See [Year 2026, Day 4](https://adventofcode.com/2026/day/4)
 */
object Day4 : DayOf2026(4) {
  override fun first(): Any? {
    return lines.sumOf { solve(it) }
  }

  override fun second(): Any? {
    return solve(lines.joinToString(""))
  }

  fun solve(line: String): Int {
    return (1..line.length).first { size ->
      line
        .padEnd(line.length + size - (line.length % size), '?')
        .chunked(size)
        .map { it.toList() }
        .transpose()
        .all { chunk -> (chunk.toSet() - '?').size <= 1 }
    }
  }
}

fun main() = SomeDay.mainify(Day4)
