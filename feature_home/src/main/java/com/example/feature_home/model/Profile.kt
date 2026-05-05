package com.example.feature_home.model

data class Profile(
    val username: String,
    val email: String,
    val age: Int,
    val gender: Gender
)

enum class Gender {
    FEMALE,
    MALE,
    OTHER
}
