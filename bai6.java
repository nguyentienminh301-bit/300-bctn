import java.math.BigInteger;
import java.util.Scanner;

public class bai6 {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);


        long a = sc.nextLong();

        BigInteger bigA = BigInteger.valueOf(a);

        BigInteger b1 = bigA.pow(2);

        BigInteger b2 = bigA.pow(5);
        


        System.out.println(b1);
        System.out.println(b2);

        sc.close();
    }
}
 
