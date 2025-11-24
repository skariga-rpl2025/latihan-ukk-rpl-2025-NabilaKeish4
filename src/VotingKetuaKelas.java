/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
 import java.util.Scanner;

/**
 *
 * @author Lab Studio
 */
public class VotingKetuaKelas {
  
    public static void main(String[] args) {
        int countA = 0;
        int countB = 0;
        Scanner scanner = new Scanner(System.in);
        String input;

        System.out.println("==== PROGRAM VOTING OSIS =====");
        System.out.println("(Ketik \"selesai\" untuk mengakhiri)");

        while (true) {
            System.out.print("Masukkan pilihan Anda (A/B): ");
            input = scanner.nextLine();

            if (input.equalsIgnoreCase("selesai")) {
                break;
            } else if (input.equalsIgnoreCase("A")) {
                countA++;
            } else if (input.equalsIgnoreCase("B")) {
                countB++;
            } else {
                System.out.println("Pilihan tidak valid. Harap masukkan 'A', 'B', atau 'selesai'.");
            }
        }

        scanner.close();

        System.out.println("\nHASIL HITUNG CEPAT:");
        System.out.println("Total Suara Kandidat A: " + countA);
        System.out.println("Total Suara Kandidat B: " + countB);
    }
}
 

