//Name:Wanderimam Aaron Iliya
//Matric Number: CIS/CSC/24/061

import java.util.Scanner;

public class Newline {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Ask the user to enter an integer
        System.out.print("Enter your age: ");
        int age = input.nextInt();

        // Clear the leftover newline
        input.nextLine();

        // Ask for the user's full name
        System.out.print("Enter your full name: ");
        String fullName = input.nextLine();

        // Display the information
        System.out.println("\nYour Details");
        System.out.println("Age: " + age);
        System.out.println("Full Name: " + fullName);

        input.close();
    }
}