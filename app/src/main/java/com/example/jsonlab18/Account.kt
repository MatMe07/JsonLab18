package com.example.jsonlab18

data class Account(
    val id: Int,
    val owner: String,
    val balance: Double,
    val blocked: Boolean,
    val bank: Bank,
    val cards: List<String>
)
