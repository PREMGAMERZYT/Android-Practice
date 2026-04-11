package com.example.repetation;

public class FunctionPratciess {

    public static double avg(int a,int b,int c) {

        return (a+b+c)/3.0;
    }
    public static int summing (int a,int b,int c ) {
        int sum = a + b;
        return sum;

    }

    public static void main(String[] args) {
        int a = 1;
        int b =2;
        int c = 3;


        System.out.println("The Sum of three number Are = " + summing(a,b,c));
        System.out.println("The average of the three numbers are =" + avg(a,b,c));
    }


}

