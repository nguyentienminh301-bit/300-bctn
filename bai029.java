import java.util.Scanner;

public class bai029 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        
        double a = sc.nextDouble();


        double r = a / (2.0 * 3.14);

        double s = r * r * 3.14;


        System.out.printf("%.2f", s);

        sc.close();
    }
}
