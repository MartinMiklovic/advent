package year2025.problem07

import common.Position
import kotlin.io.path.Path
import kotlin.io.path.readLines


fun main() {
    val map = Path("src/main/kotlin/year2025/problem07/07.txt")
        .readLines()
        .map { it -> it.split("").filter { it.isNotEmpty() } }
    println(solve1(map))
    println(solve2(map))
}

fun solve1(map: List<List<String>>): Int {
    var beams: MutableSet<Position> = mutableSetOf()
    var splits = 0
    beams.add(
        Position(
            0,
            map[0].indexOfFirst { it == "S" }
        ),
    )
    while (true) {
        if (beams.isEmpty()) {
            break
        }
        val newBeams: MutableSet<Position> = mutableSetOf()
        beams.forEach { beam ->
            if (beam.x + 1 >= map.size || beam.y >= map[0].size) {
                return@forEach
            }
            when (map[beam.x + 1][beam.y]) {
                "." -> newBeams.add(Position(beam.x + 1, beam.y))
                "^" -> {
                    newBeams.add(Position(beam.x + 1, beam.y - 1))
                    newBeams.add(Position(beam.x + 1, beam.y + 1))
                    ++splits
                }
            }
        }
        beams = newBeams
    }
    return splits
}

fun solve2(map: List<List<String>>): Long {
    var particles: MutableMap<Int, Long> = mutableMapOf()
    particles.put(
        map[0].indexOfFirst { it == "S" },
        1
    )
    map.forEach { line ->
        val updatedParticles: MutableMap<Int, Long> = mutableMapOf()
        particles.forEach { (position, count) ->
            if (line[position] == "^") {
                val updatedLeft = position - 1
                val updatedRight = position + 1
                if (updatedLeft >= 0) {
                    updatedParticles[updatedLeft] = (updatedParticles[updatedLeft] ?: 0) + count
                }
                if (updatedRight < line.size) {
                    updatedParticles[updatedRight] = (updatedParticles[updatedRight] ?: 0) + count
                }
            } else {
                updatedParticles[position] = (updatedParticles[position] ?: 0) + count
            }
        }
        particles = updatedParticles
    }
    return particles.values.sum()
}