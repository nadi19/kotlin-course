package lessons.lesson27.homeworks

//Задание 1
//Создай Enum со статусами прохождения теста (passed, broken, failed).
enum class TestStatus {
    PASSED,
    BROKEN,
    FAILED }

//Создай Enum с типами жилой недвижимости для сайта аренды,
// включая человекопонятные названия этих типов.
enum class PropertyType(val displayName: String) {
    APARTMENT("Квартира"),
    HOUSE("Дом"),
    ROOM("Комната"),
    STUDIO("Студия"),
    TOWNHOUSE("Таунхаус")
}
//Создай Enum с планетами солнечной системы,
// включая расстояние до солнца в астрономических единицах и вес планеты.
enum class Planet(val distanceFromSun: Double, val weight: Double) {
    MERCURY(0.39, 0.055),
    VENUS(0.72, 0.815),
    EARTH(1.00, 1.000),
    MARS(1.52, 0.107),
    JUPITER(5.20, 317.8),
    SATURN(9.58, 95.2),
    URANUS(19.22, 14.5),
    NEPTUNE(30.05, 17.1)
}

//Задание 2
//Создай функцию, которая выводит на печать человекочитаемые названия
// типов недвижимости в порядке возрастания длины названия enum.
fun printProperty() {
    PropertyType.entries
        .sortedBy { it.displayName.length }
        .forEach { println(it.displayName) }
}

//Задание 3
//Создай функцию, которая принимает лямбду без аргументов и
// возвращаемого значения и возвращает Enum со статусом прохождения теста
// в зависимости от того как выполнится принятая лямбда:
//если без исключений - PASSED
//если будет AssertionError - FAILED
//прочие исключения  - BROKEN
fun runTest(block: () -> Unit): TestStatus = try {
    block()
    TestStatus.PASSED
} catch (e: AssertionError) {
    TestStatus.FAILED
} catch (e: Throwable) {
    TestStatus.BROKEN
}

//Задание 4
//Создай функцию, которая принимает лямбду и возвращает enum планеты.
// Лямбда должна принимать планету и возвращать булево значение.
// Лямбда здесь выступает в качестве фильтра, который должен отфильтровать список всех
// планет по какому-либо признаку (расстояние или вес).
// Вернуть нужно первый элемент из отфильтрованного списка или выкинуть исключение если список пустой.
fun findPlanet(filter: (Planet) -> Boolean): Planet =
    Planet.entries.firstOrNull(filter)
        ?: throw NoSuchElementException("Нет планеты, удовлетворяющей условию")

fun main() {
    printProperty()

    println(runTest { })
    println(runTest { assert(false) })
    println(runTest { throw RuntimeException("boom") })

    println(findPlanet { it.distanceFromSun < 1.0 })
    println(findPlanet { it.weight > 100 })
}