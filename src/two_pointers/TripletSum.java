package two_pointers;

import java.util.ArrayList;
import java.util.Arrays;

public class TripletSum {

    /**
     *
     * Находит сумму трех элементов, соответсвующую условию target
     * Работаем с двумя указателями, сложность O(n^2)
     * Сперва сортируем массив по возрастанию
     * Берем iтый элемент массива и дальше ищем по нему разность (target - sortedNums[i])
     * Данная разность будет для типичного решения двумя указателями twoSum полем target
     * Передаем туда массив из оставшихся элементов без sortedNums[i] - rest
     *
     * Доп проверки на дубли
     * Если текущий элемент равен с предыдущим - пропускаем
     * Избегаем нулей - 0, это разделитель
     *
     * @param nums
     * @param target
     * @return triplets
     */
    public static int[][] tripletSum(int[] nums, int target) {
        var triplets = new ArrayList<int[]>();
        var sortedNums = Arrays.stream(nums).sorted().toArray();

        for (int i = 0; i < nums.length; i++) {
            if(i > 0 && sortedNums[i] == sortedNums[i-1]) continue;
            if(sortedNums[i] > 0) break;

            var rest = Arrays.copyOfRange(sortedNums, i + 1, sortedNums.length);
            var pairs = SortedTwoSum.sortedTwoSumReturnsValues(rest, target - sortedNums[i]);

            if(pairs.length != 0)
                triplets.add(new int[]{sortedNums[i], pairs[0], pairs[1]});
        }
        return triplets.toArray(int[][]::new);
    }
}
