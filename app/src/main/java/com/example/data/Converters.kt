package com.example.data

import androidx.room.TypeConverter
import java.util.Date

class Converters {

    @TypeConverter
    fun fromTimestamp(value: Long?): Date? {
        return value?.let { Date(it) }
    }

    @TypeConverter
    fun dateToTimestamp(date: Date?): Long? {
        return date?.time
    }

    @TypeConverter
    fun fromStringList(value: List<String>?): String {
        if (value.isNullOrEmpty()) return ""
        return value.joinToString("|||")
    }

    @TypeConverter
    fun toStringList(value: String?): List<String> {
        if (value.isNullOrBlank()) return emptyList()
        return value.split("|||").map { it.trim() }
    }

    @TypeConverter
    fun fromStringMap(value: Map<String, String>?): String {
        if (value.isNullOrEmpty()) return ""
        return value.entries.joinToString(";;;") { "${it.key}:::${it.value}" }
    }

    @TypeConverter
    fun toStringMap(value: String?): Map<String, String> {
        if (value.isNullOrBlank()) return emptyMap()
        val result = mutableMapOf<String, String>()
        value.split(";;;").forEach { pairStr ->
            val parts = pairStr.split(":::", limit = 2)
            if (parts.size == 2) {
                result[parts[0]] = parts[1]
            }
        }
        return result
    }
}
