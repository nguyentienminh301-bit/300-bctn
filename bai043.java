import java.util.Scanner;

public class bai043 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();


        if (n > 80){
            System.out.println("Beo phi");
        }
        else if(n< 45){
            System.out.println("Suy dinh duong");
        }
        else{
            System.out.println("Binh thuong");
        }

        sc.close();
    }
}