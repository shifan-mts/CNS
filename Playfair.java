import java.util.*;

public class Playfair {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String key = "MONARCHY";

        String text = "BALLOON";

        char[][] m = {
            {'M', 'O', 'N', 'A', 'R'},
            {'C', 'H', 'Y', 'B', 'D'},
            {'E', 'F', 'G', 'I', 'K'},
            {'L', 'P', 'Q', 'S', 'T'},
            {'U', 'V', 'W', 'X', 'Z'}
        };

        text = text.replace("J", "I");

        String p = "";

        for (int i = 0; i < text.length(); i += 2) {
            char a = text.charAt(i);
            char b = (i + 1 < text.length()) ? text.charAt(i + 1) : 'X';

            if (a == b) {
                p += a + "X";
                i--;
            } else {
                p += "" + a + b;
            }
        }

        String enc = "";

        for (int i = 0; i < p.length(); i += 2) {
            char a = p.charAt(i);
            char b = p.charAt(i + 1);

            int r1 = 0, c1 = 0, r2 = 0, c2 = 0;

            for (int r = 0; r < 5; r++)
                for (int c = 0; c < 5; c++) {
                    if (m[r][c] == a) { r1 = r; c1 = c; }
                    if (m[r][c] == b) { r2 = r; c2 = c; }
                }

            // Same Row
            if (r1 == r2) {
                enc += m[r1][(c1 + 1) % 5];
                enc += m[r2][(c2 + 1) % 5];
            }
            // Same Column
            else if (c1 == c2) {
                enc += m[(r1 + 1) % 5][c1];
                enc += m[(r2 + 1) % 5][c2];
            }
            // Rectangle Rule
            else {
                enc += m[r1][c2];
                enc += m[r2][c1];
            }
        }

        System.out.println("Encrypted : " + enc);
    }

}
