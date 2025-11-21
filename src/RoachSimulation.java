public class RoachSimulation {
    public static void main(String[] args) {
        // Создаем начальную популяцию из 10 тараканов
        RoachPopulation roaches = new RoachPopulation(10);

        System.out.println("Начальная популяция: " + roaches.getRoaches());

        // Первый цикл: размножение и обработка (уменьшение на 10%)
        roaches.breed();
        System.out.println("После размножения: " + roaches.getRoaches());
        roaches.spray(10);
        System.out.println("После обработки (10%): " + roaches.getRoaches());

        // Второй цикл: размножение и обработка (уменьшение на 10%)
        roaches.breed();
        System.out.println("После размножения: " + roaches.getRoaches());
        roaches.spray(10);
        System.out.println("После обработки (10%): " + roaches.getRoaches());

        // Третий цикл: размножение и обработка (уменьшение на 10%)
        roaches.breed();
        System.out.println("После размножения: " + roaches.getRoaches());
        roaches.spray(10);
        System.out.println("После обработки (10%): " + roaches.getRoaches());
    }
}