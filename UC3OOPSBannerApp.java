/**
 * OOPSBannerApp
 * 
 * UC3: Render OOPS banner using String.join() instead of + operator
 * 
 * @author Brahmani
 * @version 3.0
 */

public class UC3OOPSBannerApp {

    public static void main(String[] args) {

        System.out.println(String.join(" ",
                "  *****  ",
                "  *****  ",
                " ******  ",
                " ******  "));

        System.out.println(String.join(" ",
                " *     * ",
                " *     * ",
                " *     * ",
                " *      "));

        System.out.println(String.join(" ",
                "*       *",
                "*       *",
                " *     * ",
                "*       "));

        System.out.println(String.join(" ",
                "*       *",
                "*       *",
                " ******  ",
                " *****   "));

        System.out.println(String.join(" ",
                "*       *",
                "*       *",
                " *       ",
                "      *  "));

        System.out.println(String.join(" ",
                " *     * ",
                " *     * ",
                " *       ",
                "      *  "));

        System.out.println(String.join(" ",
                "  *****  ",
                "  *****  ",
                " *       ",
                " *****   "));
    }
}