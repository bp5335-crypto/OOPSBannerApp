/**
 * UC7OOPSBannerApp
 * Demonstrates storing character patterns using a CharacterPatternMap class
 * and displaying OOPS banner
 * 
 * @author Brahmani
 * @version 7.0
 */

public class UC7OOPSBannerApp {

    static class CharacterPatternMap {

        private char character;
        private String[] pattern;

        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public char getCharacter() {
            return character;
        }

        public String[] getPattern() {
            return pattern;
        }
    }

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

    public static void main(String[] args) {

        CharacterPatternMap[] patterns = {
                new CharacterPatternMap('O', getOPattern()),
                new CharacterPatternMap('P', getPPattern()),
                new CharacterPatternMap('S', getSPattern())
        };

        String[] word = {"O", "O", "P", "S"};

        for (int i = 0; i < 7; i++) {

            StringBuilder line = new StringBuilder();

            for (String ch : word) {
                for (CharacterPatternMap map : patterns) {
                    if (map.getCharacter() == ch.charAt(0)) {
                        line.append(map.getPattern()[i]).append(" ");
                    }
                }
            }

            System.out.println(line);
        }
    }
}