import java.util.Scanner;

public class bai7 {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);


        double a = sc.nextDouble();

        double b = Math.sqrt(a);


        System.out.printf("%.2f", b);


        sc.close();
    }
}
