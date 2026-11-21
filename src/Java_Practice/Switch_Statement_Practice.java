package Java_Practice;

import java.util.Scanner;

public class Switch_Statement_Practice {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the browser name");

        if (scanner.hasNext()) {
            String browser = scanner.next();
          //  browser=browser.toUpperCase();
            browser=browser.toLowerCase();
            switch (browser) {
                case "Chrome", "Opera":
                    System.out.println("Enter chrome and opera");
                    break;
                case "Firefox":
                    System.out.println("firefox");
                    break;
                case "edge":
                    System.out.println("Edge");
                    break;
                default:
                    System.out.println("Enter the supported browser only");
            }
        }
        else{
            System.out.println("Enter string only");
        }
    }
}
