import java.util.Scanner;


public class bai049 {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int sum = 0;

        if(n == 1){
            sum = 12000;
            System.out.println();
        }
        else if(n <= 30){
            sum = ((n - 1) * 10000) + 12000;
        }
        else if(n > 30){
            sum =((n - 30) * 9000) + (29 * 10000) + 12000;
        }

        System.out.println(sum);


        sc.close();
    }
}