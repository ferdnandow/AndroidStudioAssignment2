package com.example.myapplication

class Review(
    val email: String,
    val daysStay: Int,
    val location: Float,
    val valueForMoney: Float,
    val staff: Float
) {
    fun calculateScore(): Float {
        return (location * 0.4f) + (valueForMoney * 0.3f) + (staff * 0.3f)
    }
}