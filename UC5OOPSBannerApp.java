/**
 * OOPSBannerApp
 *
 * UC5: Render OOPS banner using Inline Array Initialization
 *
 * @author Brahmani
 * @version 5.0
 */

public class UC5OOPSBannerApp {

    public static void main(String[] args) {

        // Declare and initialize banner lines in one statement
        String[] banner = {
            String.join(" ", "  *****  ", "  *****  ", " ******  ", " ******  "),
            String.join(" ", " *     * ", " *     * ", " *     * ", " *       "),
            String.join(" ", "*       *", "*       *", " *     * ", "*        "),
            String.join(" ", "*       *", "*       *", " ******  ", " *****   "),
            String.join(" ", "*       *", "*       *", " *       ", "      *  "),
            String.join(" ", " *     * ", " *     * ", " *       ", "      *  "),
            String.join(" ", "  *****  ", "  *****  ", " *       ", " *****   ")
        };

        // Print banner using loop
        for (String line : banner) {
            System.out.println(line);
        }
    }
}