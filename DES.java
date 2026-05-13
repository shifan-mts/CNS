import java.util.Scanner;

class DES {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter 8-bit Plaintext : ");
        String text = sc.next();

        System.out.print("Enter 4-bit Key : ");
        String key = sc.next();

        // Split plaintext into Left and Right
        String left = text.substring(0, 4);
        String right = text.substring(4, 8);

        String xor1 = "";
        String newRight = "";

        // XOR Right with Key
        for (int i = 0; i < 4; i++) {

            if (right.charAt(i) == key.charAt(i))
                xor1 += "0";
            else
                xor1 += "1";
        }

        // XOR Left with xor1 result
        for (int i = 0; i < 4; i++) {

            if (left.charAt(i) == xor1.charAt(i))
                newRight += "0";
            else
                newRight += "1";
        }

        // Output
        System.out.println("\nAfter 1st DES Round");
        System.out.println("Left  : " + right);
        System.out.println("Right : " + newRight);
    }
}