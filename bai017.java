import java.util.Scanner;

public class bai017 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int a = n / 5000;


        int b = n % 5000;

        int c = b / 2000;

        int d = b % 2000;

        int e = d / 1000;


        System.out.printf("%d %d %d", a, c ,e);


        sc.close();
    }
}
