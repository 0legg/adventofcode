package net.olegg.aoc.year2026.day2

import net.olegg.aoc.someday.SomeDay
import net.olegg.aoc.year2026.DayOf2026

/**
 * See [Year 2026, Day 2](https://adventofcode.com/2026/day/2)
 */
object Day2 : DayOf2026(2) {
  private const val WAYPOINT = "roygbv"

  override fun first(): Any? {
    val double = WAYPOINT.repeat(2)
    val dists = WAYPOINT.flatMapIndexed { pos, first ->
      WAYPOINT.map { second ->
        val dist = double.indexOf(second, pos + 1)
        "$first$second" to (dist - pos)
      }
    }.toMap()

    return ("r$data").windowed(2)
      .sumOf { dists[it] ?: 0 }
  }
}

fun main() = SomeDay.mainify(Day2)
