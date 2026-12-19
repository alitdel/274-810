
public class Question5B {

    public static void main(String[] args) {

        int a = 12;
        int b = 5;
        int c = 2;

        int res1 = a / b + a % b * c;

        int res2 = ++a - b-- + (c *= 3);

        String status = (res1 > 10 && b == 4)
                ? "APPROVED" : "HOLD";

        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
        System.out.println("res1 = " + res1);
        System.out.println("res2 = " + res2);
        System.out.println("Status = " + status);
    }
}
