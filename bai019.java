import java.util.Scanner;

public class bai019 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int n = (a + 1) / 2 + (b + 1) / 2 + (c + 1) / 2 ;


        System.out.printf("%d", n);

        sc.close();
    }
}
