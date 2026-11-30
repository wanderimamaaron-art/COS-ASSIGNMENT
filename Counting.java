//Name:Wanderimam Aaron Iliya
//Matric Number: CIS/CSC/24/061

public class Counting {
    public static void main(String[] args) {
        System.out.println("1 to 20:");
        for (int i = 1; i <= 20; i++) {
            System.out.print(i + " ");
        }
        System.out.println();   // end the line

        System.out.println("\nEven numbers 20 down to 2:");
        for (int i = 20; i >= 2; i -= 2) {   // step -2
            System.out.print(i + " ");
        }
        System.out.println();
    }
}