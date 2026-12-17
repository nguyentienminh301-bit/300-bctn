import java.util.Scanner;


public class bai053 {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        if(t < 18){
            System.out.println("Tre em");

            if(t <= 6){
                System.out.println("Tre mam non");
            }
            else if(t >= 7 && t <= 11){
                System.out.println("Tre tieu hoc");
            }
            else if(t >= 12 && t <= 17){
                System.out.println("Tre trung hoc");
            }
        }
        else if(t >= 18 && t < 60){
            System.out.println("Nguoi truong thanh");

            if(t >= 18 && t <= 23){
                System.out.println("Sinh vien");
            }
            else if(t >= 24 && t < 60){
                System.out.println("Nguoi di lam");
            }

        }
        else if(t >= 60){
            System.out.println("Nguoi cao tuoi");

            if(t >= 60 && t <= 62){
                System.out.println("Sap nghi huu");
            }
            else if(t > 62){
                System.out.println("Da nghi huu");
            }
        }

        sc.close();
    }
}