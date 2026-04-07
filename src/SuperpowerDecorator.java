public abstract class SuperpowerDecorator implements Student {
    protected Student student; // Студентът, когото "опаковаме"

    public SuperpowerDecorator(Student student) {
        this.student = student;
    }

    @Override
    public StudentType getType() {
        return student.getType();
    }

    @Override
    public String getAbilities() {
        return student.getAbilities();
    }
}