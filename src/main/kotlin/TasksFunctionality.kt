fun addTask (tasks: MutableList<Tasks>) {

    println("Таска якого типу? Personal, Business чи List")
    val option = readln()
    val summary : String = ""

    when (option) {
        "Business" -> {

            println("Заповни summary таски: ")
            val summary = readln()

            println("Заповни description таски: ")
            val description = readln()

            var estimate: Int
            while (true) {
                println("Який estimate таски? (В цифрах)")
                val option = readln()
                try {
                    estimate = option.toInt()
                    break
                } catch (c: NumberFormatException) {
                    println("Невірно введений формат естімейту. Cпробуй ще раз")
                }
            }

            var status: Status
            while (true) {
                println("Який її status? TO_DO, IN_PROGRESS, DONE?")
                val option = readln().uppercase()
                try {
                    status = Status.valueOf(option)
                    break
                } catch (c: IllegalArgumentException) {
                    println("Невірно введений формат cтатусу. Cпробуй ще раз")
                }
            }

            var priority: Priority
            while (true) {
                println("Який її priority? LOW, MEDIUM, HIGH?")
                val option = readln().uppercase()
                try {
                    priority = Priority.valueOf(option)
                    break
                } catch (c: IllegalArgumentException) {
                    println("Невірно введений формат пріоритету. Cпробуй ще раз")
                }
            }

            val task = Tasks.Business(summary, description, priority, status, estimate)
            tasks.add(task)
            println(tasks)
        }
        "Personal" -> {
            println("Заповни summary таски: ")
            val summary = readln()

            println("Заповни description таски: ")
            val description = readln()

            var status: Status
            while (true) {
                println("Який її status? TO_DO, IN_PROGRESS, DONE?")
                val option = readln().uppercase()
                try {
                    status = Status.valueOf(option)
                    break
                } catch (c: IllegalArgumentException) {
                    println("Невірно введений формат cтатусу. Cпробуй ще раз")
                }
            }

            var priority: Priority
            while (true) {
                println("Який її priority? LOW, MEDIUM, HIGH?")
                val option = readln().uppercase()
                try {
                    priority = Priority.valueOf(option)
                    break
                } catch (c: IllegalArgumentException) {
                    println("Невірно введений формат пріоритету. Cпробуй ще раз")
                }
            }

            val task = Tasks.Personal(summary, description, priority, status)
            tasks.add(task)
            println(tasks)
        }
        "List" -> {
            println("Заповни summary таски: ")
            val summary = readln()

            println("Заповни description таски: ")
            val description = readln()

            val task = Tasks.List(summary, description)
            tasks.add(task)
            println(tasks)
        }
        else -> {
            println("Невірно введений формат. Cпробуй ще раз")
            return
        }
    }
    if (tasks.any{it.summary == summary}) {
        println("Таска з таким summary вже існує")
        return
    }
}


fun removeTask (tasks: MutableList<Tasks>) {
    if (tasks.isNotEmpty()) {
        println("Видали якусь справу з списку")
        println(tasks)
        val enteredSummary = readln()

        val taskToRemove = tasks.find { it.summary == enteredSummary }
        if (taskToRemove != null) {
            tasks.remove(taskToRemove)
            println("Cправу ${enteredSummary} видалено")

        } else {
            println("Такої справи не існує")
        }
    } else {
        println("Прибережи коней, ще нема що видаляти")
    }
}

fun updateTask (tasks: MutableList<Tasks>) {
    var summary: String = ""
    if (tasks.isNotEmpty()) {
        println("Яку справу ти хочеш змінити?")
        println(tasks)
        val enteredSummary = readln()
        val taskToEdit = tasks.find { it.summary == enteredSummary }

        if (taskToEdit != null) {
            println("Введи нове summary таски")
            val newSummary = readln()
            taskToEdit.summary = newSummary
            println("Введи новий description таски")
            val newDescription = readln()
            taskToEdit.description = newDescription

            println("Cправу замінено")
        } else {
            println("Невірно введена справа, спробуй ще раз")
            return
        }
    } else {
        println("Тасок на зміну ще немає")
    }
    if (tasks.any{it.summary == summary}) {
        println("Таска з таким summary вже існує")
        return
    }
}

fun showTasks (tasks: MutableList<Tasks>) {
    if (tasks.isNotEmpty()) {
        println(tasks)
    } else {
        println("Тасок немає")
    }
}

fun sortTask(tasks: MutableList<Tasks>) {
    println("Таски якого типу ти хочеш посортувати? " +
            "Personal, Business чи Personal+Business")
    val option = readln()
    when (option) {
        "Business" -> {
            val sortedBusinessTasks = tasks.filterIsInstance<Tasks.Business>().sortedBy { it.priority }
            println(sortedBusinessTasks)
        }
        "Personal" -> {
            val sortedPersonalTasks = tasks.filterIsInstance<Tasks.Personal>().sortedBy { it.priority }
            println(sortedPersonalTasks)
        }
        "Personal+Business" -> {
            val sortedTasks = tasks.filterIsInstance<SortPriority>().sortedBy { it.priority }
            println(sortedTasks)
        } else -> {
        println("Невірно введений формат. Cпробуй ще раз")
        return
    }
    }
}