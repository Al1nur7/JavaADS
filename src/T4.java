import java.util.Scanner;

public class T4 {
    static int Calls = 0;
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the first number");
        int p = scanner.nextInt();
        System.out.println("Enter the second number");
        int q = scanner.nextInt();
        System.out.println("Enter the n");
        int n = scanner.nextInt();
        if (n < 0) {
            System.out.println("n must be non-negative");
            return;
        }
        int res = fib(n, p, q);
        System.out.println("Result " + res);
        System.out.println("Calls " + Calls);
        Calls = 0;
        System.out.println("G(20) for p=0, q=1: " + fib(20, 0, 1));
        Calls = 0;
        System.out.println("G(20) for p=2, q=5: " + fib(20, 2, 5));
    }
    public static int fib(int n, int p, int q){
        Calls++;
        if(n==0){
            return p;
        }
        if(n==1){
            return q;
        }
        return fib(n-1, p, q) + fib(n-2, p, q);
    }
}
