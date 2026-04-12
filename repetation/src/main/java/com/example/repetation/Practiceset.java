package com.example.repetation;

import java.util.Scanner;

public class Practiceset {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        for (int i = 0; i <= 10; i++) {
            System.out.println(t + "X" + i + "=" + (t * i));
        }
    }
}
