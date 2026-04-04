package year2025.problem04

import kotlin.io.path.Path
import kotlin.io.path.readLines

private const val PAPER_ROLL = "@"
private const val MAX_PAPER_ROLLS = 3

fun main() {
    println(solve1(prepareInput()))
    println(solve2(prepareInput()))
}

private fun prepareInput() =
    Path("src/main/kotlin/year2025/04.txt")
        .readLines()
        .map { line ->
            line.split("").filter { it.isNotEmpty() }.toMutableList()
        }

private fun solve1(grid: List<List<String>>): Int {
    var result = 0
    for (y in 0..<grid.size) {
        for (x in 0..<grid[y].size) {
            if (grid[y][x] != PAPER_ROLL) continue
            if (evaluateNeighbours(grid, y, x) <= MAX_PAPER_ROLLS) ++result
        }
    }
    return result
}

private fun solve2(grid: List<MutableList<String>>): Int {
    var result = 0

    do {
        var temp = 0
        val paperRollsToBeRemoved = mutableListOf<Pair<Int, Int>>()
        for (y in 0..<grid.size) {
            for (x in 0..<grid[y].size) {
                if (grid[y][x] != PAPER_ROLL) continue
                if (evaluateNeighbours(grid, y, x) <= MAX_PAPER_ROLLS) {
                    ++temp
                    paperRollsToBeRemoved.add(y to x)
                }
            }
        }
        for (cords in paperRollsToBeRemoved) {
            grid[cords.first][cords.second] = "."
        }
        result += temp
    } while (temp > 0)

    return result
}

private fun evaluateNeighbours(grid: List<List<String>>, y: Int, x: Int): Int {
    return evaluateTile(grid, y - 1, x - 1) + // up left
            evaluateTile(grid, y - 1, x + 1) + // up right
            evaluateTile(grid, y - 1, x) +        // up
            evaluateTile(grid, y + 1, x) +        // bottom
            evaluateTile(grid, y, x - 1) +         // left
            evaluateTile(grid, y, x + 1) +         // right
            evaluateTile(grid, y + 1, x - 1) + // down left
            evaluateTile(grid, y + 1, x + 1)   // down right
}

private fun evaluateTile(grid: List<List<String>>, y: Int, x: Int): Int {
    if (x < 0 || y < 0 || y >= grid.size || x >= grid[y].size) {
        return 0
    }
    return if (grid[y][x] == PAPER_ROLL) 1 else 0
}