public class TaskFactory {

    public Task createTask(StudentType type) {
        switch (type) {
            case NERD:
                return new TrickyTask();
            case SLACKER:
                return new ShortTask();
            case LUCKY:
                return new FamiliarTask();
            default:
                throw new IllegalArgumentException("Непознат тип студент!");
        }
    }
}