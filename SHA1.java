import java.security.MessageDigest;
import java.util.Scanner;
class SHA1 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Text: ");
        String s = sc.nextLine();
        MessageDigest md = MessageDigest.getInstance("SHA-1");
        byte[] b = md.digest(s.getBytes());
        for(byte x : b)
            System.out.printf("%02x", x);
    }
}