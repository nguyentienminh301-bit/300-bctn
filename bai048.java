import java.util.Scanner;


public class bai048 {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if ((a + b > c) && (a + c > b) && (b + c > a)){
            System.out.println("Yes");

            if((a == b) && (b == c)){
                System.out.println("Deu");
            }
            else if((a == b) || (b == c) || (c == a)){
                System.out.println("Can");
            }
            else if((a*a + b*b == c*c) || (b*b + c*c == a*a) || (c*c + a*a == b*b)){
                System.out.println("Vuong");
            }
            else{
                System.out.println("Thuong");
            }
        }
        else{
            System.out.println("No");
        }

        sc.close();
    }
}