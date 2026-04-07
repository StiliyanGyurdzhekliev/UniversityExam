public class ConcreteStudent implements Student {
    private StudentType type;

    public ConcreteStudent(StudentType type) {
        this.type = type;
    }

    @Override
    public StudentType getType() {
        return type;
    }

    @Override
    public String getAbilities() {
        return "Обикновен студент";
    }
}