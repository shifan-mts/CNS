public class RSA {
 public static void main(String[] args) {
 int p=3,q=11;
 int n=p*q;
 int e=7,d=3;
 int msg=5;
 int enc=(int)Math.pow(msg,e)%n;
 int dec=(int)Math.pow(enc,d)%n;
 System.out.println("Encrypted : "+enc);
 System.out.println("Decrypted : "+dec);
 }
}