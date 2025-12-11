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
      head to tail.split(" ").toSet()
    }

    return solve(
      connections = connections,
      curr = "you",
      dac = true,
      fft = true,
    )
  }

  override fun second(): Any? {
    val connections = lines.associate { line ->
      val (head, tail) = line.split(": ").toPair()
      head to tail.split(" ").toSet()
    }

    return solve(
      connections = connections,
      curr = "svr",
      dac = false,
      fft = false,
    )
  }

  private val cache = mutableMapOf<Triple<String, Boolean, Boolean>, Long>()

  private fun solve(
    connections: Map<String, Set<String>>,
    curr: String,
    dac: Boolean,
    fft: Boolean,
  ): Long {
    val key = Triple(curr, dac, fft)
    return when {
      key in cache -> cache.getValue(key)
      curr == "out" -> if (dac && fft) 1 else 0
      else -> connections.getOrDefault(curr, emptySet())
        .sumOf { solve(connections, it, dac || it == "dac", fft || it == "fft") }
        .also { cache[key] = it }
    }
  }
}

fun main() = SomeDay.mainify(Day11)
