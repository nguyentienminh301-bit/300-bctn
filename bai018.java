import java.util.Scanner;

public class bai018 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int a = n / 3600;   //doi gio
        int b = n % 3600;

        int c = b / 60;
        int d = b % 60;


        System.out.printf("%d:%d:%d", a, c ,d);

        sc.close();
    }
}
