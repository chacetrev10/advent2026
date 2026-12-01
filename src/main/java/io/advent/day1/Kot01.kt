package io.advent.day1

import java.io.File

fun main(args: Array<String>) {
    val content = File("src/main/java/io/advent/day1/ids.txt")
    val freqMap = HashMap<Int, Int>()
    content.forEachLine {
        val key = it.toInt()
        freqMap[key] = freqMap.getOrDefault( key, 0) + 1
    }
    val sum = freqMap.entries
        .sortedByDescending { it.value }.reversed()
        .take(3).map { it.key }.reduce(Int::times)

    print(sum)
}