package com.mycompany.tugas1;

import java.util.Scanner;

public class Tugas1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan pecahan pertama: ");
        double a = input.nextDouble();

        System.out.print("Masukkan pecahan kedua: ");
        double b = input.nextDouble();

        System.out.print("Masukkan pecahan ketiga: ");
        double c = input.nextDouble();

        double hasilTambah = a + b + c;
        double hasilKurang = a - b - c;
        double hasilKali = a * b * c;
        double hasilBagi = a / b / c;

        System.out.println("\nHasil Penjumlahan: " + hasilTambah);
        System.out.println("Hasil Pengurangan: " + hasilKurang);
        System.out.println("Hasil Perkalian: " + hasilKali);
        System.out.println("Hasil Pembagian: " + hasilBagi);

        input.close();
    }
}
