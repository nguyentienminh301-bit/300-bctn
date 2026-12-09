import java.util.Scanner;

public class b013 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();

        int sum = 0;

        for(int i = 0; i < 4; i++){
            sum = sum + a % 10;
            a = a / 10;

        }

        System.out.println(sum);

        sc.close();
    }
}
