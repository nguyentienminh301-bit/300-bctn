import java.util.Scanner;

public class bai037 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);


        double a = sc.nextDouble();

        if (a == 2 || a == 3 || a == 4){
            System.out.println("Mua Xuan");
        }
        if(a == 5 || a == 6 || a ==7){
            System.out.println("Mua Ha");
        }
        if(a == 8 || a == 9 || a ==10){
            System.out.println("Mua Thu");
        }
        if(a == 11 || a == 12 || a ==1){
            System.out.println("Mua Dong");
        }
        


        sc.close();
    }
}