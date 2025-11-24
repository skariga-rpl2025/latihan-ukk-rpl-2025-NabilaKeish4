/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
 import java.util.Scanner;
/**
 *
 * @author Lab Studio
 */
public class KakulatorSederhana {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("===== KALKULATOR SEDERHANA =====");
        System.out.println("Pilih Operasi:");
        System.out.println("1. Penjumlahan");
        System.out.println("2. Pengurangan");
        System.out.println("3. Perkalian");
        System.out.println("4. Pembagian");

        System.out.print("Masukkan pilihan (1-4): ");
        int pilihan = input.nextInt();

        System.out.print("Masukkan angka pertama: ");
        double angka1 = input.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double angka2 = input.nextDouble();

        double hasil = 0;
        String operasi = "";

        switch (pilihan) {
            case 1:
                hasil = angka1 + angka2;
                operasi = "penjumlahan";
                break;
            case 2:
                hasil = angka1 - angka2;
                operasi = "pengurangan";
                break;
            case 3:
                hasil = angka1 * angka2;
                operasi = "perkalian";
                break;
            case 4:
                if (angka2 != 0) {
                    hasil = angka1 / angka2;
                    operasi = "pembagian";
                } else {
                    System.out.println("Error: Tidak bisa melakukan pembagian dengan nol.");
                    return; // Menghentikan program jika pembagian dengan nol
                }
                break;
            default:
                System.out.println("Pilihan tidak valid.");
                return; // Menghentikan program jika pilihan tidak valid
        }

        System.out.println("Hasil " + operasi + ": " + hasil);
        input.close();
    }
}


