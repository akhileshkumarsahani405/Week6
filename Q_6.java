import java.util.Scanner;

public class Q_6 {
    public static void main(String[] args) {

        // Step 1: Create a String[] of 4 district names
        String[] districts = {"Morang", "Kathmandu", "Kaski", "Sindhuli"};

        // Step 2: Print a numbered list
        System.out.println("Initial District List:");
        for (int i = 0; i < districts.length; i++) {
            System.out.println((i + 1) + ". " + districts[i]);
        }

        // Step 3: Use Scanner to read number of districts
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter number of districts you want to input: ");
        int n = sc.nextInt();
        sc.nextLine();  // Clear newline

        // Create a new array for user input
        String[] newDistricts = new String[n];

        // Read district names
        System.out.println("Enter " + n + " district names:");
        for (int i = 0; i < n; i++) {
            System.out.print("District " + (i + 1) + ": ");
            newDistricts[i] = sc.nextLine();
        }

        // Step 4: Print updated array
        System.out.println("\nUpdated District List:");
        for (int i = 0; i < newDistricts.length; i++) {
            System.out.println((i + 1) + ". " + newDistricts[i]);
        }

        sc.close();
    }
}
