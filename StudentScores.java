import java.util.Scanner;

public class StudentScores {
    public static void main(String[] args) {

        // Step 1: Create an int[] with values {10, 20, 30, 40, 50}
        int[] scores = {10, 20, 30, 40, 50};

        // Step 2: Print each score
        System.out.println("Initial Scores:");
        for (int i = 0; i < scores.length; i++) {
            System.out.println("Subject " + (i + 1) + ": " + scores[i]);
        }

        // Step 3: Compute sum
        int sum = 0;
        int highest = scores[0];
        int lowest = scores[0];

        for (int score : scores) {
            sum += score;

            if (score > highest)
                highest = score;

            if (score < lowest)
                lowest = score;
        }

        // Step 4: Print results
        double average = (double) sum / scores.length;

        System.out.println("\nSum of scores: " + sum);
        System.out.println("Average score: " + average);
        System.out.println("Highest score: " + highest);
        System.out.println("Lowest score: " + lowest);


        // ------------------------------
        //   DYNAMIC INPUT USING SCANNER
        // ------------------------------

        Scanner sc = new Scanner(System.in);

        System.out.print("\nEnter number of subjects: ");
        int n = sc.nextInt();

        int[] newScores = new int[n];

        System.out.println("Enter the scores:");
        for (int i = 0; i < n; i++) {
            System.out.print("Score for subject " + (i + 1) + ": ");
            newScores[i] = sc.nextInt();
        }

        // Print updated array
        System.out.println("\nUpdated Scores:");
        int newSum = 0;
        int newHighest = newScores[0];
        int newLowest = newScores[0];

        for (int i = 0; i < n; i++) {
            System.out.println("Subject " + (i + 1) + ": " + newScores[i]);

            newSum += newScores[i];

            if (newScores[i] > newHighest)
                newHighest = newScores[i];

            if (newScores[i] < newLowest)
                newLowest = newScores[i];
        }

        double newAverage = (double) newSum / n;

        System.out.println("\nNew Sum: " + newSum);
        System.out.println("New Average: " + newAverage);
        System.out.println("New Highest: " + newHighest);
        System.out.println("New Lowest: " + newLowest);

        sc.close();
    }
}
