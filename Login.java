//Name:Wanderimam Aaron Iliya
//Matric Number: CIS/CSC/24/061

import java.util.Scanner;

public class Login {
    public static void main(String[] args) {
        // Stored credentials
        String storedUser = "admin";
        String storedPass = "s3cret";

        Scanner in = new Scanner(System.in);
        System.out.print("Username: ");
        String user = in.nextLine();
        System.out.print("Password: ");
        String pass = in.nextLine();
        in.close();

        // equals(), NOT ==
        if (storedUser.equals(user) && storedPass.equals(pass)) {
            System.out.println("Access granted");
        } else {
            System.out.println("Access denied");
        }
    }
}