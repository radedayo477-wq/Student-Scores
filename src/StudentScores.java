 import java.util.Scanner;

public class StudentScores {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Arrays to store student names and scores
        String[] names = new String[10];
        double[] scores = new double[10];

        double total = 0;

        // Input
        for (int i = 0; i < 10; i++) {

            System.out.print("Enter name of Student " + (i + 1) + ": ");
            names[i] = input.nextLine();

            System.out.print("Enter score of " + names[i] + ": ");
            scores[i] = input.nextDouble();
            input.nextLine(); // Consume newline

            total += scores[i];
        }

        // Calculate average
        double average = total / 10;

        // Assume first student has highest and lowest score
        double highest = scores[0];
        double lowest = scores[0];

        String highestStudent = names[0];
        String lowestStudent = names[0];

        // Find highest and lowest
        for (int i = 1; i < 10; i++) {

            if (scores[i] > highest) {
                highest = scores[i];
                highestStudent = names[i];
            }

            if (scores[i] < lowest) {
                lowest = scores[i];
                lowestStudent = names[i];
            }
        }

        // Output
        System.out.println("\n===== RESULT =====");
        System.out.println("Average Score = " + average);
        System.out.println("Highest Score = " + highest + " by " + highestStudent);
        System.out.println("Lowest Score = " + lowest + " by " + lowestStudent);

        input.close();
    }
}

