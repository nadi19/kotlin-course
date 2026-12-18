package lessons.lesson28.homeworks

import java.time.Instant
import java.time.LocalDate
import java.time.Period
import java.time.*
import java.time.format.DateTimeFormatter
import java.time.temporal.Temporal

fun main() {
    // 1. Текущая метка времени
    val currentTimestamp: Instant = Instant.now()
    println(currentTimestamp)

    // 2. Дата своего дня рождения
    val birthday = LocalDate.of(1995, 7, 14)

    // 3. Период между датой рождения и текущей датой
    val today = LocalDate.now()
    val period: Period = Period.between(birthday, today)
    println("Мне ${period.years} лет")

    // 5. Объекты дат/времени без now()
    val localDate = LocalDate.of(2024, 3, 15)
    val localTime = LocalTime.of(14, 30, 45)
    val localDateTime = LocalDateTime.of(2024, 3, 15, 14, 30, 45)
    val zonedDateTime = ZonedDateTime.of(2024, 3, 15, 14, 30, 45, 0, ZoneId.of("Europe/Moscow"))
    val offsetDateTime = OffsetDateTime.of(2024, 3, 15, 14, 30, 45, 0, ZoneOffset.of("+03:00"))
    val instant = Instant.ofEpochSecond(1710509445)
    val temporals: List<Temporal> = listOf(
        localDate, localTime, localDateTime, zonedDateTime, offsetDateTime, instant
    )
    println("=== Собственное форматирование ===")
    temporals.forEach { println(formatCustom(it)) }
    println("=== ISO форматирование ===")
    temporals.forEach { println(formatIso(it)) }

    // 6. Определение поколения
    println("=== Поколения ===")
    birthday.identifyGeneration()
    LocalDate.of(1950, 5, 1).identifyGeneration()
    LocalDate.of(2000, 1, 1).identifyGeneration()
    LocalDate.of(1980, 1, 1).identifyGeneration()

    // 7. Две даты и форматтер "месяц и день"
    val date1 = LocalDate.of(2023, 2, 25)
    val date2 = LocalDate.of(2024, 2, 25)
    val formatter = DateTimeFormatter.ofPattern("MMMM dd")

    // 8. Первая дата + 10 дней
    val firstPlusTen = date1.plusDays(10)
    println("Первая дата + 10 дней: ${firstPlusTen.format(formatter)}")

    // 9. Вторая дата + 10 дней
    val secondPlusTen = date2.plusDays(10)
    println("Вторая дата + 10 дней: ${secondPlusTen.format(formatter)}")
}

// 4. Собственное форматирование
fun formatCustom(temporal: Temporal): String {
    return when (temporal) {
        is ZonedDateTime -> temporal.format(
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z")
        )
        is OffsetDateTime -> temporal.format(
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss XXX")
        )
        is LocalDateTime -> temporal.format(
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
        )
        is LocalDate -> temporal.format(
            DateTimeFormatter.ofPattern("yyyy-MM-dd")
        )
        is LocalTime -> temporal.format(
            DateTimeFormatter.ofPattern("HH:mm:ss")
        )
        is Instant -> temporal.atZone(ZoneId.systemDefault()).format(
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z")
        )
        else -> temporal.toString()
    }
}

// 4. ISO форматирование
fun formatIso(temporal: Temporal): String {
    return when (temporal) {
        is ZonedDateTime -> temporal.format(DateTimeFormatter.ISO_ZONED_DATE_TIME)
        is OffsetDateTime -> temporal.format(DateTimeFormatter.ISO_OFFSET_DATE_TIME)
        is LocalDateTime -> temporal.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
        is LocalDate -> temporal.format(DateTimeFormatter.ISO_LOCAL_DATE)
        is LocalTime -> temporal.format(DateTimeFormatter.ISO_LOCAL_TIME)
        is Instant -> temporal.toString()
        else -> temporal.toString()
    }
}

// 6. Приватные эталонные даты для identifyGeneration
private val boomerStart = LocalDate.of(1946, 1, 1)
private val boomerEnd = LocalDate.of(1964, 12, 31)
private val zoomerStart = LocalDate.of(1997, 1, 1)
private val zoomerEnd = LocalDate.of(2012, 12, 31)

fun LocalDate.identifyGeneration() {
    val isBoomer = !this.isBefore(boomerStart) && !this.isAfter(boomerEnd)
    val isZoomer = !this.isBefore(zoomerStart) && !this.isAfter(zoomerEnd)

    when {
        isBoomer -> println("Бумер")
        isZoomer -> println("Зумер")
        else -> println("Не определено")
    }
}