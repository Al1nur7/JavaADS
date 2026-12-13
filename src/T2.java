import java.util.Scanner;

public class T2 {
    static int count;
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter array size");
        int as = scanner.nextInt();
        if (as <= 0) {
            System.out.println("Array size must be positive");
            return;
        }
        int[] arr = new int[as];
        System.out.println("Enter array elements");
        for(int i = 0; i<arr.length; i++){
            arr[i] = scanner.nextInt();
        }
        int result = max(0, arr);
        System.out.println(result);
        System.out.println(count);

    }
    public static int max(int a, int[] arr){
        count++;
        if (a == arr.length-1){
            return arr[a];
        }
        return Math.max(arr[a], max(a + 1,arr));
    }
}
