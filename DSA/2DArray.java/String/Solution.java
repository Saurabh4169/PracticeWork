import java.util.Scanner;

public class Solution {

    public static boolean isPalindrome(String s) {
        int n = s.length();

        for (int i = 0; i < s.length() / 2; i++) {
            if (s.charAt(i) != s.charAt(n - 1 - i)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        // Now you can directly call the method
        System.out.println(isPalindrome(input));

        sc.close();
    }
}
