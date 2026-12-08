import java.util.Scanner;

public class EmailOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student email address: ");
        String rawEmail = sc.nextLine();

        // 9. Remove leading or trailing spaces
        String email = rawEmail.trim();
        System.out.println("\n9. Trimmed email: [" + email + "]");

        // 1. Length of the email address
        System.out.println("1. Length of email: " + email.length());

        int atIndex = email.indexOf('@');
        if (atIndex > 0 && atIndex < email.length() - 1) {
            // 2. Extract username (before @)
            String username = email.substring(0, atIndex);
            System.out.println("2. Username: " + username);

            // 3. Extract domain name (after @) and compare with "bmsce.ac.in"
            String domain = email.substring(atIndex + 1);
            boolean isValidDomain = domain.equals("bmsce.ac.in");
            System.out.println("3. Domain name: " + domain);
            System.out.println("   Belongs to bmsce.ac.in (exact case)? " + isValidDomain);
        } else {
            System.out.println("2. Username: Invalid or missing '@'");
            System.out.println("3. Domain name: Invalid or missing '@'");
        }

        // 4. Convert complete email address to lowercase
        String lowerEmail = email.toLowerCase();
        System.out.println("4. Lowercase email: " + lowerEmail);

        // 5. Check whether email starts with a given prefix
        System.out.print("\nEnter prefix (e.g., registration number) to check: ");
        String prefix = sc.nextLine();
        System.out.println("5. Starts with \"" + prefix + "\"? " + email.startsWith(prefix));

        // 6. Check whether email ends with "bmsce.ac.in"
        System.out.println("6. Ends with \"bmsce.ac.in\"? " + email.endsWith("bmsce.ac.in"));

        // 7. Replace "bmsce.ac.in" with "cse.bmsce.ac.in"
        String replacedEmail = email.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("7. After domain replacement: " + replacedEmail);

        // 8. Check whether email contains a specific character or sequence
        System.out.print("Enter substring/character to search (e.g., cse or 2025): ");
        String target = sc.nextLine();
        System.out.println("8. Contains \"" + target + "\"? " + email.contains(target));

        // 10. Compare two email addresses ignoring case differences
        System.out.print("\nEnter second email address to compare (case-insensitive): ");
        String secondEmail = sc.nextLine().trim();
        System.out.println("10. Identical (ignoring case)? " + email.equalsIgnoreCase(secondEmail));

        sc.close();
    }
}
