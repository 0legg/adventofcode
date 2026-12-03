package net.olegg.aoc.year2026.day3

import net.olegg.aoc.someday.SomeDay
import net.olegg.aoc.utils.Vector2D
import net.olegg.aoc.year2026.DayOf2026
import net.olegg.aoc.utils.get

/**
 * See [Year 2026, Day 3](https://adventofcode.com/2026/day/3)
 */
object Day3 : DayOf2026(3) {
  override fun first(): Any? {
    val size = matrix.size

    return matrix.mapIndexed { y, line ->
      line.mapIndexed { x, c ->
        if (c == '#') {
          val pos = Vector2D(x, y)
          (1..size).count {
            matrix[pos + Vector2D(x = it)] == '#' &&
              matrix[pos + Vector2D(y = it)] == '#' &&
              matrix[pos + Vector2D(x = it, y = it)] == '#'
          }
        } else {
          0
        }
      }.sum()
    }.sum()
  }

  override fun second(): Any? {
    val size = matrix.size

    return matrix.mapIndexed { y, line ->
      line.mapIndexed { x, c ->
        if (c == '#') {
          val pos = Vector2D(x, y)
          (0..size).sumOf { dy ->
            (1..size).count { dx ->
              matrix[pos + Vector2D(x = dx, y = dy)] == '#' &&
                matrix[pos + Vector2D(x = dx - dy, y = dx + dy)] == '#' &&
                matrix[pos + Vector2D(x = -dy, y = dx)] == '#'
            }
          }
        } else {
          0
        }
      }.sum()
    }.sum()
  }
}

fun main() = SomeDay.mainify(Day3)
