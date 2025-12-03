// Run this code online: https://compiliz.com/online-java-compiler
import java.util.*;
public class PalindromeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String rs = new StringBuilder(s).reverse().toString();
        System.out.println(s.equals(rs));
    }
}
