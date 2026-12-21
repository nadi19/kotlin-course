package lessons.lesson29.homeworks

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import java.io.File


// ЗАДАНИЕ 1 — enum и дата-класс Employee
enum class CharacterTypes {
    CTO,
    UX_UI,
    CRM, // Customer Relationship Manager
    FRONTEND_DEV,
    TEAM_LEAD,
    BACKEND_DEV,
    PM,
    SYSADMIN,
    QA
}

data class Employee(
    val name: String,
    val isEmployed: Boolean,
    val birthDate: String,
    val position: CharacterTypes,
    val subordinates: List<Employee> = emptyList()
)


// ЗАДАНИЕ 2 — Построение рабочей группы
fun buildCompany(): Employee {
    // --- Команда фронтенд-тимлида ---
    val frontendDev1 = Employee("Alice Ivanova", true, "1995-03-12", CharacterTypes.FRONTEND_DEV)
    val frontendDev2 = Employee("Bob Petrov", true, "1996-07-21", CharacterTypes.FRONTEND_DEV)
    val uxUi = Employee("Clara Sidorova", true, "1994-11-05", CharacterTypes.UX_UI)

    val frontendLead = Employee(
        name = "Dmitry Orlov",
        isEmployed = true,
        birthDate = "1988-01-30",
        position = CharacterTypes.TEAM_LEAD,
        subordinates = listOf(frontendDev1, frontendDev2, uxUi)
    )

    // --- Команда бэкенд-тимлида ---
    val backendDev1 = Employee("Elena Kuznetsova", true, "1993-05-17", CharacterTypes.BACKEND_DEV)
    val backendDev2 = Employee("Farid Aliyev", true, "1992-09-09", CharacterTypes.BACKEND_DEV)
    val qa = Employee("Galina Morozova", true, "1997-02-14", CharacterTypes.QA)
    val sysadmin = Employee("Igor Volkov", true, "1989-12-01", CharacterTypes.SYSADMIN)

    val backendLead = Employee(
        name = "Julia Nikitina",
        isEmployed = true,
        birthDate = "1987-06-22",
        position = CharacterTypes.TEAM_LEAD,
        subordinates = listOf(backendDev1, backendDev2, qa, sysadmin)
    )

    // --- PM ---
    val pm = Employee(
        name = "Kirill Sokolov",
        isEmployed = true,
        birthDate = "1985-04-10",
        position = CharacterTypes.PM,
        subordinates = listOf(frontendLead, backendLead)
    )

    // --- CRM ---
    val crm = Employee(
        name = "Lidia Fedotova",
        isEmployed = true,
        birthDate = "1990-08-19",
        position = CharacterTypes.CRM
    )

    // --- CTO ---
    return Employee(
        name = "Maxim Zaitsev",
        isEmployed = true,
        birthDate = "1980-01-01",
        position = CharacterTypes.CTO,
        subordinates = listOf(pm, crm)
    )
}

// ЗАДАНИЕ 3 — Сериализация CTO в файл с prettyPrinting

fun saveCtoToFile(cto: Employee, fileName: String = "cto.json") {
    val gson = GsonBuilder()
        .setPrettyPrinting()
        .create()

    val json = gson.toJson(cto)
    File(fileName).writeText(json)
    println("JSON сохранён в файл: $fileName")
}

// ЗАДАНИЕ 4 — Чтение файла, десериализация и вывод
fun loadCtoFromFile(fileName: String = "cto.json"): Employee {
    val json = File(fileName).readText()
    val gson = Gson()
    val cto = gson.fromJson(json, Employee::class.java)
    println("Загруженный CTO:\n$cto")
    return cto
}

// ЗАДАНИЕ 5 (необязательное) — Группировка по должности
fun collectAllEmployees(employee: Employee): List<Employee> {
    val result = mutableListOf(employee)
    employee.subordinates.forEach { subordinate ->
        result.addAll(collectAllEmployees(subordinate))
    }
    return result
}

fun printGroupedByPosition(fileName: String = "cto.json") {
    val json = File(fileName).readText()
    val cto = Gson().fromJson(json, Employee::class.java)

    val allEmployees = collectAllEmployees(cto)

    val grouped = allEmployees.groupBy { it.position }

    grouped.forEach { (position, employees) ->
        println("$position: ${employees.joinToString(", ") { it.name }}")
    }
}



fun main() {
    // Задание 2 + 3
    val cto = buildCompany()
    saveCtoToFile(cto)

    // Задание 4
    val loaded = loadCtoFromFile()

    // Задание 5
    println("\n--- Группировка по должностям ---")
    printGroupedByPosition()
}