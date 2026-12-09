import java.util.Scanner;

public class bai008 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        int p = 21 * a + 5*b - 2009;
        double q = (21.0 * a * a - 5.0 *b) / (2009.0 *b*b);
        double r = (21.0*a + 5.0*b*b) / (2009.0*b+15.0);

        System.out.printf("%d %.4f \n%.6f", p, q, r);

        sc.close();
    }
}
