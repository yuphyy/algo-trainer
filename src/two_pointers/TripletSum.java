package two_pointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;

public class TripletSum {

    /*
     * Находит все уникальные тройки элементов, сумма которых равна target
     * Сложность O(n^2)
     * Сперва сортируем массив по возрастанию
     * Берем i-тый элемент массива и дальше ищем двумя указателями пару (left, right)
     * в остатке массива с суммой target - sortedNums[i]
     *
     * Доп проверки на дубли
     * Если текущий элемент равен предыдущему - пропускаем его
     * После найденной тройки пропускаем одинаковые значения left и right,
     * чтобы не добавить ту же тройку повторно
     */
    public static int[][] tripletSum(int[] nums, int target) {
        var triplets = new ArrayList<int[]>();
        var sortedNums = Arrays.stream(nums).sorted().toArray();

        for (int i = 0; i < sortedNums.length - 2; i++) {
            if(i > 0 && sortedNums[i] == sortedNums[i-1]) continue;
            // три наименьших оставшихся элемента в сумме уже больше target - дальше искать нечего
            if((long) sortedNums[i] * 3 > target) break;

            var left = i + 1;
            var right = sortedNums.length - 1;

            while (left < right) {
                var sum = (long) sortedNums[i] + sortedNums[left] + sortedNums[right];

                if (sum > target) {
                    right--;
                } else if (sum < target) {
                    left++;
                } else {
                    triplets.add(new int[]{sortedNums[i], sortedNums[left], sortedNums[right]});

                    while (left < right && sortedNums[left] == sortedNums[left + 1]) left++;
                    while (left < right && sortedNums[right] == sortedNums[right - 1]) right--;

                    left++;
                    right--;
                }
            }
        }
        return triplets.toArray(int[][]::new);
    }

    /**
     * Returns every unique triplet of values of three <em>different</em> elements of {@code nums} whose
     * sum equals {@code target}, without sorting the input array. The input array is not modified.
     *
     * <p>Time complexity is O(n^2): one pass builds a map "value -> number of occurrences", then every
     * pair of indices {@code i < j} is checked with a single O(1) lookup for the third value. Extra
     * space is O(n + r), where {@code n} is the length of {@code nums} and {@code r} is the number of
     * triplets found.
     *
     * <p>Every returned triplet is ordered by ascending value, and the triplets appear in the order in
     * which they were first found, which is not the lexicographic order produced by
     * {@link #tripletSum(int[], int)}.
     *
     * @param nums   source array, left untouched; may be empty or contain duplicates
     * @param target required sum of the three values; sums are computed in {@code long}, so values near
     *               {@link Integer#MIN_VALUE} / {@link Integer#MAX_VALUE} do not overflow
     * @return found triplets in discovery order, each one ascending; an empty array when there is none
     */
    public static int[][] tripletSumWithoutSorting(int[] nums, int target) {
        // значение -> сколько раз встречается: один проход, дальше наличие третьего значения
        // проверяется за O(1), и массив внутри цикла по парам больше не нужен
        var counts = new HashMap<Integer, Integer>();
        for (var num : nums) {
            counts.merge(num, 1, Integer::sum);
        }

        var triplets = new LinkedHashSet<Triplet>();
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                // третье значение считаем в long: target - nums[i] - nums[j] может не влезть в int
                var complement = (long) target - nums[i] - nums[j];
                if (complement < Integer.MIN_VALUE || complement > Integer.MAX_VALUE) continue;

                var c = (int) complement;
                // позиции i и j уже заняты парой; если c совпадает со значением на одной из них,
                // то нужна ещё одна копия того же значения, то есть needed = 1 + число совпадений.
                // Так формула не даёт взять один и тот же элемент массива дважды
                var needed = 1 + (c == nums[i] ? 1 : 0) + (c == nums[j] ? 1 : 0);
                if (counts.getOrDefault(c, 0) < needed) continue;

                // все три значения известны; тройка приводится к каноническому виду (по возрастанию),
                // иначе {1,0,2} и {0,1,2} были бы для множества разными тройками.
                // Порядок получаем без сортировки: min, max и среднее через сумму в long
                var min = Math.min(nums[i], Math.min(nums[j], c));
                var max = Math.max(nums[i], Math.max(nums[j], c));
                var mid = (int) ((long) nums[i] + nums[j] + c - min - max);

                // одна и та же тройка находится через разные пары, поэтому кладём её в множество:
                // повторы по значениям и по парам убираются, порядок обнаружения сохраняется
                triplets.add(new Triplet(min, mid, max));
            }
        }

        return triplets.stream().map(t -> new int[]{t.a(), t.b(), t.c()}).toArray(int[][]::new);
    }

    /** Triplet of values in canonical form (a &lt;= b &lt;= c): the set key, without boxing into a List. */
    private record Triplet(int a, int b, int c) {}
}
