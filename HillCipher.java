import java.util.*;

public class HillCipher {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the plain text:");

        String msg = sc.nextLine().replace(" ", "").toUpperCase();

        System.out.println("Enter the key text:");

        String key = sc.nextLine();

        int n = (int) Math.sqrt(key.length());

        int[][] k = new int[n][n];

        int x = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                k[i][j] = key.charAt(x++) - 'A';
            }
        }

        while (msg.length() % n != 0)
            msg += 'X';

        String enc = "";

        // Encryption
        for (int z = 0; z < msg.length(); z += n) {
            for (int i = 0; i < n; i++) {
                int sum = 0;
                for (int j = 0; j < n; j++) {
                    sum += k[i][j] * (msg.charAt(z + j) - 'A');
                }
                enc += (char) (sum % 26 + 'A');
            }
        }

        System.out.print("Encryption: " + enc);
    }

}
