public class ForeheadWrinkleDecorator extends SuperpowerDecorator {
    public ForeheadWrinkleDecorator(Student student) {
        super(student);
    }

    @Override
    public String getAbilities() {
        return super.getAbilities() + " + Сбръчкване на челото";
    }
}