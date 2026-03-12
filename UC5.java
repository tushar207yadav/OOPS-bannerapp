public class UC5 {

    public static void main(String[] args) {

        // Declare and initialize the array in one step
        String[] bannerLines = {
            String.join("", " *** ", "  ", " *** ", "  ", "***  ", "  ", " ****"),
            String.join("", "*   *", "  ", "*   *", "  ", "*   *", "  ", "*    "),
            String.join("", "*   *", "  ", "*   *", "  ", "*   *", "  ", "*    "),
            String.join("", "*   *", "  ", "*   *", "  ", "***  ", "  ", " *** "),
            String.join("", "*   *", "  ", "*   *", "  ", "*    ", "  ", "    *"),
            String.join("", "*   *", "  ", "*   *", "  ", "*    ", "  ", "    *"),
            String.join("", " *** ", "  ", " *** ", "  ", "*    ", "  ", "***  ")
        };

        // Print banner using for-each loop
        for (String line : bannerLines) {
            System.out.println(line);
        }
    }
}