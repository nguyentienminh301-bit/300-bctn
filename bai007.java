import java.util.Scanner;

public class bai007 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        double a = sc.nextDouble();

        double b = 1/a;

        System.out.printf("%.5f", b);

        sc.close();
    }
}
