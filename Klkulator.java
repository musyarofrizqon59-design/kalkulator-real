/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.klkulator;

import java.util.Scanner;

/**
 *
 * @author Administrator
 */
public class Klkulator {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        Scanner input = new Scanner(System.in);
        
        System.out.println("1.penjumahan");
        System.out.println("2.pengurangan");
        System.out.println("3.perkalian");
        System.out.println("4.pembagian");
        System.out.println("silahkan pilih!");
        
        int menu;
        menu = input.nextInt();
        
        switch (menu){
            case 1:
                System.out.println("masukan nilai pertama");
                int a, b;
                a = input.nextInt();
                System.out.println("masukan nilai kedua");
                b = input.nextInt();
                System.out.println(a+b);
                break;
            case 2:
                System.out.println("masukan nilai pertama");
                System.out.println("pengurangan");
                 a = input.nextInt();
                System.out.println("masukan nilai kedua");
                b = input.nextInt();
                System.out.println(a-b);
                break;
            case 3:
                System.out.println("masukan nilai pertama");
                 System.out.println("perkalian");
                  a = input.nextInt();
                System.out.println("masukan nilai kedua");
                b = input.nextInt();
                System.out.println(a*b);
                 break;
            case 4:
                System.out.println("masukan nilai pertama");
                 System.out.println("pembagian");
                  a = input.nextInt();
                System.out.println("masukan nilai kedua");
                b = input.nextInt();
                System.out.println(a/b);
                 break;
            default:
                 System.out.println("tidak ada pilihan");
        }
    }
}
