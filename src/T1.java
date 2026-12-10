import java.util.Scanner;
public class T1 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number");
        int a = scanner.nextInt();
        System.out.println("Enter the base number");
        int b = scanner.nextInt();
        int res = sd(a, b);
        System.out.println(res);
    }
    public static int sd(int a, int b){
        if (a == 0) {
            return 0;
        }
        int ld = a % b;
        int nn = a / b;
        return ld + sd(nn, b);
    }
}
