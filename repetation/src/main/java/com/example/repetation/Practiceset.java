package com.example.repetation;

import java.util.Scanner;

public class Practiceset {
    public static void main(String[] args) {

        //tables
//        Scanner sc = new Scanner(System.in);
//        int t = sc.nextInt();
//
//        for (int i = 0; i <= 10; i++) {
//            System.out.println(t + "X" + i + "=" + (t * i));
//        }

        //addtition of two numbers

//        int a = 10;
//        int b = 10;
//        System.out.println(a + b);

        //creating pattern


        int rows = 5;
        for (int i = rows; i >= 1; i--) {
            for (int j = 1; j <= rows;j++ ) {
                System.out.print(" ");
            }
           for (int k = 1; k <= i; i++) {
               System.out.println("* ");
           }
            System.out.println();
        }
    }
}
