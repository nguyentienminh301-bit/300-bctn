import java.util.Scanner;

public class bai022 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();

        double cv = a * 2 * 3.14;
        double dt = a * a * 3.14;

        System.out.printf("%.2f %.2f", cv, dt);

        sc.close();
    }
}
