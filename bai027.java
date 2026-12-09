import java.util.Scanner;

public class bai027 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        double tbc = (a + b + c )/ 3.0;




        System.out.printf("%.1f", tbc);

        sc.close();
    }
}
