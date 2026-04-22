import java.util.Scanner;

public class SafeInput {

    /**
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return a String response that is not zero length
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString = "";
        do {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();
        } while (retString.length() == 0);

        return retString;
    }

    public static int getInt(Scanner pipe, String prompt) {
        int retInt = 0;
        boolean isValid = false;
        String trash = "";
        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextInt()) {
                retInt = pipe.nextInt();
                pipe.nextLine(); // newline fix
                isValid = true;
            } else {
                trash = pipe.nextLine();
                System.out.println("Error: Invalid integer [" + trash + "]");
            }
        } while (!isValid);
        return retInt;
    }

    public static double getDouble(Scanner pipe, String prompt) {
        double retDouble = 0;
        boolean isValid = false;
        String trash = "";
        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextDouble()) {
                retDouble = pipe.nextDouble();
                pipe.nextLine(); // newline fix
                isValid = true;
            } else {
                trash = pipe.nextLine();
                System.out.println("Error: Invalid double [" + trash + "]");
            }
        } while (!isValid);
        return retDouble;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int retInt = 0;
        boolean isValid = false;
        do {
            // Requirement: Append [lo - hi] to the prompt
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextInt()) {
                retInt = pipe.nextInt();
                pipe.nextLine(); // newline fix
                if (retInt >= low && retInt <= high) {
                    isValid = true;
                } else {
                    System.out.println("Error: Value [" + retInt + "] out of range [" + low + "-" + high + "]");
                }
            } else {
                String trash = pipe.nextLine();
                System.out.println("Error: Invalid integer [" + trash + "]");
            }
        } while (!isValid);
        return retInt;
    }

    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high) {
        double retDouble = 0;
        boolean isValid = false;
        do {
            // Requirement: Append [lo - hi] to the prompt
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextDouble()) {
                retDouble = pipe.nextDouble();
                pipe.nextLine(); // newline fix
                if (retDouble >= low && retDouble <= high) {
                    isValid = true;
                } else {
                    System.out.println("Error: Value [" + retDouble + "] out of range [" + low + "-" + high + "]");
                }
            } else {
                String trash = pipe.nextLine();
                System.out.println("Error: Invalid double [" + trash + "]");
            }
        } while (!isValid);
        return retDouble;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        boolean retVal = false;
        boolean isValid = false;
        String response = "";
        do {
            System.out.print("\n" + prompt + " [Y/N]: ");
            response = pipe.nextLine();
            if (response.equalsIgnoreCase("Y")) {
                retVal = true;
                isValid = true;
            } else if (response.equalsIgnoreCase("N")) {
                retVal = false;
                isValid = true;
            } else {
                System.out.println("Error: Must enter [Y/N]");
            }
        } while (!isValid);
        return retVal;
    }

    public static String getRegExString(Scanner pipe, String prompt, String regEx) {
        String response = "";
        boolean isValid = false;
        do {
            System.out.print("\n" + prompt + ": ");
            response = pipe.nextLine();
            if (response.matches(regEx)) {
                isValid = true;
            } else {
                System.out.println("Error: Input does not match pattern: " + regEx);
            }
        } while (!isValid);
        return response;
    }

    public static void prettyHeader(String msg) {
        int width = 60;
        int msgLen = msg.length();
        int totalSpaces = width - 6 - msgLen;
        int leftSpace = totalSpaces / 2;
        int rightSpace = totalSpaces - leftSpace;

        // Line 1: Top Border
        for (int i = 0; i < width; i++) System.out.print("*");
        System.out.println();

        // Line 2: Centered Message
        System.out.print("***");
        for (int i = 0; i < leftSpace; i++) System.out.print(" ");
        System.out.print(msg);
        for (int i = 0; i < rightSpace; i++) System.out.print(" ");
        System.out.println("***");

        // Line 3: Bottom Border
        for (int i = 0; i < width; i++) System.out.print("*");
        System.out.println();
    }
}