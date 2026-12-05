package net.olegg.aoc.year2026.day5

import net.olegg.aoc.someday.SomeDay
import net.olegg.aoc.utils.parseInts
import net.olegg.aoc.utils.toPair
import net.olegg.aoc.year2026.DayOf2026

/**
 * See [Year 2026, Day 5](https://adventofcode.com/2026/day/5)
 */
object Day5 : DayOf2026(5) {
  override fun first(): Any? {
    val ops = data.split(" ")
      .map { it.removePrefix("[").removeSuffix("]") }
      .map { Op.parse(it) }

    val queue = ArrayDeque(listOf("0" to 0))
    val seen = mutableSetOf<String>()

    while (queue.isNotEmpty()) {
      val curr = queue.removeFirst()
      if (!seen.add(curr.first) || curr.second >= 3) {
        continue
      }

      queue += ops.map { it.apply(curr.first) to curr.second + 1 }
    }

    return seen.sumOf { it.toBigInteger() }
  }

  override fun second(): Any? {
    val ops = data.split(" ")
      .map { it.removePrefix("[").removeSuffix("]") }
      .map { Op.parse(it) }

    val queue = ArrayDeque(listOf("0"))
    val seen = mutableSetOf<String>()

    while (queue.isNotEmpty()) {
      val curr = queue.removeFirst()
      if (!seen.add(curr)) {
        continue
      }

      queue += ops.map { it.apply(curr) }
        .filter { it.length <= 4 }
        .filter { it !in seen }
    }

    return seen.sumOf { it.toBigInteger() }
  }

  sealed interface Op {
    fun apply(buffer: String): String

    data class Append(
      val value: Int,
    ) : Op {
      override fun apply(buffer: String): String {
        return "$buffer$value".toBigInteger().toString()
      }
    }

    data class Multiply(
      val value: Int,
    ) : Op {
      override fun apply(buffer: String): String {
        return buffer.toBigInteger().times(value.toBigInteger()).toString()
      }
    }

    data class Divide(
      val value: Int,
    ) : Op {
      override fun apply(buffer: String): String {
        return buffer.toBigInteger().divide(value.toBigInteger()).toString()
      }
    }

    data class Replace(
      val from: Int,
      val to: Int,
    ) : Op {
      override fun apply(buffer: String): String {
        return buffer.replace(from.toString(), to.toString())
      }
    }

    data object Oct : Op {
      override fun apply(buffer: String): String {
        return buffer.toBigInteger(10).toString(8)
      }
    }

    data object Backspace : Op {
      override fun apply(buffer: String): String {
        return buffer.dropLast(1).ifEmpty { "0" }
      }
    }

    companion object {
      fun parse(rawOp: String): Op {
        return when {
          rawOp == "bksp" -> Backspace
          rawOp == "oct" -> Oct
          "->" in rawOp -> rawOp.parseInts("->").toPair().let { Replace(it.first, it.second) }
          rawOp[0] == '/' -> Divide(rawOp.drop(1).toInt())
          rawOp[0] == '*' -> Multiply(rawOp.drop(1).toInt())
          else -> Append(rawOp.toInt())
        }
      }
    }
  }
}

fun main() = SomeDay.mainify(Day5)
