import java.util.Scanner;

public class bai068 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int sum = 0;
        int count = 0;
        int tbc = 0;

         for(int i = 1; i <= n; i++){
            if(i % 2 == 0){
                sum += i;
                count++;
            }
         }

        if (count == 0){
            System.out.println("0");
        }
        else{
            tbc = sum / count;
        }

        System.out.println(tbc);

        sc.close();
    }
}