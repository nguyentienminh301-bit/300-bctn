import java.util.Scanner;

public class bai016 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();

        int n = a / 5000;
        int m = a % 5000;


        System.out.printf("%d %d", n, m);



        sc.close();
    }
}
