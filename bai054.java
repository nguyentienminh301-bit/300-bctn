import java.util.Scanner;


public class bai054 {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int soTrc = n / 10;

        int soSau = n % 100;

        System.out.printf("%d %02d", soTrc, soSau);

        sc.close();
    }
}