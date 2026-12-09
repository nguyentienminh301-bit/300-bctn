import java.util.Scanner;

public class b011 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        int hs = sc.nextInt();

        int a = t / hs;
        int b = t % hs;

        System.out.printf("%d %d", a, b);

        sc.close();
    }
}
