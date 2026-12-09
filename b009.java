import java.util.Scanner;
import java.math.*;

public class b009 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        double p = (21.0*a*a + 5.0*b*b)/(2009.0*c*c + 15.0);
        double q = (Math.sqrt(a*a - 2.0*b))/(3.0*c*c + 4.0); 


        System.out.printf("%.4f %.4f", p, q);

        sc.close();
    }
}
