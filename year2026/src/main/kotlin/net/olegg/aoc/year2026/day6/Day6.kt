package net.olegg.aoc.year2026.day6

import net.olegg.aoc.someday.SomeDay
import net.olegg.aoc.utils.Directions
import net.olegg.aoc.utils.Vector2D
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

  override fun second(): Any? {
    val conns = lines.map { it.parseInts("-", ",") }
      .flatMap { line -> line.drop(1).flatMap { listOf(line.first() to it, it to line.first()) } }
      .groupingBy { it.first }
      .fold(emptySet<Int>()) { acc, (_, to) -> acc + to }

    val points = (conns.keys + conns.values.flatten()).toSet()

    val dists = points.associateWith { from ->
      val currDists = mutableMapOf<Int, Int>()
      val queue = ArrayDeque(listOf(from to 0))

      while (queue.isNotEmpty()) {
        val (curr, dist) = queue.removeFirst()
        if (curr in currDists) continue
        currDists[curr] = dist

        queue += conns[curr].orEmpty()
          .filter { it !in currDists }
          .map { it to dist + 1 }
      }

      currDists
    }

    val coords = mutableMapOf(
      1 to Vector2D(47, 30),
      2 to Vector2D(29, 59),
      3 to Vector2D(56, 35),
    )
    val taken = coords.values.toMutableSet()

    val queue = ArrayDeque(
      listOf(1, 2, 3).flatMap { curr ->
        conns[curr].orEmpty().flatMap { next ->
          Directions.NEXT_4.map { next to coords[curr]!! + it.step }
        }
      }
    )

    while (queue.isNotEmpty()) {
      val (curr, coord) = queue.removeFirst()
      if (curr in coords || coord in taken) continue

      if (coords.all { (next, nextCoord) -> dists[curr]!![next]!! == (coord - nextCoord).manhattan() }) {
        coords[curr] = coord
        taken += coord
        queue += conns[curr].orEmpty()
          .filter { it !in coords }
          .flatMap { next ->
            Directions.NEXT_4.map { next to coords[curr]!! + it.step }
          }
          .filter { it.second !in taken }
      }
    }

    return coords[2026]?.let { "${it.x},${it.y}" }
  }
}

fun main() = SomeDay.mainify(Day6)
