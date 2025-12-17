public class Q_7 {
    public static void main(String[] args) {

        // Create a 2D String array with 2 rows and 3 columns
        String[][] seats = new String[2][3];

        // Fill the first row with names
        seats[0][0] = "Aarav";
        seats[0][1] = "Mira";
        seats[0][2] = "Rita";

        // Second row left empty (null by default)

        // Print the seating chart
        System.out.println("Seating Chart:");
        for (int row = 0; row < seats.length; row++) {
            for (int col = 0; col < seats[row].length; col++) {

                if (seats[row][col] == null || seats[row][col].isEmpty()) {
                    System.out.print("[empty] ");
                } else {
                    System.out.print("[" + seats[row][col] + "] ");
                }
            }
            System.out.println(); // Move to next row
        }
    }
}
