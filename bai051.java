import java.util.Scanner;


public class bai051 {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);


        int n = sc.nextInt();

        if(n % 2 == 0){
            System.out.println("Chan");
            if(n < 0){
                System.out.println("Am");
            }
            else if(n > 0){
                System.out.println("Duong");
            }
            else{
                System.out.println("Khong");
            }
        }
        else if(n % 2 != 0){
            System.out.println("Le");
            if(n < 0){
                System.out.println("Am");
            }
            else if(n > 0){
                System.out.println("Duong");
            }
            else{
                System.out.println("Khong");
            }
        }

        sc.close();
    }
}