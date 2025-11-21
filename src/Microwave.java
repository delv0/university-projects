//P3.5 p. 162
public class Microwave {

    private int time;
    private int powerLevel;

    public Microwave() {
        this.time = 0;
        this.powerLevel = 1;
    }

    public void increaseTime() {
        this.time += 30;
    }

    public void switchLevel() {
        if (this.powerLevel == 1) {
            this.powerLevel = 2;
        } else {
            this.powerLevel = 1;
        }
    }

    public void reset() {
        this.time = 0;
        this.powerLevel = 1;
    }
    
    public void start() {
        System.out.println("Cooking for " + time + " seconds at level " + powerLevel);
    }
}