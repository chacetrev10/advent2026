package io.advent.day4

import java.io.File

class Kot04 {

    fun slicesEqual(slices: List<String>, sliceLength: Int): Boolean {
        for(i in 0 until sliceLength){
            val validChars = mutableSetOf<Char>()
            for(slice in slices){
                if(i < slice.length && slice[i] != '?'){
                    if(validChars.isEmpty()){
                        validChars.add(slice[i])
                    } else if(!validChars.contains(slice[i])){
                        return false
                    }
                }
            }
        }
        return true
    }

    fun getNumInstructions(input: String): Int {
        for(size in 1 until input.length) {
            // probably don't need to chunk the slices and can just jump indexes in the string itself
            val slices = input.chunked(size)
            if(slicesEqual(slices, size)) return size
        }
        return input.length
    }
}

fun main(){
    val content = File("src/main/java/io/advent/day4/barcodes.txt")
    val kot04 = Kot04()
    //pt 1
//    var total = 0
//    content.forEachLine { line ->
//        run {
//            total += kot04.getNumInstructions(line.toString())
//        }
//    }

    //pt 2
    val longBarcode = content.readLines().reduce { acc, line -> acc + line }
    print(kot04.getNumInstructions(longBarcode))

}