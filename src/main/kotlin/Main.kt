package org.example

fun main() {
//    val line  =readLine()
//    if (line != null) {
//        val parts = line.split(" ").mapNotNull { it.toIntOrNull() }
//        if (parts.size >= 2) {
//            val result = clockAngle(hour = parts[0], minute = parts[1])
//            if (result % 1.0 == 0.0) {
//                println(result.toInt())
//            } else {
//                print(result)
//            }
//        }
//    }

    val line  =readLine()
    if (line != null) {
        val cleared = line
            .replace("[", "")
            .replace("]", "")
            .replace("\"", "")
            .replace("'", "")
            .replace(",", "")
        val fruit = cleared.split("").filter { it.isNotEmpty() }
        println(sortFruit(fruit))
    } else {
        println(sortFruit(emptyList()))
    }
}

fun sortFruit(fruit: List<String>): Int {
    var oranges = 0
    var steps = 0
    for (f in fruit) {
        if (f == "o") oranges++
        else steps += oranges
    }

    return steps
}

fun clockAngle(hour: Int, minute: Int): Double {
    val hourAngle = 30 * (hour % 12) + 0.5 * minute
    val minuteAngle = 6.0 * minute
    val diff = if (hourAngle > minuteAngle) hourAngle - minuteAngle else minuteAngle - hourAngle

    return if (diff > 180) 360 - diff else diff
}