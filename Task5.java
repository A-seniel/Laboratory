public class Task5 {
    public static void main(String[] args) {

        // Part 1
        System.out.println("5" + 2); // String concatenation → "52"

        // Part 2 - Proper boolean tests
        int number = 0;
        String empty = "";
        String zeroString = "0";

        if (number != 0) { // Must use a boolean expression
            System.out.println("0 is true");
        }

        if (!empty.isEmpty()) { // Check if the string is not empty
            System.out.println("Empty string is true");
        }

        if (!zeroString.isEmpty()) { // "0" is not empty, so this prints
            System.out.println("\"0\" is true");
        }
    }
}
