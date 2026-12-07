package lessons.lesson25.homeworks

//Задание 1. Создайте функцию timeTracker, которая принимает другую функцию в качестве
// аргумента и измеряет время её выполнения.
// Функция timeTracker должна возвращать затраченное время в миллисекундах.
// Для измерения времени используйте System.currentTimeMillis() до
// и после выполнения переданной функции.
fun timeTracker(block: () -> List<Int>): Long {
    val start = System.currentTimeMillis()
    block() // выполняем переданную функцию
    val end = System.currentTimeMillis()
    return end - start
}

// Классы из задания
class Person(val name: String, val age: Int) {
    var email: String = ""
}

class Employee(val name: String, val age: Int, val position: String) {
    var email: String = ""
    var department: String = "General"
}

//Задание 2: Давайте создадим два класса, которые будут использоваться
// в заданиях для демонстрации работы scope функций с преобразованием объектов
// и инициализацией или обновлением полей.
// Классы будут представлять собой Person и Employee,
// где Employee может быть создан на основе данных класса Person.
//Использование apply для инициализации объекта Employee
//Создайте объект Employee и используйте apply для инициализации его полей email и department.


//Задание 3: Использование also для логирования
//Создайте функцию, принимающую объект Person и выводящую информацию
// об объекте в консоль в красивом, отформатированном виде.
// Используй with для создания контекста Person и возможности
// использовать поля объекта напрямую без обращения к переменной.
//Создайте объект Person и используйте also для добавления почты
// и печати данных в консоль с помощью метода который только что создали.
fun printPerson(person: Person) {
    with(person) {
        println("=== Данные Person ===")
        println("Имя: $name")
        println("Возраст: $age")
        println("Email: ${if (email.isEmpty()) "(не указан)" else email}")
        println("=====================")
    }
}

//Задание 4: Использование with для преобразование Person в Employee
//Создайте объект класса Person. Используйте функцию with, чтобы создать
// из этого объекта Employee, указав дополнительно должность.
// Возвращаемым значением должен быть новый объект Employee.
fun personToEmployeeWith(person: Person, position: String): Employee {
    return with(person) {
        val emp = Employee(name, age, position)
        emp.email = email
        emp
    }
}

//Задание 5: Использование run для преобразования и инициализации Employee
//Перепиши предыдущую задачу на использование run вместо with.
fun personToEmployeeRun(person: Person, position: String): Employee {
    return person.run {
        val emp = Employee(name, age, position)
        emp.email = email
        emp
    }
}

//Задание 6: Использование let для безопасного преобразования Person в Employee
//Создайте функцию toEmployee, которая расширяет класс Person,
// который может быть null. В функции используйте функцию let для создания
// Employee, только если объект Person не null. В противном случае возвращается null
fun Person?.toEmployee(position: String): Employee? {
    return this?.let { person ->
        val emp = Employee(person.name, person.age, position)
        emp.email = person.email
        emp
    }
}

fun main() {
    println("--- Задание 1 ---")
    val myFunction = {
        val list = List(10000000) { (0..10000).random() }
        list.sorted()
    }
    val time = timeTracker(myFunction)
    println("Время выполнения: $time мс")

    println("\n--- Задание 2 ---")
    // Создаем объект Employee с помощью apply (только один раз!)
    val employee = Employee("Ivan", 30, "Developer").apply {
        email = "ivan@company.com"
        department = "IT"
    }
    println("${employee.name}, ${employee.position}, ${employee.department}, ${employee.email}")

    println("\n--- Задание 3 ---")
    // Создаем Person, используем also для добавления почты и печати
    val person = Person("Anna", 25).also {
        it.email = "anna@mail.com"
        printPerson(it) // вызываем функцию, которую написали
    }

    println("\n--- Задание 4 ---")
    val employeeFromWith = personToEmployeeWith(person, "Manager")
    println("${employeeFromWith.name}, ${employeeFromWith.position}, ${employeeFromWith.email}")

    println("\n--- Задание 5 ---")
    val employeeFromRun = personToEmployeeRun(person, "Analyst")
    println("${employeeFromRun.name}, ${employeeFromRun.position}, ${employeeFromRun.email}")

    println("\n--- Задание 6 ---")
    // Безопасное преобразование (объект не null)
    val safeEmployee = person.toEmployee("Designer")
    println("${safeEmployee?.name}, ${safeEmployee?.position}, ${safeEmployee?.email}")

    // Проверка с null объектом
    val nullPerson: Person? = null
    val nullEmployee = nullPerson.toEmployee("Tester")
    println("Результат для null: $nullEmployee") // Выведет null
}