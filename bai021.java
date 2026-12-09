import java.util.Scanner;

public class bai021 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();

        int cv = a * 4;

        int dt = a * a;

        System.out.printf("%d %d", cv, dt);

        sc.close();
    }
}
