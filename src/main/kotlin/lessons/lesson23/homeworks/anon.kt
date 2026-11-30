package lessons.lesson23.homeworks

/*Создай функцию, которая принимает список чисел и возвращает среднее арифметическое всех чётных чисел этого списка. С помощью require проверь, что список не пустой.
Создай аналогичную анонимную функцию.
Создай аналогичное лямбда выражение с указанием типа.
Создай лямбда выражение без указания типа.
 */


fun averageEven(numbers: List<Int>): Double {
    require(numbers.isNotEmpty()) { "Список не должен быть пустым" }
    val evenNumbers = numbers.filter { it % 2 == 0 }
    require(evenNumbers.isNotEmpty()) { "В списке нет чётных чисел" }
    return evenNumbers.sum().toDouble() / evenNumbers.size
}
//Анонимная функция
val averageEven = fun(numbers: List<Int>): Double {
    require(numbers.isNotEmpty()) { "Список не должен быть пустым" }
    val evenNumbers = numbers.filter { it % 2 == 0 }
    require(evenNumbers.isNotEmpty()) { "В списке нет чётных чисел" }
    return evenNumbers.sum().toDouble() / evenNumbers.size
}
//Лямбда выражение с указанием типа
val averageEven1: (List<Int>) -> Double = { numbers ->
    require(numbers.isNotEmpty()) { "Список не должен быть пустым" }
    val evenNumbers = numbers.filter { it % 2 == 0 }
    require(evenNumbers.isNotEmpty()) { "В списке нет чётных чисел" }
    evenNumbers.sum().toDouble() / evenNumbers.size
}
//Лямбда выражение без указания типа
val averageEven2 = { numbers: List<Int> ->
    require(numbers.isNotEmpty()) { "Список не должен быть пустым" }
    val evenNumbers = numbers.filter { it % 2 == 0 }
    require(evenNumbers.isNotEmpty()) { "В списке нет чётных чисел" }
    evenNumbers.sum().toDouble() / evenNumbers.size
}

/*Создай функцию, которая принимает большое число и возвращает сумму цифр этого числа. Сделай проверку, что входящее число больше нуля. Подсказка: для парсинга символа в число можно использовать функцию digitToInt()
Создай аналогичную анонимную функцию.
Создай аналогичное лямбда выражение с указанием типа.
Создай лямбда выражение без указания типа.
Проверь, что лямбда выражение работает правильно с помощью нескольких наборов данных.
 */

fun sumOfDigits(number: Long): Int {
    require(number > 0) { "Число должно быть больше нуля" }
    return number.toString().sumOf { it.digitToInt() }
}
//Анонимная функция
val sumOfDigits = fun(number: Long): Int {
    require(number > 0) { "Число должно быть больше нуля" }
    return number.toString().sumOf { it.digitToInt() }
}
//Лямбда выражение с указанием типа
val sumOfDigits1: (Long) -> Int = { number ->
    require(number > 0) { "Число должно быть больше нуля" }
    number.toString().sumOf { it.digitToInt() }
}
//Лямбда выражение без указания типа
val sumOfDigits2 = { number: Long ->
    require(number > 0) { "Число должно быть больше нуля" }
    number.toString().sumOf { it.digitToInt() }
}

/*Создай функцию-расширение списка чисел, которая будет возвращать множество дубликатов чисел (встречающихся в списке более одного раза).
Создай аналогичную анонимную функцию.
Создай аналогичное лямбда выражение с указанием типа.
Проверь, что лямбда выражение работает правильно с помощью нескольких наборов данных.
 */
fun List<Int>.duplicates(): Set<Int> {
    val seen = mutableSetOf<Int>()
    val result = mutableSetOf<Int>()
    for (item in this) {
        if (!seen.add(item)) {
            result.add(item)
        }
    }
    return result
}
//Анонимная функция
val duplicates = fun(numbers: List<Int>): Set<Int> {
    val seen = mutableSetOf<Int>()
    val result = mutableSetOf<Int>()
    for (item in numbers) {
        if (!seen.add(item)) {
            result.add(item)
        }
    }
    return result
}
//Лямбда выражение с указанием типа
val duplicates1: (List<Int>) -> Set<Int> = { numbers ->
    val seen = mutableSetOf<Int>()
    val result = mutableSetOf<Int>()
    for (item in numbers) {
        if (!seen.add(item)) {
            result.add(item)
        }
    }
    result
}


