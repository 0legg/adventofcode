package net.olegg.aoc.year2025.day12

import net.olegg.aoc.someday.SomeDay
import net.olegg.aoc.utils.Vector2D
import net.olegg.aoc.utils.parseInts
import net.olegg.aoc.year2025.DayOf2025

/**
 * See [Year 2025, Day 12](https://adventofcode.com/2025/day/12)
 */
object Day12 : DayOf2025(12) {
  override fun first(): Any? {
    val rawChunks = data.split("\n\n")
    val figures = rawChunks
      .dropLast(1)
      .map { chunk ->
        chunk.lines().drop(1).map { it.toList() }
      }

    val problems = rawChunks.last()
      .lines()
      .map { line ->
        val nums = line.parseInts("x", ": ", " ")
        Vector2D(nums[0], nums[1]) to nums.drop(2)
      }

    val space = figures.map { figure ->
      figure.sumOf { line -> line.count { it == '#' } }
    }

    return problems.count { (area, counts) ->
      area.volume() >= counts.zip(space, Int::times).sum()
    }
  }
}

fun main() = SomeDay.mainify(Day12)
