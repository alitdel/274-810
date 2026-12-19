
public class Question5C {

    public static void checkPromo(int score, String tier, double balance) {

        if (score >= 80) {
            System.out.println("Distinction");

        } else if (score >= 50) {
            System.out.println("Pass");

        } else {
            System.out.println("Fail");
        }

        if (tier.equals("GOLD") && balance >= 5000) {
            System.out.println("VIP Discount Unlocked");
        }
    }

    public static void main(String[] args) {

        checkPromo(85, "GOLD", 6000);

    }
}

