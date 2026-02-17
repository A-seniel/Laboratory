public class Main {

    public static void main(String[] args) {

        // "5" + 2
        String result = "5" + 2;
        System.out.println("\"5\" + 2 = " + result);

        // Java requires boolean in if
        boolean condition = true;

        if (condition) {
            System.out.println("Java requires boolean in if statement.");
        }

        // The following would cause compile error:
        // if (0) {}
        // if ("") {}
    }
}
