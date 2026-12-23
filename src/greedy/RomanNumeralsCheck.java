package greedy;

public class RomanNumeralsCheck {

    public static void main(String[] args) {
        check(1, "I");
        check(3, "III");
        check(4, "IV");
        check(9, "IX");
        check(40, "XL");
        check(90, "XC");
        check(400, "CD");
        check(900, "CM");
        check(58, "LVIII");
        check(1994, "MCMXCIV");
        check(3999, "MMMCMXCIX");

        checkInvalid(0);
        checkInvalid(-1);
        checkInvalid(4000);

        System.out.println("All RomanNumerals checks passed");
    }

    private static void check(int num, String expected) {
        var actual = RomanNumerals.intToRoman(num);
        if (!expected.equals(actual)) {
            throw new AssertionError(num + ": expected " + expected + " but was " + actual);
        }
    }

    private static void checkInvalid(int num) {
        try {
            RomanNumerals.intToRoman(num);
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError(num + ": expected IllegalArgumentException");
    }
}
