fun main() {
    println("Привіт Женя) Вітаю тебе в моїй програмі TO-DO-LIST")
    println("Ця програма дозволяє:")

    val tasks = mutableListOf<Tasks>()

    while (true) {

        println("1. Додати справи.")
        println("2. Видалити справи." )
        println("3. Переглянути справи." )
        println("4. Змінити справи." )
        println("5. Посортувати справи." )
        println("6. Вийти?")

        val option = readln()
        when (option) {
            "Додати", "додати", "1" -> addTask(tasks)
            "видалити", "Видалити", "2" -> removeTask(tasks)
            "переглянути", "Переглянути", "3" -> showTasks(tasks)
            "змінити", "Змінити", "4" -> updateTask(tasks)
            "посортувати", "Посортувати", "5" -> sortTask(tasks)
            "вийти", "Вийти", "6" -> break
            else -> {
                println("Невірно введений формат. Cпробуй ще раз")
                continue
            }
        }
    }
}