package Java_Practice;

import java.util.Scanner;

public class Switch_Statement_Practice {
    static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter the day");

        if(scanner.hasNextInt()) {
            int day = scanner.nextInt();

            switch (day) {
                case 1:
                    System.out.println("Mon");
                    break;
                case 2:
                    System.out.println("tue");
                default:
                    System.out.println("Enter the correct number");
            }
        }else {
            System.out.println("enter the Int only");
        }
         scanner.close();
    }
}
