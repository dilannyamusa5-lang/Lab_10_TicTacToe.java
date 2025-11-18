import java.util.Scanner;

public class Main {
    private static Scanner defaultScanner = new Scanner(System.in);


    public static int getRangedInt(Scanner console, String prompt, int low, int high) {
        int value = 0;
        String input;
        while (true) {
            System.out.print(prompt + " (" + low + "-" + high + "): ");
            input = console.nextLine().trim();
            try {
                value = Integer.parseInt(input);
                if (value < low || value > high) {
                    System.out.println("ERROR: Value out of range. Try again.");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("ERROR: Invalid integer. Try again.");
            }
        }
    }

    /**
     * Yes/No confirm using the given scanner.
     * Returns true for Y/YES, false for N/NO.
     */
    public static boolean getYNConfirm(Scanner console, String prompt) {
        while (true) {
            System.out.print(prompt + " (Y/N): ");
            String input = console.nextLine().trim();
            if (input.equalsIgnoreCase("Y") || input.equalsIgnoreCase("YES")) {
                return true;
            } else if (input.equalsIgnoreCase("N") || input.equalsIgnoreCase("NO")) {
                return false;
            } else {
                System.out.println("Please enter Y or N.");
            }
        }
    }

    // Convenience methods that use an internal scanner (optional)
    public static int getRangedInt(String prompt, int low, int high) {
        return getRangedInt(defaultScanner, prompt, low, high);
    }

    public static boolean getYNConfirm(String prompt) {
        return getYNConfirm(defaultScanner, prompt);
    }
}
