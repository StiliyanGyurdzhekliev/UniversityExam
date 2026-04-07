public class TelepathyDecorator extends SuperpowerDecorator {
    public TelepathyDecorator(Student student) {
        super(student);
    }

    @Override
    public String getAbilities() {
        return super.getAbilities() + " + Телепатия";
    }
}