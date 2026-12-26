import java.util.Scanner;

public class bai070 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        double n = sc.nextInt();
        double sum = 0;
        double count = 0;
        double tbc = 0;

         for(int i = 1; i <= n; i++){
            if(i % 5 == 0 && i % 3 == 0){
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