import java.util.Scanner;


public class bai056 {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if(((a + b) > c) && ((b + c) > a) && ((a + c) > b)){
            System.out.println("Day la 3 canh cua mot tam giac");

            int cv = a + b + c;

            double p = cv / 2.0;
            double s = Math.sqrt(p*(p - a) * (p - b) * (p - c));
            
            System.out.printf("%d %.1f", cv, s);
        }
        else{
            System.out.println("Day khong phai la 3 canh cua mot tam giac");
        }
        
        sc.close();
    }
}