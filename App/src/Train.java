import java.util.Scanner;

public class Train{

    // Linear Search Method
    public static boolean searchBogie(String[] bogieIds, String key) {
        for (int i = 0; i < bogieIds.length; i++) {
            if (bogieIds[i].equals(key)) {  // safe string comparison
                return true; // Early termination when found
            }
        }
        return false; // Not found after full traversal
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Step 1: Input number of bogies
        System.out.print("Enter number of bogies: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // consume newline

        // Step 2: Create array
        String[] bogieIds = new String[n];

        // Step 3: Input bogie IDs
        System.out.println("Enter bogie IDs:");
        for (int i = 0; i < n; i++) {
            bogieIds[i] = scanner.nextLine();
        }

        // Step 4: Input search key
        System.out.print("Enter bogie ID to search: ");
        String searchKey = scanner.nextLine();

        // Step 5: Perform search
        boolean found = searchBogie(bogieIds, searchKey);

        // Step 6: Display result
        if (found) {
            System.out.println("Bogie ID " + searchKey + " found in the train consist.");
        } else {
            System.out.println("Bogie ID " + searchKey + " NOT found in the train consist.");
        }

        scanner.close();
    }
}