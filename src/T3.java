import java.util.Scanner;

public class T3 {
    static int count1 = 0;
    static int count2 = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int a = sc.nextInt();
        System.out.println("Enter the number of the power");
        int b = sc.nextInt();
        System.out.println("Enter the module");
        int c = sc.nextInt();
        if (a < 0 || b < 0 || c <= 0) {
            System.out.println("Invalid input");
            return;
        }

        int res1 = mod(a, b, c);
        System.out.println(res1);
        System.out.println("Calls for the first method: " + count1);

        int res2 = mod2(a, b, c);
        System.out.println(res2);
        System.out.println("Calls for the second method: " + count2);

        count1 = 0;
        count2 = 0;

        int n = 10;
        mod(a, n, c);
        mod2(a, n, c);
        System.out.println("Calls for n = 10: " + count1 + " and " + count2);

        count1 = 0;
        count2 = 0;

        n = 100;
        mod(a, n, c);
        mod2(a, n, c);
        System.out.println("Calls for n = 100: " + count1 + " and " + count2);

        count1 = 0;
        count2 = 0;

        n = 1000;
        mod(a, n, c);
        mod2(a, n, c);
        System.out.println("Calls for n = 1000: " + count1 + " and " + count2);
    }

    public static int mod(int a, int b, int c) {
        count1++;
        if (b == 0) {
            return 1;
        }
        int pw = (int) ((long) a * mod(a, b - 1, c) % c);
        return pw;
    }

    public static int mod2(int a, int b, int c) {
        count2++;
        if (b == 0) {
            return 1;
        }
        int half = mod2(a, b / 2, c);
        int pw = (int) ((long) half * half % c);
        if (b % 2 == 0) {
            return pw;
        }
        return (int) ((long) pw * a % c);
    }
}
