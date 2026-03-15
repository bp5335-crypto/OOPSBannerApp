import java.util.HashMap;
import java.util.Map;

/**
 * UC8OOPSBannerApp
 * Demonstrates using HashMap to store character banner patterns
 * and render the word OOPS.
 *
 * @author Brahmani
 * @version 8.0
 */
public class UC8OOPSBannerApp {

    /**
     * Utility method to build character patterns
     * @return HashMap containing patterns for characters
     */
    public static Map<Character, String[]> buildCharacterPatterns() {

        Map<Character, String[]> patterns = new HashMap<>();

        patterns.put('O', new String[]{
                "  *****  ",
                " *     * ",
                "*       *",
                "*       *",
                "*       *",
                " *     * ",
                "  *****  "
        });

        patterns.put('P', new String[]{
                " ******  ",
                " *     * ",
                " *     * ",
                " ******  ",
                " *       ",
                " *       ",
                " *       "
        });

        patterns.put('S', new String[]{
                " ******  ",
                " *       ",
                " *       ",
                " *****   ",
                "      *  ",
                "      *  ",
                " ******  "
        });

        return patterns;
    }

    /**
     * Method to render banner word
     * @param word message to display
     * @param patterns character pattern map
     */
    public static void renderBanner(String word, Map<Character, String[]> patterns) {

        for (int row = 0; row < 7; row++) {

            StringBuilder line = new StringBuilder();

            for (char ch : word.toCharArray()) {

                String[] pattern = patterns.get(ch);

                if (pattern != null) {
                    line.append(pattern[row]).append(" ");
                }
            }

            System.out.println(line);
        }
    }

    /**
     * Main Method
     */
    public static void main(String[] args) {

        Map<Character, String[]> patterns = buildCharacterPatterns();

        String message = "OOPS";

        renderBanner(message, patterns);
    }
}