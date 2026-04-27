import java.util.Arrays;
import java.util.Scanner;

public class Train {

    // Binary Search Method
    public static boolean binarySearchBogie(String[] bogieIds, String key) {

        // Handle empty array safely
        if (bogieIds == null || bogieIds.length == 0) {
            return false;
        }

        // Ensure sorted input (important precondition)
        Arrays.sort(bogieIds);

        int low = 0;
        int high = bogieIds.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            int comparison = bogieIds[mid].compareTo(key);

            if (comparison == 0) {
                return true; // Found
            } else if (comparison < 0) {
                low = mid + 1; // Search right half
            } else {
                high = mid - 1; // Search left half
            }
        }

        return false; // Not found
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Input size
        System.out.print("Enter number of bogies: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        String[] bogieIds = new String[n];

        // Input bogie IDs
        System.out.println("Enter bogie IDs:");
        for (int i = 0; i < n; i++) {
            bogieIds[i] = scanner.nextLine();
        }

        // Input search key
        System.out.print("Enter bogie ID to search: ");
        String key = scanner.nextLine();

        // Perform search
        boolean found = binarySearchBogie(bogieIds, key);

        // Output result
        if (found) {
            System.out.println("Bogie ID " + key + " found.");
        } else {
            System.out.println("Bogie ID " + key + " NOT found.");
        }

        scanner.close();
    }
}