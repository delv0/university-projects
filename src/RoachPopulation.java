//P3.11
public class RoachPopulation {
    private int population; // Количество тараканов

    public RoachPopulation(int initialPopulation) {
        this.population = Math.max(0, initialPopulation); // Убеждаемся, что популяция не отрицательна
    }

    public void breed() {
        this.population *= 2;
    }

    public void spray(double percent) {
        if (percent >= 0 && percent <= 100) {
            double reduction = this.population * (percent / 100.0);
            this.population = (int) Math.max(0, this.population - reduction);
        }
    }

    public int getRoaches() {
        return population;
    }
}