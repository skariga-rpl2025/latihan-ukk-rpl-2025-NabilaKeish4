/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lab Studio
 */
public class DataParkir {
    public static void main(String[] args) {
     
        Kendaraan kendaraanSaya = new Kendaraan();

        kendaraanSaya.setNoPolisi("N 1234 AA");
        kendaraanSaya.setMerk("Toyota Avanza");
        kendaraanSaya.setTahun(2022);

        System.out.println("===== DATA KENDARAAN =====");
        System.out.println("No. Polisi : " + kendaraanSaya.getNoPolisi());
        System.out.println("Merk       : " + kendaraanSaya.getMerk());
        System.out.println("Tahun      : " + kendaraanSaya.getTahun());
    }
}


