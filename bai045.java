import java.util.Scanner;


public class bai045 {

    public static boolean laNamNhuan(int n){
        return ((n % 400 == 0) || (n % 4 == 0 && n % 100 != 0));
    } 
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int m = sc.nextInt();
        int y = sc.nextInt();


        if (m == 1 || m == 3 || m == 5 || m == 7 || m == 8 || m == 10 || m == 12){
            System.out.println("31");
        }
        else if( m == 4 || m == 6 || m == 9 || m == 11 ){
            System.out.println("30");
        }
        else if(m == 2){
            if (laNamNhuan(y)){
                System.out.println("29");
            }
            else{
                System.out.println("28");
            }
        }

        sc.close();
    }
}