public abstract class SolutionHandler {
    protected SolutionHandler nextHandler; // Следващият по веригата

    public void setNext(SolutionHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    public abstract void handleSolution(Student student, Task task);
}