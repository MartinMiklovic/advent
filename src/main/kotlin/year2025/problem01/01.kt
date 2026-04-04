package year2025.problem01

import kotlin.io.path.Path
import kotlin.io.path.readLines


enum class Direction {
    LEFT, RIGHT
}

data class Rotation(val direction: Direction, val distance: Int)

const val INITIAL_POSITION = 50

fun main() {
    println(solve1(prepareInput()))
    println(solve2(prepareInput()))
}

private fun prepareInput(): List<Rotation> {
    val lines = Path("src/main/kotlin/year2025/01.txt").readLines()
    val rotations = mutableListOf<Rotation>()
    lines.forEach {
        val direction = it[0]
        val distance = it.substring(1).toInt()
        rotations.add(
            when (direction) {
                'R' -> Rotation(Direction.RIGHT, distance)
                'L' -> Rotation(Direction.LEFT, distance)
                else -> throw IllegalArgumentException("Invalid direction provided: $direction")
            }
        )
    }
    return rotations
}

private fun solve1(rotations: List<Rotation>): Int {
    var result = 0
    var position = INITIAL_POSITION

    for (rotation in rotations) {
        position = when (rotation.direction) {
            Direction.RIGHT -> (position + rotation.distance) % 100
            Direction.LEFT -> (((position - rotation.distance) % 100) + 100) % 100
        }
        if (position == 0) {
            ++result
        }
    }
    return result
}

private fun solve2(rotations: List<Rotation>): Int {
    var result = 0
    var position = INITIAL_POSITION

    for (rotation in rotations) {
        val rotationsToZero = when (rotation.direction) {
            Direction.RIGHT -> {
                // number of rotations to 0 to right
                100 - position
            }

            Direction.LEFT -> {
                // number of rotations to 0 to left
                if (position == 0) 100 else position
            }
        }

        if (rotationsToZero <= rotation.distance) {
            result += 1 + (rotation.distance - rotationsToZero) / 100
        }

        position = when (rotation.direction) {
            Direction.RIGHT -> ((position + rotation.distance) % 100 + 100) % 100
            Direction.LEFT -> ((position - rotation.distance) % 100 + 100) % 100
        }
    }

    return result
}