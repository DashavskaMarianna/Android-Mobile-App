package com.example.lab3

data class Destination(
    val id: Int,
    val title: String,
    val shortDesc: String,
    val fullDesc: String
)

val sampleDestinations = listOf(
    Destination(
        id = 1,
        title = "Львів",
        shortDesc = "Культурна столиця України",
        fullDesc = "Львів — місто з унікальною архітектурою, кавою, старим центром ЮНЕСКО та атмосферою Європи."
    ),
    Destination(
        id = 2,
        title = "Карпати",
        shortDesc = "Гори, ліси, відпочинок",
        fullDesc = "Карпати — ідеальне місце для хайкінгу, лиж, водоспадів, полонин і традиційної кухні."
    ),
    Destination(
        id = 3,
        title = "Київ",
        shortDesc = "Столиця з історією",
        fullDesc = "Київ — древнє місто на Дніпрі з Лаврою, Софією Київською, Подолом і сучасними кварталами."
    )
)
