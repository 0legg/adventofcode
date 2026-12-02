package net.olegg.aoc.year2026.day2

import net.olegg.aoc.someday.SomeDay
import net.olegg.aoc.utils.permutations
import net.olegg.aoc.year2026.DayOf2026

/**
 * See [Year 2026, Day 2](https://adventofcode.com/2026/day/2)
 */
object Day2 : DayOf2026(2) {
  private const val WAYPOINT = "roygbv"
  private val double = WAYPOINT.repeat(2)
  private val dists = WAYPOINT.flatMapIndexed { pos, first ->
    WAYPOINT.map { second ->
      val dist = double.indexOf(second, pos + 1)
      "$first$second" to (dist - pos)
    }
  }.toMap()

  override fun first(): Any? {
    return calculate(data)
  }

  override fun second(): Any? {
    val counts = data.groupingBy { it }.eachCount()
    return WAYPOINT
      .toList()
      .permutations()
      .maxOf { perm ->
        val curr = buildString {
          perm.forEach { char ->
            repeat(counts[char] ?: 0) {
              append(char)
            }
          }
        }
        calculate(curr)
      }
  }

  fun calculate(data: String): Int {
    return ("r$data").windowed(2)
      .sumOf { dists[it] ?: 0 }
  }
}

fun main() = SomeDay.mainify(Day2)
