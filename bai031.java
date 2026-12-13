import java.util.Scanner;

public class bai031 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        double a = sc.nextDouble();
        double b = sc.nextDouble();

        if (a > b){
            System.out.println("An gioi hon");
        }
        else if(a < b){
            System.out.println("Binh gioi hon");
        }
        else{
            System.out.println("Bang nhau");
        }


        

        sc.close();
    }
}