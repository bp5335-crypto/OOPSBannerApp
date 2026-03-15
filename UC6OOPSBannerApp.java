/**
 * OOPSBannerApp
 *
 * UC6: Refactor Banner Logic into Functions
 * Generates banner patterns for O, P, and S using helper methods
 *
 * @author Brahmani
 * @version 6.0
 */

public class UC6OOPSBannerApp {

    public static void main(String[] args) {

        String[] o = getOPattern();
        String[] p = getPPattern();
        String[] s = getSPattern();

        // Loop through 7 lines to print O O P S
        for (int i = 0; i < 7; i++) {
            String line = String.join(" ",
                    o[i],
                    o[i],
                    p[i],
                    s[i]
            );
            System.out.println(line);
        }
    }

    // Method to generate pattern for letter O
    public static String[] getOPattern() {
        return new String[]{
                "  *****  ",
                " *     * ",
                "*       *",
                "*       *",
                "*       *",
                " *     * ",
                "  *****  "
        };
    }

    // Method to generate pattern for letter P
    public static String[] getPPattern() {
        return new String[]{
                " ******  ",
                " *     * ",
                " *     * ",
                " ******  ",
                " *       ",
                " *       ",
                " *       "
        };
    }

    // Method to generate pattern for letter S
    public static String[] getSPattern() {
        return new String[]{
                " ******  ",
                " *       ",
                " *       ",
                " *****   ",
                "      *  ",
                "      *  ",
                " ******  "
        };
    }
}