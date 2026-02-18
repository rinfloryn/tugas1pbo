package com.mycompany.tugas1;

public class Tugas1no3 {

    public static void main(String[] args) {

        // =====================
        // BAGIAN INPUT
        // =====================
        char huruf1 = 'A';
        char huruf2 = 'B';

        // =====================
        // BAGIAN PROSES
        // =====================
        int ascii1 = (int) huruf1;
        int ascii2 = (int) huruf2;
        int jumlah = ascii1 + ascii2;

        // =====================
        // BAGIAN OUTPUT
        // =====================
        System.out.println("Kode ASCII dari 'A' = " + ascii1);
        System.out.println("Kode ASCII dari 'B' = " + ascii2);
        System.out.println("Jumlah ASCII = " + jumlah);
    }
}
