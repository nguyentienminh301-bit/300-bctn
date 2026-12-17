import java.util.Scanner;


public class bai052 {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int d = sc.nextInt();

        if(d >= 80){
            System.out.println("Loai A");

            if(d >= 90){
                System.out.println("Xuat sac");
            }
            else if(d >= 80 && d < 90){
                System.out.println("Gioi");
            }
        }
        else if(d >= 50 && d < 80){
            System.out.println("Loai B");
            if(d >= 65){
                System.out.println("Kha");
            }
            else if(d < 65 && d >= 50){
                System.out.println("Trung binh");
            }
        }
        else if(d < 50){
            System.out.println("Loai C");
            if(d >= 35){
                System.out.println("Yeu");
            }
            else if(d < 35){
                System.out.println("Kem");
            }
        }

        sc.close();
    }
}