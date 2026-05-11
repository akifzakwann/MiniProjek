/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package adam.kpd;

/**
 *
 * @author PC18
 */

import java.util.Scanner;
public class test1 {
    public static void main(String[] args) {

        

        try (Scanner input = new Scanner(System.in)) {

            int tapak,tinggi;
            System.out.println("Masukkan nilai tapak");
            tapak = input.nextInt();

            System.out.println("Sila isi nilai tinggi");
            tinggi = input.nextInt();

            double jum = 0.5*tapak*tinggi;


            System.out.println("Luas ialah: " + jum);
        }
        
        
      
      
    }
}
