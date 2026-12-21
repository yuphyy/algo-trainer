package two_pointers;

import java.util.ArrayList;
import java.util.Arrays;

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
}
