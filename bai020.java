import java.util.Scanner;

public class bai020 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        int a = n / m;
        int b = n % m;


        System.out.printf("%d %d", a, b);

        sc.close();
    }
}
