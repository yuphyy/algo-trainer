package two_pointers;

public class Palindrom {


    public static boolean isPalindrom(String s) {

        if(s == null) return false;

        s = s.toLowerCase();

        var left = 0;
        var right = s.length() - 1;


        while (left < right) {

            var charLeft = s.charAt(left);
            var charRight = s.charAt(right);

            if(!Character.isLetterOrDigit(charLeft)) {
                left++;
            } else if (!Character.isLetterOrDigit(charRight)) {
                right--;
            } else {
                if(charLeft != charRight) return false;
                left++;
                right--;
            }
        }
        return true;
    }
}
