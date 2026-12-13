import java.util.Scanner;

public class T1 {
    static int count = 0;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter x:");
        int x = sc.nextInt();
        System.out.println("Enter base:");
        int b = sc.nextInt();
        if (x < 0) {
            System.out.println("Number must be non-negative");
            return;
        }
        if (b < 2) {
            System.out.println("Base must be greater than 1");
            return;
        }
        int result = sd(x, b);
        System.out.println("Sum of digits: " + result);
        System.out.println("Calls: " + count);
    }

    public static int sd(int a, int b) {
        count++;
        if (a == 0) {
            return 0;
        }
        int ld = a % b;
        int nn = a / b;
        return ld + sd(nn, b);
    }
}
