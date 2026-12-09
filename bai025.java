import java.util.Scanner;

public class bai025 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int cv = a + b + c;

        double p = cv / 2.0;

        double s = Math.sqrt(p * (p - a) * (p -b) * (p - c));

        System.out.printf("%d \n%.3f",cv, s);

        sc.close();
    }
}
