/**
 * OOPSBannerApp
 *
 * UC4: Render OOPS banner using String Array and Loop
 *
 * @author Brahmani
 * @version 4.0
 */

public class UC4OOPSBannerApp {

    public static void main(String[] args) {

        // Create String array to store banner lines
        String[] banner = new String[7];

        banner[0] = String.join(" ",
                "  *****  ",
                "  *****  ",
                " ******  ",
                " ******  ");

        banner[1] = String.join(" ",
                " *     * ",
                " *     * ",
                " *     * ",
                " *      ");

        banner[2] = String.join(" ",
                "*       *",
                "*       *",
                " *     * ",
                "*       ");

        banner[3] = String.join(" ",
                "*       *",
                "*       *",
                " ******  ",
                " *****   ");

        banner[4] = String.join(" ",
                "*       *",
                "*       *",
                " *       ",
                "      *  ");

        banner[5] = String.join(" ",
                " *     * ",
                " *     * ",
                " *       ",
                "      *  ");

        banner[6] = String.join(" ",
                "  *****  ",
                "  *****  ",
                " *       ",
                " *****   ");

        // Loop to print banner lines
        for (String line : banner) {
            System.out.println(line);
        }
    }
}