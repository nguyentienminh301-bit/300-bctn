import java.util.Scanner;


public class bai046 {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int m = sc.nextInt();
        int sum = 0;

        for (int i = 0; i < 5; i++){
            sum = sum + (m % 10);
            m = m / 10;
        }
        
        int n = sum % 10;

        System.out.println(n);

        if(n == 9){
            System.out.println("Yes");
        }
        else{
            System.out.println("No");
        }


        sc.close();
    }
}