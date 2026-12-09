import java.util.Scanner;

public class bai012 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();

        int n = a % 10;
        int m = a /10;

        System.out.printf("%d %d", n,m);


        sc.close();
    }
}
