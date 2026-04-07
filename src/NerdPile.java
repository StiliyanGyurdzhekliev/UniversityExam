public class NerdPile extends SolutionHandler {
    @Override
    public void handleSolution(Student student, Task task) {
        if (student.getType() == StudentType.NERD) {
            System.out.println("-> Решението на ЗУБРАЧА (задача: " + task.getDescription() + ") отива в ПЪРВАТА купчина.");
        } else if (nextHandler != null) {
            nextHandler.handleSolution(student, task); // Предава нататък
        }
    }
}