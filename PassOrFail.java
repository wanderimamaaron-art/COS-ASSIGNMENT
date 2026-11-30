//Name:Wanderimam Aaron Iliya
//Matric Number: CIS/CSC/24/061

import java.util.Scanner;

public class PassOrFail {
    public static void main(String[] args) {
        final int PASS_MARK = 40;

        Scanner in = new Scanner(System.in);
        System.out.print("Enter score: ");
        int score = in.nextInt();
        in.close();

        if (score >= PASS_MARK) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }
    }
}