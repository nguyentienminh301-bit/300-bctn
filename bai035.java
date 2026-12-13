import java.util.Scanner;

public class bai035 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();

        if(a > 0 && a <= 11){
            System.out.println("Thieu nhi");
        }
        else if(a > 11 && a <= 25){
            System.out.println("Thieu nien");
        }
        else if(a > 25 && a <= 50){
            System.out.println("Trung nien");
        }
        else{
            System.out.println("Lao nien");
        }


        sc.close();
    }
}