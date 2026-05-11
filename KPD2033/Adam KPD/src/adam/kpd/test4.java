package adam.kpd;

import java.util.Scanner;
public class test4 {
    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {
            double panjang,lebar,tinggi,perimeter,luasdinding,luastanpatingkap,luas;


            System.out.println("Masukkan panjang bengkel");
            panjang = input.nextDouble();


            System.out.println("Masukkan lebar bengkel");
            lebar = input.nextDouble();

            System.out.println("Masukkan tinggi bengkel");
            tinggi = input.nextDouble();


            luas = panjang*lebar;
            perimeter = 2*(panjang+lebar);

            double luastingkap = 32*(1.5*1.2);
            luastanpatingkap = luas - luastingkap;

            System.out.println("Luas bengkel ialah: " + luas);

            System.out.println("Luas bengkel tanpa tingkap ialah: " + luastanpatingkap);


        }

       
       
    }
    
}
