public class Main {
    public static void main(String[] args) {
        System.out.println("=== ВРЕМЕ РАЗДЕЛНО: КОНТРОЛНОТО ЗАПОЧВА ===");

        // 1. Singleton: Вземаме единствения университет
        University fmi = University.getInstance();

        // 2. Създаваме студентите и им даваме суперсили (Decorator)
        // Зубрач с телепатия
        Student nerd = new TelepathyDecorator(new ConcreteStudent(StudentType.NERD));
        // Тарикат с инфрачервено зрение и телепатия (можем да трупаме сили!)
        Student slacker = new InfraredVisionDecorator(new TelepathyDecorator(new ConcreteStudent(StudentType.SLACKER)));
        // Калитко със сбръчкване на челото
        Student lucky = new ForeheadWrinkleDecorator(new ConcreteStudent(StudentType.LUCKY));

        System.out.println("\n--- Студентите влизат ---");
        System.out.println("Студент 1: " + nerd.getType() + " | Умения: " + nerd.getAbilities());
        System.out.println("Студент 2: " + slacker.getType() + " | Умения: " + slacker.getAbilities());
        System.out.println("Студент 3: " + lucky.getType() + " | Умения: " + lucky.getAbilities());

        // 3. Factory: Университетът им раздава задачи
        System.out.println("\n--- Раздаване на задачите ---");
        Task taskForNerd = fmi.conductExamFor(nerd.getType());
        Task taskForSlacker = fmi.conductExamFor(slacker.getType());
        Task taskForLucky = fmi.conductExamFor(lucky.getType());

        // 4. Chain of Responsibility: Подготвяме преподавателя (купчините)
        SolutionHandler pile1 = new NerdPile();
        SolutionHandler pile2 = new SlackerPile();
        SolutionHandler pile3 = new LuckyPile();

        // Навързваме веригата: pile1 -> pile2 -> pile3
        pile1.setNext(pile2);
        pile2.setNext(pile3);

        System.out.println("\n--- Предаване на контролните ---");
        // Преподавателят започва винаги от първата купчина (pile1), а тя сама решава дали да предаде нататък
        pile1.handleSolution(nerd, taskForNerd);
        pile1.handleSolution(lucky, taskForLucky); // Нарочно ги разбърквам
        pile1.handleSolution(slacker, taskForSlacker);

        System.out.println("\n=== КОНТРОЛНОТО ПРИКЛЮЧИ УСПЕШНО ===");
    }
}