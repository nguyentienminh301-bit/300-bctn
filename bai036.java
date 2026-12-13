import java.util.Scanner;

public class bai036 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        double a = sc.nextDouble();
        double b = sc.nextDouble();

        double tbcn = (a + (b * 2)) / 3;
        System.out.printf("%.1f", tbcn);
        System.out.println();

        if(tbcn >= 8){
            System.out.println("Gioi");
        }
        else if(tbcn >= 6.5 && tbcn < 8){
            System.out.println("Kha");
        }
        else if(tbcn >= 5.0 && tbcn < 6.5 ){
            System.out.println("Trung binh");
        }
        else if(tbcn >= 3.5 && tbcn < 5.0){
            System.out.println("Yeu");
        }
        else{
            System.out.println("Kem");
        }



        sc.close();
    }
}