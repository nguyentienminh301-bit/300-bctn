import java.util.Scanner;

public class bai030 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        

        int a = sc.nextInt();

        double r = a / 4;

        double dt = r * r;


        System.out.printf("%.0f", dt);

        sc.close();
    }
}