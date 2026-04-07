public class SlackerPile extends SolutionHandler {
    @Override
    public void handleSolution(Student student, Task task) {
        if (student.getType() == StudentType.SLACKER) {
            System.out.println("-> Решението на ТАРИКАТА (задача: " + task.getDescription() + ") отива във ВТОРАТА купчина.");
        } else if (nextHandler != null) {
            nextHandler.handleSolution(student, task); // Предава нататък
        }
    }
}