package year2025.problem06

import kotlin.collections.filter
import kotlin.io.path.Path
import kotlin.io.path.readLines


fun main() {
    val lines = Path("src/main/kotlin/year2025/problem06/06.txt")
        .readLines()
        .filter(String::isNotBlank)
    println(solve1(lines))
    println(solve2(lines))
}

private fun solve1(lines: List<String>): Long {
    val rows = lines.dropLast(1).map { line ->
        line.trim().split(Regex("\\s+")).map(String::toLong)
    }
    val operations = lines.last().trim().split(Regex("\\s+"))

    return rows[0].indices.sumOf { col ->
        when (operations[col]) {
            "+" -> rows.sumOf { it[col] }
            "*" -> rows.fold(1L) { acc, row -> acc * row[col] }
            else -> error("Unknown operation: ${operations[col]}")
        }
    }
}

private fun solve2(lines: List<String>): Long {
    val maxLength = lines.maxOf(String::length)

    var result = 0L
    val pendingNumbers = mutableListOf<Long>()
    var pendingOperation: Char? = null

    fun flush() {
        result += when (pendingOperation) {
            '+' -> pendingNumbers.sum()
            '*' -> pendingNumbers.fold(1L) { acc, n -> acc * n }
            else -> 0L
        }
        pendingNumbers.clear()
        pendingOperation = null
    }

    for (col in maxLength - 1 downTo 0) {
        val token = buildString {
            for (line in lines) {
                if (col >= line.length) continue

                when (val ch = line[col]) {
                    '+', '*' -> pendingOperation = ch
                    else -> append(ch)
                }
            }
        }.trim()

        token.toLongOrNull()?.let(pendingNumbers::add)

        if (pendingOperation != null) {
            flush()
        }
    }
    return result
}