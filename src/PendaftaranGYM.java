/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author Lab Studio
 */
public class PendaftaranGYM {
    

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String jawab;
        int totalAnggota = 0;

        System.out.println("==== PENDAFTARAN ANGGOTA GYM ====");

        do {
            System.out.print("Masukkan nama anggota: ");
            scanner.nextLine(); 
            totalAnggota++; 
            System.out.print("Daftar anggota lagi? [ya/tidak]> ");
            jawab = scanner.nextLine();
          
        } while (jawab.equalsIgnoreCase("ya"));

        System.out.println("Total anggota yang didaftarkan: " + totalAnggota);
       
    }
}


