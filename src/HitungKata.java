/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author nisrina
 */

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class HitungKata {
    public static void main(String[] args) {
        System.out.print("Masukkan satu baris teks: ");
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            String line = reader.readLine();
            if (line == null || line.trim().isEmpty()) {
                System.out.println("Jumlah kata: 0");
            } else {
                String[] words = line.trim().split("\\s+");
                System.out.println("Jumlah kata: " + words.length);
            }
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat membaca input.");
        }
    }    
}
