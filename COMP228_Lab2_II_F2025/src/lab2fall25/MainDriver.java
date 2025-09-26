package lab2fall25;

import java.math.BigDecimal;
import java.util.Scanner;

public class MainDriver {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Interest[] interests = new Interest[5];

        System.out.println("=== Interest Calculator ===");

        for (int i = 0; i < 5; i++) {
            System.out.println("\nEnter info for Interest object #" + (i + 1));

            try {
                System.out.print("Enter principal (decimal number only): ");
                BigDecimal principal = new BigDecimal(input.next());

                System.out.print("Enter rate (decimal number only): ");
                BigDecimal rate = new BigDecimal(input.next());

                System.out.print("Enter time in years (whole number): ");
                int time = input.nextInt();

                
                interests[i] = new Interest(principal, rate, time);

            } catch (IllegalArgumentException e) {
                System.out.println("Validation Error: " + e.getMessage());
                i--; 
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter valid decimal numbers for principal and rate, and whole number for time.");
                input.nextLine(); 
                i--; 
            }
        }

        
        System.out.println("\n=== Calculation Results ===");
        for (int i = 0; i < interests.length; i++) {
            System.out.println("\nObject #" + (i + 1));
            System.out.println("Simple Interest: " + interests[i].calculateSimpleInterest());
            System.out.println("Compound Interest: " + interests[i].calculateCompoundInterest());
        }

        input.close();
    }
}
