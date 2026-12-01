package com.example.domain.model

import java.util.Calendar

/**
 * Lightweight API-24-safe calendar date value without requiring java.time desugaring.
 */
data class StudyDate(
    val year: Int,
    val month: Int,
    val day: Int
) : Comparable<StudyDate> {

    fun toIso(): String {
        val m = month.toString().padStart(2, '0')
        val d = day.toString().padStart(2, '0')
        return "$year-$m-$d"
    }

    fun formatShort(): String {
        val d = day.toString().padStart(2, '0')
        val monthName = when (month) {
            1 -> "Jan"
            2 -> "Feb"
            3 -> "Mar"
            4 -> "Apr"
            5 -> "May"
            6 -> "Jun"
            7 -> "Jul"
            8 -> "Aug"
            9 -> "Sep"
            10 -> "Oct"
            11 -> "Nov"
            12 -> "Dec"
            else -> ""
        }
        return "$d $monthName"
    }

    fun formatDdMm(): String {
        val d = day.toString().padStart(2, '0')
        val m = month.toString().padStart(2, '0')
        return "$d/$m"
    }

    fun dayOfWeekShort(): String {
        val cal = toCalendar()
        return when (cal.get(Calendar.DAY_OF_WEEK)) {
            Calendar.SUNDAY -> "Sun"
            Calendar.MONDAY -> "Mon"
            Calendar.TUESDAY -> "Tue"
            Calendar.WEDNESDAY -> "Wed"
            Calendar.THURSDAY -> "Thu"
            Calendar.FRIDAY -> "Fri"
            Calendar.SATURDAY -> "Sat"
            else -> ""
        }
    }

    fun plusDays(days: Int): StudyDate {
        val cal = toCalendar()
        cal.add(Calendar.DAY_OF_MONTH, days)
        return StudyDate(
            year = cal.get(Calendar.YEAR),
            month = cal.get(Calendar.MONTH) + 1,
            day = cal.get(Calendar.DAY_OF_MONTH)
        )
    }

    fun daysUntil(other: StudyDate): Int {
        val startMillis = toCalendar().timeInMillis
        val endMillis = other.toCalendar().timeInMillis
        val diff = endMillis - startMillis
        return (diff / (24L * 60L * 60L * 1000L)).toInt()
    }

    private fun toCalendar(): Calendar = Calendar.getInstance().apply {
        set(Calendar.YEAR, year)
        set(Calendar.MONTH, month - 1)
        set(Calendar.DAY_OF_MONTH, day)
        set(Calendar.HOUR_OF_DAY, 12)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }

    override fun compareTo(other: StudyDate): Int {
        if (year != other.year) return year.compareTo(other.year)
        if (month != other.month) return month.compareTo(other.month)
        return day.compareTo(other.day)
    }

    companion object {
        fun fromIso(iso: String): StudyDate {
            val parts = iso.split("-")
            return StudyDate(
                year = parts[0].toInt(),
                month = parts[1].toInt(),
                day = parts[2].toInt()
            )
        }

        fun todayOrAssessmentStart(): StudyDate {
            val cal = Calendar.getInstance()
            val deviceToday = StudyDate(
                year = cal.get(Calendar.YEAR),
                month = cal.get(Calendar.MONTH) + 1,
                day = cal.get(Calendar.DAY_OF_MONTH)
            )
            val assessmentStart = StudyDate(2026, 12, 1)
            val assessmentEnd = StudyDate(2027, 1, 9)
            return when {
                deviceToday < assessmentStart -> assessmentStart
                deviceToday > assessmentEnd -> assessmentStart
                else -> deviceToday
            }
        }
    }
}
