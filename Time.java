//Name:Wanderimam Aaron Iliya
//Matric Number: CIS/CSC/24/061

public class Time {
    public static void main(String[] args) {
        int totalSeconds = 10000;

        int hours   = totalSeconds / 3600;            // whole hours
        int minutes = (totalSeconds % 3600) / 60;     // leftover → whole minutes
        int seconds = totalSeconds % 60;              // leftover seconds

        System.out.println(totalSeconds + " seconds = "
                + hours + " h " + minutes + " min " + seconds + " s");
    }
}