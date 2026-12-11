import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String password = sc.nextLine();
        int left = 0;
        int right = password.length() - 1;
        boolean isPalindrome = true;
        while (left < right) {

            if (!Character.isLetterOrDigit(password.charAt(left))) {
                left++;
                continue;
            }
            if (!Character.isLetterOrDigit(password.charAt(right))) {
                right--;
                continue;
            }
            char ch1 = Character.toLowerCase(password.charAt(left));
            char ch2 = Character.toLowerCase(password.charAt(right));
            if (ch1 != ch2) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }
        System.out.println(isPalindrome);
    }
}
