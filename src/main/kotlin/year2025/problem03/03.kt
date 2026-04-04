package year2025.problem03

import kotlin.io.path.Path
import kotlin.io.path.readLines

fun main() {
    println(solve1(prepareInput()))
    println(solve2(prepareInput()))
}

private fun prepareInput() =
    Path("src/main/kotlin/year2025/03.txt")
        .readLines()
        .map { line ->
            line.map { num ->
                num.digitToInt()
            }
        }

private fun solve1(input: List<List<Int>>) =
    input.fold(0) { acc, batteries ->
        val first = batteries.findIndexWithMax(0, batteries.size - 2)
        val second = batteries.findIndexWithMax(first + 1, batteries.size - 1)
        acc + "${batteries[first]}${batteries[second]}".toInt()
    }

private fun solve2(input: List<List<Int>>) =
    input.fold(0L) { acc, batteries ->
        val indexes = mutableListOf<Int>()
        var currentIndex = 0
        for (i in 11 downTo 0) {
            currentIndex = batteries.findIndexWithMax(currentIndex, batteries.size - i - 1)
            indexes.add(currentIndex)
            currentIndex++
        }
        acc + indexes.map { batteries[it] }.joinToString("").toLong()
    }

private fun List<Int>.findIndexWithMax(from: Int, to: Int): Int {
    var max = from
    for (i in from..to) {
        if (this[i] > this[max]) {
            max = i
        }
    }
    return max
}