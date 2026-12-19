import java.util.Scanner;


public class bai059 {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        boolean hasOdd = true;
        int sum = 0;

        for (int i = 0; i < 8; i ++){
            int digit = a % 10;
            if(digit % 2 == 0){
                sum += digit;
                hasOdd = false;
            }

            a = a / 10;
        }
       

        if(hasOdd){
            System.out.println("-");
        }
        else{
            System.out.println(sum);
        }
         

        sc.close();
    }
}