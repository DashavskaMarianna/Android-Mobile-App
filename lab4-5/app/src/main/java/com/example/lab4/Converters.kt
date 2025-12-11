package com.example.lab4

import androidx.room.TypeConverter

class Converters {
    @TypeConverter
    fun fromStatus(status: LabStatus): String = status.name

    @TypeConverter
    fun toStatus(value: String): LabStatus = LabStatus.valueOf(value)
}
