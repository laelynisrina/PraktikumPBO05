/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author nisrina
 */

import java.util.Scanner;

public class SumFromKeyboard {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Masukkan bilangan pertama: ");
            int a = input.nextInt();

            System.out.print("Masukkan bilangan kedua: ");
            int b = input.nextInt();

            int sum = a + b;
            System.out.println("Jumlah = " + sum);
        } catch (Exception e) {
            System.out.println("Input tidak valid. Harus berupa bilangan bulat.");
        }
    }    
}
