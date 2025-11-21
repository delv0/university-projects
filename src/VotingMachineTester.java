public class VotingMachineTester {
    public static void main(String[] args) {
        // Создаем новую голосующую машину
        VotingMachine machine = new VotingMachine();

        // Добавляем голоса
        machine.voteForDemocrat();
        machine.voteForDemocrat();
        machine.voteForRepublican();
        machine.voteForDemocrat();
        machine.voteForRepublican();
        machine.voteForRepublican();
        machine.voteForRepublican();

        // Выводим результаты
        System.out.println("Голосов за демократов: " + machine.getDemocratTallies());
        System.out.println("Голосов за республиканцев: " + machine.getRepublicanTallies());

        // Сбрасываем машину и добавляем новые голоса
        machine.clear();
        machine.voteForDemocrat();
        machine.voteForRepublican();

        // Выводим новые результаты
        System.out.println("\nПосле сброса:");
        System.out.println("Голосов за демократов: " + machine.getDemocratTallies());
        System.out.println("Голосов за республиканцев: " + machine.getRepublicanTallies());
    }
}