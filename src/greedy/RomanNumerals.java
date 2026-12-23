package greedy;

public class RomanNumerals {

    private static final int[] VALUES = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
    private static final String[] SYMBOLS = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

    /**
     * Переведите целое число от 1 до 3999 включительно в каноническую римскую запись.
     * <table>
     *     <caption>Значения римских символов</caption>
     *     <tr><th>Символ</th><td>I</td><td>V</td><td>X</td><td>L</td><td>C</td><td>D</td><td>M</td></tr>
     *     <tr><th>Значение</th><td>1</td><td>5</td><td>10</td><td>50</td><td>100</td><td>500</td><td>1000</td></tr>
     * </table>
     *
     * <p>Записывайте тысячи, сотни, десятки и единицы по порядку, пропуская нулевые разряды.
     * В каждом разряде складывайте значения символов от большего к меньшему.
     * I, X, C и M можно повторять до трёх раз подряд, а V, L и D не повторяются.
     *
     * <p>Для цифр 4 и 9 в каждом разряде ставьте меньший символ перед большим,
     * чтобы вычесть его значение. Допустимы только IV (4), IX (9), XL (40), XC (90),
     * CD (400) и CM (900). Например, 58 записывается как LVIII, а 1994 как MCMXCIV.
     *
     * @param num целое число в десятичной записи
     * @return римская запись заглавными латинскими буквами
     * @throws IllegalArgumentException если num меньше 1 или больше 3999
     */
    public static String intToRoman(int num) {
        if (num < 1 || num > 3999) {
            throw new IllegalArgumentException("num must be in range [1, 3999], but was " + num);
        }

        var result = new StringBuilder();
        for (int i = 0; i < VALUES.length; i++) {
            while (num >= VALUES[i]) {
                result.append(SYMBOLS[i]);
                num -= VALUES[i];
            }
        }

        return result.toString();
    }
}
