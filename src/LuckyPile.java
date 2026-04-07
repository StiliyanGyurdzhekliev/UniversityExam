public class LuckyPile extends SolutionHandler {
    @Override
    public void handleSolution(Student student, Task task) {
        if (student.getType() == StudentType.LUCKY) {
            System.out.println("-> Решението на КАЛИТКОТО (задача: " + task.getDescription() + ") отива в ТРЕТАТА купчина.");
        } else if (nextHandler != null) {
            nextHandler.handleSolution(student, task); // Предава нататък
        }
    }
}