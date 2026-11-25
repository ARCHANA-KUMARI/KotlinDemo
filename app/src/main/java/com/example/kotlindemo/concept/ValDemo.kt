package com.example.kotlindemo.concept

fun main() {
    val name = "Android"
    val age = 30

    println(name)
    println(age)

    //   name = "Kotlin" // This line will cause a compilation error because 'name' is declared as 'val' and cannot be reassigned.
    // 'val' cannot be reassigned.

    val currentTime = System.currentTimeMillis()
    //  currentTime = 1234567890L // This line will also cause a compilation error for the same reason.

    //vvi
    val list = mutableListOf(1, 2, 3)
    list.add(4) // This is allowed because we are modifying the contents of the list, not reassigning the 'list' variable itself.
    //  list = mutableListOf(5,6,7) // This line will cause a compilation error because 'list' is declared as 'val' and cannot be reassigned.
}

object ApiConstants {

    const val BASE_URL = "https://api.example.com"

    val timeout = 30_000L //

}

class ValDeclare {
    val timeout =
        30_000L // It can be in   init block or in constructor or in class body but it must be initialized before use.
}