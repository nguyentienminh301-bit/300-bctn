import java.util.Scanner;


public class bai060 {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int max = 0;
        int min = 9;

        for (int i = 0; i < 8; i ++){
            int digit = a % 10;
            if(digit > max){
                max = digit;
            }
            if(digit < min){
                min = digit;
            }

            a = a / 10;
        }
       
        System.out.printf("%d %d", max, min);
         

        sc.close();
    }
}