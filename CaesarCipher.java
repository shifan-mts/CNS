import java.util.*;

public class CaesarCipher {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the plain text:");

        String plainText = sc.nextLine().toUpperCase();

        System.out.println("Enter the key:");

        int key = sc.nextInt();

        String enc = "";

        String dec = "";

        // Encryption
        for (char c : plainText.toCharArray()) {
            if (c == ' ') {
                enc += " ";
            } else {
                enc += (char) ((c - 'A' + key) % 26 + 'A');
            }
        }

        // Decryption
        for (char c : enc.toCharArray()) {
            if (c == ' ') {
                dec += " ";
            } else {
                dec += (char) ((c - 'A' - key + 26) % 26 + 'A');
            }
        }

        System.out.println("Encryption: " + enc);
        System.out.print("Decryption: " + dec);
    }

}
