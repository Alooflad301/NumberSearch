package com.example.numbersearch

object ArraySearcher {

    fun findNearest(arr: IntArray, target: Int): Int {
        var closestNumber = arr[0]
        var minDistance = kotlin.math.abs(arr[0] - target)

        for (i in 1 until arr.size) {
            val currentDistance = kotlin.math.abs(arr[i] - target)
            if (currentDistance < minDistance) {
                minDistance = currentDistance
                closestNumber = arr[i]
            }
        }
        return closestNumber
    }
}
