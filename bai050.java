import java.util.Scanner;


public class bai050 {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int sum = 0;

        if(n <= 50){
            sum = n * 600;
        }
        else if(n > 50 && n <= 100){
            sum = ((n - 50) * 800) +  30000;
        }
        else if(n > 100 && n <= 200){
            sum = ((n - 100) * 1100) + 40000 +  30000;
        }
        else if(n > 200){
            sum = ((n - 200) * 1500) + (100 * 1100) + 40000 + 30000;
        }


        System.out.println(sum);


        sc.close();
    }
}