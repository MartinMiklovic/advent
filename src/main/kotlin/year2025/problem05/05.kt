package year2025.problem05

import kotlin.io.path.Path
import kotlin.io.path.readLines

private data class Interval(val start: Long, val end: Long)
private data class MutableInterval(var start: Long, var end: Long)
private data class Input(
    val intervals: MutableList<Interval>,
    val ingredientIds: MutableList<Long>,
)


fun main() {
    println(solve1(prepareInput()))
    println(solve2(prepareInput().intervals))
}

private fun prepareInput(): Input {
    val intervals: MutableList<Interval> = mutableListOf()
    val ingredientIds: MutableList<Long> = mutableListOf()
    Path("src/main/kotlin/year2025/05.txt")
        .readLines()
        .forEach { line ->
            if (line.isEmpty()) {
                return@forEach
            }
            if (line.contains("-")) {
                val interval = line.split("-")
                intervals.add(Interval(interval[0].toLong(), interval[1].toLong()))
            } else {
                ingredientIds.add(line.toLong())
            }
        }
    return Input(intervals, ingredientIds)
}

private fun solve1(input: Input): Int {
    return input.ingredientIds.count { ingredientId ->
        input.intervals.any { interval ->
            ingredientId >= interval.start && ingredientId <= interval.end
        }
    }
}

private fun solve2(intervals: MutableList<Interval>): Long {
    var result = 0L
    intervals.sortWith(compareBy { it.start })
    val merged = mutableListOf<MutableInterval>()
    merged.add(MutableInterval(intervals[0].start, intervals[0].end))

    for (i in 1 until intervals.size) {
        val current = intervals[i]
        val lastMerge = merged.last()

        if (current.start <= lastMerge.end) {
            lastMerge.end = if (current.end > lastMerge.end) current.end else lastMerge.end
        } else {
            merged.add(MutableInterval(current.start, current.end))
        }
    }

    merged.forEach {
        result += it.end - it.start + 1
    }

    return result
}