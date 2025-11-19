public class E1dot4
{
    private static void main(String[] args)
    {
        double balance = 1000;
        double rate = 0.05;
        for (int yearCounter = 1; yearCounter<=3; yearCounter++){
            balance = balance * (1 + rate);
            System.out.println("Balance after year " + yearCounter + ": " +  String.format("%.2f", balance) + "$");
        }

    }
}