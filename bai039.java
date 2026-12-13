import java.util.Scanner;

public class bai039 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();

        if(a < 0){
            System.out.println("So am");
        }
        else if(a > 0){
            System.out.println("So duong");
        }
        else{
            System.out.println("So Khong");
        }

        sc.close();
    }
}