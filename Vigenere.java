import java.util.*;

public class Vigenere {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the text: ");

        String text = sc.nextLine();

        System.out.println("Enter Key: ");

        String Key = sc.nextLine();

        String eng = "";

        for (int i = 0; i < text.length(); i++) {
            int t = text.charAt(i) - 'A';
            int k = Key.charAt(Key.length() % 26) - 'A';
            eng += (char) (t + k) % 26 + 'A';
        }

        System.out.println("Encryption: " + eng);
    }

}
