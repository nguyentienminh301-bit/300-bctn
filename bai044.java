import java.util.Scanner;

public class bai044 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();


        if (n > 180){
            System.out.println("Huu cao co");
        }
        else if(n < 100){
            System.out.println("Nam lun cute");
        }
        else{
            System.out.println("Binh thuong");
        }

        sc.close();
    }
}