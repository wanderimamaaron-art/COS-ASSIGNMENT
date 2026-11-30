//Name:Wanderimam Aaron Iliya
//Matric Number: CIS/CSC/24/061

import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = in.nextInt();
        in.close();

        System.out.printf("%2s x %2s = %4s%n", "n", "i", "result");
        System.out.println("---------------");
        for (int i = 1; i <= 12; i++) {
            System.out.printf("%2d x %2d = %4d%n", n, i, n * i);
        }
    }
}