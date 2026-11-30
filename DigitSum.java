//Name:Wanderimam Aaron Iliya
//Matric Number: CIS/CSC/24/061

public class DigitSum {
    public static void main(String[] args) {
        int number = 583;

        int hundreds = number / 100;          // 583 / 100 = 5
        int tens     = (number / 10) % 10;    // 58 % 10    = 8
        int ones     = number % 10;           // 583 % 10   = 3

        int sum = hundreds + tens + ones;

        System.out.println("Number: " + number);
        System.out.println("Digits: " + hundreds + " + " + tens + " + " + ones);
        System.out.println("Sum:    " + sum);
    }
}