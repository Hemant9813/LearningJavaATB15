package Java_Practice;

import java.util.Scanner;

public class Triangle_Classifier_practice {
    static void main(String[] args) {
        int a=14;
        int b=13;
        int c=14;

        if (a==b && b==c) {
            System.out.println("Triangle");
        }
        else if (a==b ||b==c||c==a) {
            System.out.println("Isosceles");
        }
        else
        {
            System.out.println("Scalene");


        }

    }
    }

