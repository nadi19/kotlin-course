package lessons.lesson24.homeworks

//*Задачи на синтаксис функций высшего порядка.
//
//Создай функцию, которая:
//принимает булево значение
//принимает функцию, принимающую строку и ничего не возвращающую
//возвращает целое число
fun task1(arg: Boolean, arg2:(String) -> Unit): Int {
    if (arg) arg2("true branch")
    return if (arg) 1 else 0
}

//Создай функцию расширения целого числа, которая:
//принимает функцию расширения целого числа, принимающую строку и возвращающую список строк
//возвращает список строк
fun Int.task2(arg: Int.(String) -> List<String>): List<String> {
    return this.arg("hello")
}

//Создай функцию с двумя дженериками расширяющую первый дженерик, которая:
//принимает функцию расширяющую первый дженерик, ничего не принимает и возвращает второй дженерик
//возвращает второй дженерик
fun <T, R> T.task3(arg: T.() -> R): R {
    return this.arg()
}

//Создай функцию, которая:
//принимает строку
//возвращает функцию, которая ничего не принимает и возвращает строку
fun task4(text: String): () -> String {
    return { text }
}

//Создай функцию расширяющую дженерик, которая:
//ничего не принимает
//возвращает функцию, принимающую строку и возвращающую дженерик
fun <A> A.task5(): (String) -> A {
    val self = this
    return { _: String -> self }
}

//задание 6
object Colors {
    const val RESET = "\u001B[0m"
    const val RED = "\u001B[31m"
    const val GREEN = "\u001B[32m"
    const val YELLOW = "\u001B[33m"
    const val BLUE = "\u001B[34m"
    const val PURPLE = "\u001B[35m"
    const val CYAN = "\u001B[36m"
    const val WHITE = "\u001B[37m"
}

fun String.colorize(color: String): String {
    return "$color$this${Colors.RESET}"
}

fun String.colorizeWords(wordPainter: (String) -> String): String {
    return this.split(" ")
        .joinToString(" ") { wordPainter(it) }
}

//цвет слова зависит от его характеристик
fun paintByFeatures(word: String): String {
    return when {
        word.firstOrNull()?.isUpperCase() == true -> word.colorize(Colors.RED)
        word.length < 3 -> word.colorize(Colors.GREEN)
        word.length > 6 -> word.colorize(Colors.BLUE)
        word.length % 2 == 0 -> word.colorize(Colors.YELLOW)
        else -> word.colorize(Colors.WHITE)
    }
}

//цвета по очереди через счётчик
fun makeCyclicPainter(): (String) -> String {
    val palette = listOf(
        Colors.RED, Colors.GREEN, Colors.YELLOW,
        Colors.BLUE, Colors.PURPLE, Colors.CYAN
    )
    var index = 0
    return { word ->
        val color = palette[index]
        index = (index + 1) % palette.size
        word.colorize(color)
    }
}

//цвет слова выбирается по очереди из списка цветов для каждого слова через счётчик.
fun makePingPongPainter(): (String) -> String {
    val palette = listOf(
        Colors.RED, Colors.GREEN, Colors.YELLOW,
        Colors.BLUE, Colors.PURPLE, Colors.CYAN
    )
    var index = 0

    // изменяемая переменная с функцией изменения счётчика
    var step: (Int) -> Int = { it + 1 }

    // Явно указываем тип возвращаемого значения в лямбде
    return fun(word: String): String {
        val color = palette[index]
        val coloredWord = word.colorize(color) // сохраняем результат

        // вычисляем следующий индекс
        var next = step(index)
        when {
            next >= palette.size -> {
                step = { it - 1 }
                next = palette.size - 2
            }
            next < 0 -> {
                step = { it + 1 }
                next = 1
            }
        }
        index = next

        return coloredWord // ВОЗВРАЩАЕМ строку
    }
}

fun main() {
    val longText = "Это длинное предложение из урока про функции высшего порядка в Kotlin"

    println("=== По характеристикам ===")
    println(longText.colorizeWords(::paintByFeatures))

    println("\n=== Циклический счётчик ===")
    println(longText.colorizeWords(makeCyclicPainter()))

    println("\n=== Ping-pong счётчик ===")
    println(longText.colorizeWords(makePingPongPainter()))
}