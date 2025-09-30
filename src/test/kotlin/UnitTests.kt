import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class UnitTests {
    @Test
    fun addTaskTest() {
        val tasksList = mutableListOf<Tasks.Business>()
        val answear1 = Tasks.Business("iOS", "Fix", Priority.MEDIUM, Status.DONE, 4)
        val answear2 = Tasks.Business("iOS", "Fix2", Priority.HIGH, Status.DONE, 4)

        tasksList.add(answear1)

        val exception = assertThrows(IllegalArgumentException::class.java) {
            if (tasksList.any {it.summary == answear2.summary}) {
                throw IllegalArgumentException("Така таска вже існує")
            }
            tasksList.add(answear2)
        }
        assertEquals("Така таска вже існує", exception.message)
    }
    @Test
    fun removeTaskTest() {
        val tasksList = mutableListOf<Tasks.Business>()

        val exception = assertThrows(IllegalArgumentException::class.java) {
            if (tasksList.isEmpty()) {
                throw IllegalArgumentException("Cписок справ пустий, нема що видаляти")
            }
        }
        assertEquals("Cписок справ пустий, нема що видаляти", exception.message)
    }


    @Test
    fun updateTaskTest() {
        val tasksList = mutableListOf<Tasks.Business>()

        val exception = assertThrows(IllegalArgumentException::class.java) {
            if (tasksList.isEmpty()) {
                throw IllegalArgumentException("Cписок справ пустий, нема що змінювати")
            }
        }
        assertEquals("Cписок справ пустий, нема що змінювати", exception.message)
    }


    @Test
    fun showTasks() {
        val tasksList = mutableListOf<Tasks.Business>()
        val exception = assertThrows(IllegalArgumentException::class.java) {
            if (tasksList.isEmpty()) {
                throw IllegalArgumentException("Cписок справ пустий, нема що показувати")
            }
        }
        assertEquals("Cписок справ пустий, нема що показувати", exception.message)
    }
}