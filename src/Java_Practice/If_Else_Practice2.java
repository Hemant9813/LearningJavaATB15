package Java_Practice;

import java.util.Scanner;

public class If_Else_Practice2 {
    static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter the number");
        int age = scanner.nextInt();

        if (age <=18){
            System.out.println("Minor");
        }
        else if (age<60) {
            System.out.println("Adult");

        }
        else {
            System.out.println("SC");
        }

    }
    }

