import java.util.Scanner;

public class b010 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        int p = a / b;
        int q = a % b;

        System.out.printf("%d %d",p,q);


        sc.close();
    }
}
