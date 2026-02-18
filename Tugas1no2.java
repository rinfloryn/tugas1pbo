package com.mycompany.tugas1;

import java.util.Scanner;

public class Tugas1no2 {

    public static void main(String[] args) {

        // =====================
        // BAGIAN INPUT
        // =====================
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan rangking kamu: ");
        int rangking = input.nextInt();

        System.out.print("Apa kamu naik kelas? (true/false): ");
        boolean naikKelas = input.nextBoolean();

        // =====================
        // BAGIAN PROSES
        // =====================
        boolean dapatHadiah = (rangking == 1) && (naikKelas);

        // =====================
        // BAGIAN OUTPUT
        // =====================
        if (dapatHadiah) {
            System.out.println("Dor! kamu mendapatkan hadiah");
        } else {
            System.out.println("Semangat terus belajarnya!");
        }

        input.close();
    }
}
