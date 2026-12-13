import java.util.Scanner;
public class T6 {
    static int calls = 0;
    static int moves = 0;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of disks");
        int n = sc.nextInt();
        if (n < 1) {
            System.out.println("Number must be positive");
            return;
        }
        hanoi(n, 'A', 'C', 'B');
        System.out.println("Number of moves: " + moves);
        System.out.println("Number of calls: " + calls);
    }

    public static void hanoi(int n, char a, char c, char b) {
        calls++;

        if (n == 1) {
            System.out.println("disk 1: " + a + " -> " + c);
            moves++;
            return;
        }
        hanoi(n - 1, a, b, c);
        System.out.println("disk " + n + ": " + a + " -> " + c);
        moves++;
        hanoi(n - 1, b, c, a);
    }
}
