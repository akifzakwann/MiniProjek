package adam.kpd;

import java.util.Scanner;
public class nestedbank {
    public static void main(String[] args){
        

        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan jantina anda M/F");

        char jantina = input.next().charAt(0);

        System.out.println("Masukkan umur anda");

        int umur = input.nextInt();

        System.out.println("Masukkan gaji anda");

        double gaji = input.nextDouble();



        if (jantina == 'M' || jantina == 'm') {
            if (umur >= 25 && gaji >= 25000 ) {
                System.out.println("Anda layak meminjam");     
            } else {
                System.out.println("Anda tidak layak meminjam");     
            }
        } else {
            if (jantina == 'F' || jantina == 'f') {
                if (umur >= 30 && gaji >= 30000){
                    System.out.println("Anda layak meminjam");     
                } else {
                    System.out.println("Anda tidak layak meminjam");     
                }     
            }
        }
        
      

    }
}
