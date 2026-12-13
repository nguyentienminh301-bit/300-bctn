import java.util.Scanner;

public class bai032 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        if (a < b){
            System.out.println("An nhanh hon");
        }
        else if(a > b){
            System.out.println("Binh nhanh hon");
        }
        else{
            System.out.println("Bang nhau");
        }


        

        sc.close();
    }
}