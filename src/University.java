public class University {
    private static University instance;

    private TaskFactory taskFactory;

    private University() {
        taskFactory = new TaskFactory();
    }

    public static University getInstance() {
        if (instance == null) {
            instance = new University();
        }
        return instance;
    }

    public Task conductExamFor(StudentType studentType) {
        System.out.println("Университетът разпозна студент тип: " + studentType);
        return taskFactory.createTask(studentType);
    }
}