/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package kalkulator_bangun_ruang;
import java.util.Scanner;

/**
 *
 * @author Rojul Azizi
 */
public class Kalkulator_bangun_ruang {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Kubus kubus = new Kubus();
        Balok balok = new Balok();
        System.out.println("Masukkan nilai sisi: ");
        double sisi = input.nextDouble();
        System.out.println("Masukkan nilai panjang, lebar, tinggi (pisahkan dengan spasi): ");
        double panjang = input.nextDouble();
        double lebar = input.nextDouble();
        double tinggi = input.nextDouble();

        kubus.setSisi(sisi);
        balok.setData(panjang,lebar,tinggi);

        System.out.println("\n=======Hasil Hitung========");
        System.out.println("Luas Balok:\t" + balok.luas());
        System.out.println("Keliling Balok:\t" + balok.keliling());
        System.out.println("Volume Balok:\t" + balok.volume());
        System.out.println("===========================");
        System.out.println("Luas Kubus:\t" + kubus.luas());
        System.out.println("Keliling Kubus:\t" + kubus.keliling());
        System.out.println("Volume Kubus:\t" + kubus.volume());

        input.close();
    }
    
}
