//Name:Wanderimam Aaron Iliya
//Matric Number: CIS/CSC/24/061

public class Patterns {
    public static void main(String[] args) {
        int n = 4;

        System.out.println("Right triangle:");
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) System.out.print("*");
            System.out.println();
        }

        System.out.println("\nInverted triangle:");
        for (int row = n; row >= 1; row--) {
            for (int col = 1; col <= row; col++) System.out.print("*");
            System.out.println();
        }

        System.out.println("\nNumber pyramid:");
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) System.out.print(col);
            System.out.println();
        }
    }
}