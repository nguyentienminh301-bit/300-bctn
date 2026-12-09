import java.util.Scanner;

public class bai023 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        int cv = (a + b) * 2;

        int dt = a * b;



        System.out.printf("%d %d", cv, dt);

        sc.close();
    }
}
