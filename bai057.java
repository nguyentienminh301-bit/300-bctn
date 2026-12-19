import java.util.Scanner;


public class bai057 {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();


        if(a > 0 && b > 0){
            System.out.println("Day la 2 kich thuoc cua mot hinh chu nhat");
            int cv = (a + b) * 2;
            int s = a * b;

            System.out.printf("%d %d", cv, s);
        }
        else{
            System.out.println("Day khong phai la 2 kich thuoc cua mot hinh chu nhat");
            if(a < 0 && b < 0){
                System.out.println("a va b la so am");
                return;
            }
            if(a < 0){
                System.out.println("a la so am");
                return;
            }
            if(b < 0){
                System.out.println("b la so am");
                return;
            }
        }


        sc.close();
    }
}