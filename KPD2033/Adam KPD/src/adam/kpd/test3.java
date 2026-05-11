package adam.kpd;

import java.util.Scanner;
public class test3 {
    public static void main(String[] args) {
        
        try (Scanner input = new Scanner(System.in)) {
            double panjang,lebar,luas;

            System.out.println("Masukkan panjang stor sukan");
            panjang = input.nextDouble();


            System.out.println("Masukkan panjang stor sukan");
            lebar = input.nextDouble();

            luas = panjang*lebar;

             System.out.println("Luas stor sukan ialah: " + luas);
        }

       
    }
}
