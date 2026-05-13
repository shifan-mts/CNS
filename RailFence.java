import java.util.*;

public class RailFence {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Text : ");

        String text = sc.nextLine().replace(" ", "");

        String r1 = "", r2 = "";

        for (int i = 0; i < text.length(); i++) {
            if (i % 2 == 0)
                r1 += text.charAt(i);
            else
                r2 += text.charAt(i);
        }

        String enc = r1 + r2;

        System.out.println("Encrypted : " + enc);

        // Decryption
        int mid = (enc.length() + 1) / 2;

        r1 = enc.substring(0, mid);
        r2 = enc.substring(mid);

        String dec = "";

        for (int i = 0; i < mid; i++) {
            dec += r1.charAt(i);
            if (i < r2.length())
                dec += r2.charAt(i);
        }

        System.out.println("Decrypted : " + dec);
    }

}
