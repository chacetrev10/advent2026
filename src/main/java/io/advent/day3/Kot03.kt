package io.advent.day3

import java.io.File

data class SquareCoords(
    val p1: Pair<Int, Int>,
    val p2: Pair<Int, Int>,
    val p3: Pair<Int, Int>,
    val p4: Pair<Int, Int>
) {
    fun getCoords(): List<Pair<Int, Int>> {
        return listOf(p1, p2, p3, p4)
    }

    fun isValid(forest: List<List<Char>>): Boolean {
        return this.getCoords().all({ safeCoordCheck(it, forest) })
    }

    fun safeCoordCheck(coord: Pair<Int, Int>, forest: List<List<Char>>): Boolean {
        if (coord.first < 0 || coord.first > forest.lastIndex) return false
        if (coord.second < 0 || coord.second > forest[0].lastIndex) return false
        return true
    }
}

class Kot03 {

    fun findNumberSquares(forest: List<List<Char>>, coord: Pair<Int, Int>): Int {
        var numSquares = 0
        for (i in 1..forest.lastIndex) {
            val allSquareCoords = mutableListOf<SquareCoords>()
//            val potentialSquaure = getStandardSquareCoords(coord, i)
//            if(potentialSquaure.isValid(forest)){
//                allSquareCoords.add(potentialSquaure)
//            }

            allSquareCoords.addAll(getDiaganolSquareCoords(coord, i, forest))
            allSquareCoords.forEach { it ->
                val isNatural = it.getCoords().any { forest[it.first][it.second] == '.' }
                if (!isNatural) numSquares++
            }
        }
        return numSquares

    }

    // use for part 1
    fun getStandardSquareCoords(coord: Pair<Int, Int>, squareSize: Int): SquareCoords {
        return SquareCoords(
            coord,
            coord.first + squareSize to coord.second + squareSize,
            coord.first + squareSize to coord.second,
            coord.first to coord.second + squareSize
        )
    }

    fun getDiaganolSquareCoords(coord: Pair<Int, Int>, maxSize: Int, forest: List<List<Char>>): List<SquareCoords> {
        val options = mutableListOf<SquareCoords>()
        for (i in 1..maxSize) {
            val x = maxSize - i
                val secondCoord = coord.first - i to coord.second + x
                val dFirst = coord.first - secondCoord.first
                val dSecond = coord.second - secondCoord.second
                val thirdCoord = coord.first - dSecond to coord.second + dFirst
                val fourthCoord = secondCoord.first - dSecond to secondCoord.second + dFirst

                val squareCoords = SquareCoords(
                    coord,
                    secondCoord,
                    thirdCoord,
                    fourthCoord,
                )

                if (squareCoords.isValid(forest)) {
                    options.add(squareCoords)
                }

        }
        return options

    }
}

fun main() {
    val content = File("src/main/java/io/advent/day3/forest.txt")
    val forest = mutableListOf<MutableList<Char>>()
    content.forEachLine { line -> forest.add(line.toMutableList()) }

    var numSquares = 0

    val kot03 = Kot03()
    for (i in 0..forest.lastIndex) {
        for (j in 0..forest[i].lastIndex) {
            if(forest[j][i] == '#') {
                numSquares += kot03.findNumberSquares(forest, Pair(j, i))
            }
        }
    }
    println(numSquares)

}