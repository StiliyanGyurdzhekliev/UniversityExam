public class InfraredVisionDecorator extends SuperpowerDecorator {
    public InfraredVisionDecorator(Student student) {
        super(student);
    }

    @Override
    public String getAbilities() {
        return super.getAbilities() + " + Инфрачервено зрение";
    }
}