import java.util.Scanner;

public class T5 {
    static int count;
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the value of v");
        int v = scanner.nextInt();
        mystery(v+3);
        System.out.println(count);
    }

    public static void mystery(int n) {
        count++;
        if(n<=0){
            return;
        }
        System.out.println(n);
        mystery(n-2);
        System.out.println(n);
    }
}
/* First, the function prints numbers starting from v 
and decreasing by 2. When n becomes negative, 
the recursion stops. Then the function calls return 
in reverse order, and the second print statement prints 
the numbers in increasing order. That is why the output 
first decreases and then increases.*/