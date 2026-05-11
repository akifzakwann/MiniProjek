package adam.kpd;

import java.util.Scanner;
public class test2 {
    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {
            double no1,no2,no3,purata,hasil;

            System.out.println("masukkan nilai");
            no1 = input.nextDouble();
            
            
            System.out.println("masukkan nilai");
            no2 = input.nextDouble();
            

            System.out.println("masukkan nilai");
            no3 = input.nextDouble();

            hasil = no1+no2+no3;

             purata = hasil/3;

            System.out.println("Purata ialah: " + purata);
        }

       
        
    }
    
}
