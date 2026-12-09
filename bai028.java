import java.util.Scanner;

public class bai028 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        double tbc = ((a * 2) + (b * 2) + c )/ 5.0;


        System.out.printf("%.1f", tbc);

        sc.close();
    }
}
