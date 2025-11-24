/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lab Studio
 */
public class DataPerusahaan {
   

    public static void main(String[] args) {
    
        Karyawan karyawan1 = new Karyawan();

        karyawan1.setNIP("K001");
        karyawan1.setNama("Budi Hartono");
        karyawan1.setDivisi("Marketing");

        // Use getter methods to retrieve and display the data to the console
        System.out.println("===== DATA KARYAWAN =====");
        System.out.println("NIP    : " + karyawan1.getNIP());
        System.out.println("Nama   : " + karyawan1.getNama());
        System.out.println("Divisi : " + karyawan1.getDivisi());
    }
}


