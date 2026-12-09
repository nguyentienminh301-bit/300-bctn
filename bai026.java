import java.util.Scanner;

public class bai026 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        
        long a = sc.nextLong();
        long b = sc.nextLong();
        long c = sc.nextLong();

        double p = (a + b + c)/2.0;

        double s = Math.sqrt(p * (p - a) * (p - b)* (p - c));

        double r = (a * b * c) / (4.0 * s);


        System.out.printf("%.3f", r);

        sc.close();
    }
}
