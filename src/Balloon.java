//P3.3 p. 162
public class Balloon {

    private double radius;

    public Balloon() {
        this.radius = 0;
    }

    public void inflate(double amount) {
        if (amount > 0) {
            this.radius += amount;
        }
    }

    public double getVolume() {
        return (4.0 / 3.0) * Math.PI * radius * radius * radius;
    }
}