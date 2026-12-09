import java.util.Scanner;

public class bai024 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        long a = sc.nextLong();
        long h = sc.nextLong();

        double s = (a * h) / 2.0;


        System.out.printf("%.1f", s);

        sc.close();
    }
}
