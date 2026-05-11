package adam.kpd;

import java.util.Scanner;

public class gredmarkah {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan nilai markah anda untuk mengetahui gred anda.");
        int gred = input.nextInt();

        // Semak invalid sekali sahaja
        if (gred < 0 || gred > 100) {
            System.out.println("Ralat: Markah mesti antara 0 hingga 100!");
        } else {
            // Nested if untuk gred
            if (gred >= 80) {
                // Gred A
                if (gred >= 90) {
                    if (gred >= 95) {
                        System.out.println("Gred: A+");
                    } else {
                        System.out.println("Gred: A");
                    }
                } else {
                    System.out.println("Gred: A-");
                }

            } else {
                if (gred >= 70) {
                    // Gred B
                    if (gred >= 75) {
                        System.out.println("Gred: B+");
                    } else {
                        System.out.println("Gred: B");
                    }

                } else {
                    if (gred >= 60) {
                        // Gred C
                        if (gred >= 65) {
                            System.out.println("Gred: C+");
                        } else {
                            System.out.println("Gred: C");
                        }

                    } else {
                        if (gred >= 50) {
                            // Gred D
                            if (gred >= 55) {
                                System.out.println("Gred: D+");
                            } else {
                                System.out.println("Gred: D");
                            }

                        } else {
                            // Gred rendah
                            if (gred >= 40) {
                                System.out.println("Gred: E");
                            } else {
                                System.out.println("Gred: Gagal (F)");
                            }
                        }
                    }
                }
            }
        }
    }
}
