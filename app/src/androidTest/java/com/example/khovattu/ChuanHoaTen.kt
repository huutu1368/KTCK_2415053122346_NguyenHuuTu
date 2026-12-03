package com.example.khovattu

fun String.chuanHoaTen_2346(): String = trim()

fun String.vietTatTen_2346(): String =
    trim().split(Regex("[\\s\\p{Z}\\u0085]+"))
        .filter { it.isNotEmpty() }
        .joinToString("") { it.first().uppercase() }