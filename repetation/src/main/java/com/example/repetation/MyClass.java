package com.example.repetation;

import java.util.ArrayList;
import java.util.Objects;

public class MyClass {
    public static void main(String[] args) {
//        System.out.println("Hellow World");
//        String name = "Prem Kumar";
//        int a = 4;
//        int b = 4;
//        int c = a + b;
//        boolean Istrue = true;
//        System.out.println(Istrue);
//        System.out.println(name);
//        System.out.println(a);
//        System.out.println(b);
//        System.out.println(c);


        //operators in java

        //adthematic operators

        //example = +,-,*,/,%

//        int a = 1;
//        int b = 2;
//        int sum = a +b;
//        int mul = a * b;
//        int div = a / b;
//        int modula = a % b;
//        int sub = a - b;
//        System.out.println(sum + "\n" + sub + "\n" + mul + "\n" + div + "\n" + modula + "\n");


        //assigment operatirs

        //examle = (==, +=)

//        int sum = 0;
//
//        for (int i = 0; i <=100; i ++) {
//            sum += i;
//        }
//
//        System.out.println("The sum of 100 is =" + sum);
//
//        int count  = 0;
//        for (int i = 0; i <= 100; i++ ){
//            count = i;
//        }
//
//        System.out.println("The count is = " + count);


        //relational operators

        //example = (>,>=,<,<=)

//        int marks = 30;
//
//        if (marks >= 100) {
//            System.out.println("Excelent");
//        }else if (marks >= 90 && marks <100) {
//            System.out.println("Very Good");
//        }else if (marks >= 70 && marks <90) {
//            System.out.println("Good");
//        }else if (marks >= 50 && marks <70) {
//            System.out.println("Imporve");
//        }else if (marks >= 35 && marks <50) {
//            System.out.println("Just Pass");
//        }else  {
//            System.out.println("Fail Better Luck Next Time");
//        }

        //logical operators

//        int marks1 = 30;
//
//        if (marks1 >= 100) {
//            System.out.println("Excelent");
//        }else if (marks1 >= 90 && marks1 <100) {
//            System.out.println("Very Good");
//        }else if (marks1 >= 70 && marks1 <90) {
//            System.out.println("Good");
//        }else if (marks1 >= 50 && marks1 <70) {
//            System.out.println("Imporve");
//        }else if (marks1 >= 35 && marks1 <50) {
//            System.out.println("Just Pass");
//        }else  {
//            System.out.println("Fail Better Luck Next Time");
//        }

        //uneary operators

        //example (a++,a--)

        /*umeary operator means icremanting or decriment the value of variable by one for example :
            int a = 100;
            and if you write a++
            the then the value of a will be 101
            same if u write a--
            then the value of a will be 99

        */

//        int a = 100;
//        System.out.println(a++);
//        System.out.println(a--);


        //bit vice opeartors

        //example = (~,<<,&,|)
        /*
        Bitwise operators in Java are used to perform operations directly on the binary
        representations (bits) of integer data types, such as byte, short, int, long, and
        char. Instead of treating values as whole numbers, these operators manipulate
        individual 0s and 1s, making them highly efficient for low-level system programming,
        cryptography, and performance optimization
        */

//        int a = 10;
//        int b = 20;
//
//        System.out.println(~a);
//        System.out.println(a<<b);
//        System.out.println(a&b);
//        System.out.println(a|b);
//

        //if else statemetion

//        int var = 8;
//        if (var > 45) {
//
//            System.out.println("The Variasble Is Grater Then 45");
//        }else  {
//            if (var == 8) {
//                System.out.println("Wow this Variable is an 8");
//            }
//
//            System.out.println("The Number Is Lesser or equal TO 45");
//        }

        //loops in java

        //for loop ====

//        for (int i = 0; i <= 100; i++) {
//            System.out.println(i);
//        }

        //while loop ====
//        int i = 0;
//
//        while (i <= 100) {
//            System.out.println(i);
//            i++;
//        }

        // do while loop


//        int i =  0;
//        do {
//            System.out.println(i);
//            i++;
//        }while (i <= 100);

        //functions in java

        /*
        inherantance in java

        in java we can create classes from another class like this :

        public class program extender employ {
            private String language;

            //code

            think  i have 2 class

            first = (

                    package com.example.repetation;

                    public class Class2 {

                        private int a;
                        private int b;

                        public void methid1() {
                             System.out.println("Hello I am Method one !");


                    }

                    }
            )

            Second class = (

                package com.example.repetation;

                public class ClassEx1{

                     public void method2 () {
                            System.out.println( );
                       }
                }
            )
            now if i want to add the valuse of the first class to second  class i dont need to copay and paste
             i can just use extends like this (

             package com.example.repetation;
                    public class ClassEx1 extends Class2{
                         public void method2 () {
                                System.out.println( );
                        }
                    }
             )

             now all the valuse of class one will be accesable in class 2
        }
         */

//        Class2 cl = new Class2();
//        ClassEx1  c2 = new ClassEx1();
//        c2.method1();
//        c2.method2();

        //arrays

        //arras the in collection of same data type with single address

        //example int number[] = {1,2,3,4,5}

//        int numbers[] = {10, 20, 30, 40, 50};
//        System.out.println(numbers[0]);
//        for (int i = 0; i < numbers.length; i++) {
//            System.out.println(numbers[i]);
//        }

        //Java Collections Framework
//        ArrayList prem = new ArrayList();
//        prem.add(0,"o");
//        System.out.println(prem.get(0));


        //Itreating throough Arraylists

        ArrayList Prem = new ArrayList();

        Prem.add(3);
        Prem.add("2563");
        Prem.add(23);

        for (Object o : Prem) {
            System.out.println("Object =" + o);
        }

        //Java Doctumation link

        // Link => https://docs.oracle.com/en/java/javase/17/docs/api/index.html

    }


}