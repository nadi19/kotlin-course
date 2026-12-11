package lessons.lesson26.homeworks

import java.io.File
fun main() {
//Задача 1
//
//Создайте текстовый файл workspace/task1/example.txt.
// Запишите в него строку "Hello, Kotlin!", а затем проверьте, существует ли файл.
// Реши задачу с использованием scope функции без создания переменной.

    File("workspace/task1/example.txt").apply {
        parentFile.mkdirs()
        writeText("Hello, Kotlin!")
    }.also {
        println(if (it.exists()) "Файл существует" else "Файл не найден")
    }

//Задача 2
//
//Создайте директорию workspace/task2/testDir. Проверьте, является ли она директорией, и выведите её абсолютный путь.

    File("workspace/task2/testDir").apply {
        mkdirs()
    }.also { dir ->
        println("Это директория: ${dir.isDirectory}")
        println("Абсолютный путь: ${dir.absolutePath}")
    }

//Задача 3
//
//Создайте директорию workspace/task3/structure.
// Внутри директории structure создайте папку myDir с двумя вложенными поддиректориями subDir1 и subDir2.
// Проверьте, что myDir действительно содержит эти поддиректории.
// Используй scope функции для минимизации создания переменных а так же метод file.resolve("myDir")
// для создания нового объекта File путём добавления к существующему пути ещё одной секции. И так же для других директорий.

    File("workspace/task3/structure").apply {
        mkdirs()
        resolve("myDir").apply {
            mkdirs()
            resolve("subDir1").mkdirs()
            resolve("subDir2").mkdirs()
        }
    }.resolve("myDir").also { myDir ->
        val children = myDir.listFiles()?.map { it.name } ?: emptyList()
        println("Содержимое myDir: $children")
        println("subDir1 присутствует: ${children.contains("subDir1")}")
        println("subDir2 присутствует: ${children.contains("subDir2")}")
    }

//Задача 4
//
//Создайте директорию workspace/task4/temp. Внутри директории temp создайте несколько вложенных файлов и директорий.
// Удалите директорию workspace/task4 со всем содержимым

    File("workspace/task4/temp").apply {
        mkdirs()
        resolve("sub1").mkdirs()
        resolve("sub2").mkdirs()
        resolve("sub1/fileA.txt").writeText("A")
        resolve("sub2/fileB.txt").writeText("B")
        resolve("root.txt").writeText("root")
    }

    val task4 = File("workspace/task4")
    if (task4.deleteRecursively()) {
        println("Директория workspace/task4 и всё её содержимое удалено")
    } else {
        println("Не удалось удалить директорию")
    }

//Задача 5
//
//Создайте файл workspace/task5/config/config.txt. запишите в него список параметров (в формате ключ=значение),
// а затем прочитайте файл и выведите только значения.

    File("workspace/task5/config/config.txt").apply {
        parentFile.mkdirs()
        writeText(
            """
            host=localhost
            port=8080
            user=admin
            password=secret
            """.trimIndent()
        )
    }.readLines()
        .filter { it.isNotBlank() && it.contains("=") }
        .map { it.substringAfter("=") }
        .also { values ->
            println("Значения параметров:")
            values.forEach { println(it) }
        }

//Задача 6
//
//Пройди по всем вложенным директориям workspace и выведи в консоль сначала пути директорий, а потом пути файлов

    val all = File("workspace").walk().toList()

    println("=== Директории ===")
    all.filter { it.isDirectory }
        .forEach { println(it.path) }

    println("\n=== Файлы ===")
    all.filter { it.isFile }
        .forEach { println(it.path) }

//Задача 7
//
//Создайте директорию workspace/task7/docs. Проверь, есть ли файл с именем readme.md.
// Если файла нет, создайте его и запишите текст "This is a README file.". Проверьте текст в файле.

    File("workspace/task7/docs").apply {
        mkdirs()
        resolve("readme.md").let { readme ->
            if (!readme.exists()) {
                readme.writeText("This is a README file.")
                println("Файл readme.md создан")
            } else {
                println("Файл readme.md уже существует")
            }
            println("Содержимое: ${readme.readText()}")
            println("Проверка: ${readme.readText() == "This is a README file."}")
        }
    }

//Задача 8
//
//Создайте файлы
//
//workspace/task8/data/1/4/prod/data14.mysql
//workspace/task8/data/2/3/prod/data23.mysql
//workspace/task8/data/5/2/prod/data52.mysql
//Создайте директорию workspace/task8/backup и скопируйте туда файлы из workspace/task8/data сохраняя
// структуру директорий. Для копирования используй метод copyTo.
// Для получения относительного пути начиная от data используй relativeTo от пути до файла,
// передавая в него путь до базовой директории (то-есть data).
// Полученный relative фрагмент можно присоединить к пути бэкапа через resolve и таким образом получить
// путь назначения копирования, например workspace/task8/backup/1/4/prod/data14.mysql сохраняя весь относительный путь.

    val dataDir = File("workspace/task8/data")
    val backupDir = File("workspace/task8/backup")

    // 1. Создаём исходные файлы
    listOf(
        "1/4/prod/data14.mysql",
        "2/3/prod/data23.mysql",
        "5/2/prod/data52.mysql"
    ).forEach { relative ->
        dataDir.resolve(relative).apply {
            parentFile.mkdirs()
            writeText("-- content of ${name}")
        }
    }

    // 2. Создаём директорию бэкапа
    backupDir.mkdirs()

    // 3. Копируем с сохранением структуры
    dataDir.walk()
        .filter { it.isFile && it.extension == "mysql" }
        .forEach { source ->
            // относительный путь от data до файла, например 1/4/prod/data14.mysql
            val relativePath = source.relativeTo(dataDir).path
            // путь назначения: backup/1/4/prod/data14.mysql
            val destination = backupDir.resolve(relativePath)

            destination.parentFile.mkdirs()
            source.copyTo(destination, overwrite = true)
            println("Скопировано: $source -> $destination")
        }
}