import java.util.Scanner;


public class bai058 {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        boolean hasOdd = false;

        for(int i = 0; i < 8; i++){
            int digit = a % 10;
            if (digit % 2 != 0){
                System.out.printf("%d ", digit);
                hasOdd = true;
            }
            a = a/ 10;

        }

        if(!hasOdd){
            System.out.println("-");
        }



        sc.close();
    }
}