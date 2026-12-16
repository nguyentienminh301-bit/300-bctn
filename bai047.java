import java.util.Scanner;


public class bai047 {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
 
        if( n < 0){
            System.out.println("No");
            return;
        }

        long k = (long) Math.sqrt(n);

        if(k * k == n){
            System.out.println("Yes");
        }
        else{
            System.out.println("No");
        }

        sc.close();
    }
}