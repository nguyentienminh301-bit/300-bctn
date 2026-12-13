import java.util.Scanner;

public class bai038 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);


        int t = sc.nextInt();


        if(t >= 0 && t <= 20){
            System.out.println("Mua Dong");
        }

        if(t >= 21 && t <= 25){
            System.out.println("Mua Xuan");
        }

        if(t >= 26 && t <= 30){
            System.out.println("Mua Thu");
        }

        if(t >= 30){
            System.out.println("Mua Ha");
        }

        sc.close();
    }
}