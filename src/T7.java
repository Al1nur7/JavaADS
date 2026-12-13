import java.util.Scanner;

public class T7 {
    static int count = 0;
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of n");
        int n = sc.nextInt();
        pairs(n, n, "");
        System.out.println(count);
    }
    public static void pairs(int o, int c, String res){
        count++;
        if(o==0 && c ==0){
            System.out.println(res);
            return;
        }
        if(o>0){
            pairs(o-1, c, res +"(");
        }
        if(c>o){
            pairs(o, c-1, res + ")");
        }
        return;
    }   
}
