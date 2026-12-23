import hash_tables.Sudoku;
import hash_tables.TwoSum;
import linked_list.LinkedListTasks;
import linked_list.ListNode;
import sliding_window.SubArrayTasks;
import two_pointers.LargestContainer;
import two_pointers.Palindrom;
import two_pointers.SortedTwoSum;
import two_pointers.TripletSum;

import java.util.Arrays;
import java.util.Random;

/** Scratch verification of the review fixes + regression of untouched algorithms. Not part of the project. */
public class ReviewCheck {

    static int failures = 0;

    static void check(String name, Object expected, Object actual) {
        boolean ok;
        if (expected instanceof int[] e && actual instanceof int[] a) ok = Arrays.equals(e, a);
        else if (expected instanceof int[][] e && actual instanceof int[][] a) ok = Arrays.deepEquals(e, a);
        else ok = expected.equals(actual);
        if (ok) System.out.println("ok   " + name);
        else { failures++; System.out.println("FAIL " + name + ": expected " + s(expected) + " but was " + s(actual)); }
    }

    static String s(Object o) {
        if (o instanceof int[] a) return Arrays.toString(a);
        if (o instanceof int[][] b) return Arrays.deepToString(b);
        return String.valueOf(o);
    }

    static void checkThrows(String name, Class<? extends Throwable> type, Runnable r) {
        try {
            r.run();
            failures++;
            System.out.println("FAIL " + name + ": expected " + type.getSimpleName() + " but nothing was thrown");
        } catch (Throwable t) {
            if (type.isInstance(t)) System.out.println("ok   " + name);
            else { failures++; System.out.println("FAIL " + name + ": expected " + type.getSimpleName() + " but was " + t); }
        }
    }

    static int[][] board(String... rows) {
        var b = new int[rows.length][];
        for (int i = 0; i < rows.length; i++) {
            b[i] = Arrays.stream(rows[i].split(" ")).mapToInt(Integer::parseInt).toArray();
        }
        return b;
    }

    /** True when every given digit of {@code puzzle} stands in the same cell of {@code solution}. */
    static boolean cluesKept(int[][] puzzle, int[][] solution) {
        if (solution.length != puzzle.length) return false;
        for (int i = 0; i < puzzle.length; i++) {
            for (int j = 0; j < puzzle[i].length; j++) {
                if (puzzle[i][j] != 0 && puzzle[i][j] != solution[i][j]) return false;
            }
        }
        return true;
    }

    static ListNode list(int... vals) {
        ListNode head = null;
        for (int i = vals.length - 1; i >= 0; i--) head = new ListNode(vals[i], head);
        return head;
    }

    /**
     * Lexicographically sorted copy of a triplet list, so that comparisons ignore the order in which
     * the triplets were found (the unsorted-based method returns them in discovery order).
     */
    static int[][] sortedTriplets(int[][] triplets) {
        var copy = Arrays.stream(triplets).map(int[]::clone).toArray(int[][]::new);
        Arrays.sort(copy, Arrays::compare);
        return copy;
    }

    /** True when every triplet is ordered by ascending value. */
    static boolean allAscending(int[][] triplets) {
        for (var t : triplets) {
            if (t.length != 3 || t[0] > t[1] || t[1] > t[2]) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("== maxSumOfSubArray (fixed) ==");
        check("[2,1,5,1,3,2] k=3", 9, SubArrayTasks.maxSumOfSubArray(new int[]{2, 1, 5, 1, 3, 2}, 3));
        check("[1,2,3] k=3 (k == length)", 6, SubArrayTasks.maxSumOfSubArray(new int[]{1, 2, 3}, 3));
        check("[-5,-2,-9] k=2 (all negative)", -7, SubArrayTasks.maxSumOfSubArray(new int[]{-5, -2, -9}, 2));
        check("[4] k=1", 4, SubArrayTasks.maxSumOfSubArray(new int[]{4}, 1));
        check("[-1,-2] k=1", -1, SubArrayTasks.maxSumOfSubArray(new int[]{-1, -2}, 1));
        checkThrows("k=0", IllegalArgumentException.class, () -> SubArrayTasks.maxSumOfSubArray(new int[]{1, 2}, 0));
        checkThrows("k > length", IllegalArgumentException.class, () -> SubArrayTasks.maxSumOfSubArray(new int[]{1, 2}, 3));

        System.out.println("== minSubArrayLen (fixed) ==");
        check("[2,3,1,2,4,3] t=7", 2, SubArrayTasks.minSubArrayLen(new int[]{2, 3, 1, 2, 4, 3}, 7));
        check("[1,4,4] t=4", 1, SubArrayTasks.minSubArrayLen(new int[]{1, 4, 4}, 4));
        check("[1,1] t=5 (no answer -> 0)", 0, SubArrayTasks.minSubArrayLen(new int[]{1, 1}, 5));
        check("[] t=1", 0, SubArrayTasks.minSubArrayLen(new int[]{}, 1));
        check("[1,2,3,4] t=10 (whole array)", 4, SubArrayTasks.minSubArrayLen(new int[]{1, 2, 3, 4}, 10));
        check("[1,2,3,4] t=11 (no answer)", 0, SubArrayTasks.minSubArrayLen(new int[]{1, 2, 3, 4}, 11));
        checkThrows("t=0", IllegalArgumentException.class, () -> SubArrayTasks.minSubArrayLen(new int[]{1}, 0));

        System.out.println("== lengthOfLongestSubstring (regression) ==");
        check("abcabcbb", 3, SubArrayTasks.lengthOfLongestSubstring("abcabcbb"));
        check("bbbbb", 1, SubArrayTasks.lengthOfLongestSubstring("bbbbb"));
        check("pwwkew", 3, SubArrayTasks.lengthOfLongestSubstring("pwwkew"));
        check("''", 0, SubArrayTasks.lengthOfLongestSubstring(""));

        System.out.println("== SortedTwoSum (fixed) ==");
        check("values [1,2,3,4] t=6", new int[]{2, 4}, SortedTwoSum.sortedTwoSumReturnsValues(new int[]{1, 2, 3, 4}, 6));
        check("values [2] t=4 (one element twice -> none)", new int[]{}, SortedTwoSum.sortedTwoSumReturnsValues(new int[]{2}, 4));
        check("values [2,2] t=4", new int[]{2, 2}, SortedTwoSum.sortedTwoSumReturnsValues(new int[]{2, 2}, 4));
        check("values [] t=0", new int[]{}, SortedTwoSum.sortedTwoSumReturnsValues(new int[]{}, 0));
        check("values [-3,1,2,4] t=-1", new int[]{-3, 2}, SortedTwoSum.sortedTwoSumReturnsValues(new int[]{-3, 1, 2, 4}, -1));
        check("indexes [1,2,3,4] t=6", new int[]{1, 3}, SortedTwoSum.sortedTwoSumReturnsIndexes(new int[]{1, 2, 3, 4}, 6));
        check("indexes [2] t=4", new int[]{}, SortedTwoSum.sortedTwoSumReturnsIndexes(new int[]{2}, 4));
        check("indexes [2,2] t=4", new int[]{0, 1}, SortedTwoSum.sortedTwoSumReturnsIndexes(new int[]{2, 2}, 4));

        System.out.println("== TripletSum (fixed) ==");
        check("[-1,0,1,2,-1,-4] t=0", new int[][]{{-1, -1, 2}, {-1, 0, 1}}, TripletSum.tripletSum(new int[]{-1, 0, 1, 2, -1, -4}, 0));
        check("[1,2,3] t=6 (non-zero target)", new int[][]{{1, 2, 3}}, TripletSum.tripletSum(new int[]{1, 2, 3}, 6));
        check("[-2,0,0,2,2] t=0", new int[][]{{-2, 0, 2}}, TripletSum.tripletSum(new int[]{-2, 0, 0, 2, 2}, 0));
        check("[0,0,0,0] t=0", new int[][]{{0, 0, 0}}, TripletSum.tripletSum(new int[]{0, 0, 0, 0}, 0));
        check("[0,3] t=6 (element twice -> none)", new int[][]{}, TripletSum.tripletSum(new int[]{0, 3}, 6));
        check("[1,2] t=3", new int[][]{}, TripletSum.tripletSum(new int[]{1, 2}, 3));
        check("[] t=0", new int[][]{}, TripletSum.tripletSum(new int[]{}, 0));
        check("[-1,0,1,2,-1,-4] t=3", new int[][]{{0, 1, 2}}, TripletSum.tripletSum(new int[]{-1, 0, 1, 2, -1, -4}, 3));
        check("[-4,-1,-1,0,1,2] t=-5", new int[][]{{-4, -1, 0}}, TripletSum.tripletSum(new int[]{-4, -1, -1, 0, 1, 2}, -5));
        check("[MAX,MAX,1,0] t=MAX (overflow)", new int[][]{}, TripletSum.tripletSum(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, 1, 0}, Integer.MAX_VALUE));

        System.out.println("== TripletSum without sorting ==");
        // пустые результаты; sortedTriplets снимает зависимость проверки от порядка троек
        check("no sort [] t=0", new int[][]{}, sortedTriplets(TripletSum.tripletSumWithoutSorting(new int[]{}, 0)));
        check("no sort [1,2] t=3", new int[][]{}, sortedTriplets(TripletSum.tripletSumWithoutSorting(new int[]{1, 2}, 3)));
        check("no sort [0,3] t=6 (element twice -> none)", new int[][]{}, sortedTriplets(TripletSum.tripletSumWithoutSorting(new int[]{0, 3}, 6)));
        check("no sort [1,1] t=3", new int[][]{}, sortedTriplets(TripletSum.tripletSumWithoutSorting(new int[]{1, 1}, 3)));
        check("no sort [2,2,2] t=7", new int[][]{}, sortedTriplets(TripletSum.tripletSumWithoutSorting(new int[]{2, 2, 2}, 7)));
        check("no sort [1,2,4] t=6 (element twice -> none)", new int[][]{}, sortedTriplets(TripletSum.tripletSumWithoutSorting(new int[]{1, 2, 4}, 6)));
        check("no sort [0,0,0,0,0] t=1", new int[][]{}, sortedTriplets(TripletSum.tripletSumWithoutSorting(new int[]{0, 0, 0, 0, 0}, 1)));
        check("no sort [MAX,MAX,1,0] t=MAX (overflow)", new int[][]{},
                sortedTriplets(TripletSum.tripletSumWithoutSorting(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, 1, 0}, Integer.MAX_VALUE)));
        check("no sort [MIN,MIN,-1,0] t=MIN (overflow)", new int[][]{},
                sortedTriplets(TripletSum.tripletSumWithoutSorting(new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE, -1, 0}, Integer.MIN_VALUE)));

        // непустые результаты
        check("no sort [-1,0,1,2,-1,-4] t=0", new int[][]{{-1, -1, 2}, {-1, 0, 1}},
                sortedTriplets(TripletSum.tripletSumWithoutSorting(new int[]{-1, 0, 1, 2, -1, -4}, 0)));
        check("no sort [1,2,3] t=6", new int[][]{{1, 2, 3}},
                sortedTriplets(TripletSum.tripletSumWithoutSorting(new int[]{1, 2, 3}, 6)));
        check("no sort [-2,0,0,2,2] t=0", new int[][]{{-2, 0, 2}},
                sortedTriplets(TripletSum.tripletSumWithoutSorting(new int[]{-2, 0, 0, 2, 2}, 0)));
        check("no sort [0,0,0,0] t=0", new int[][]{{0, 0, 0}},
                sortedTriplets(TripletSum.tripletSumWithoutSorting(new int[]{0, 0, 0, 0}, 0)));
        check("no sort [-1,0,1,2,-1,-4] t=3", new int[][]{{0, 1, 2}},
                sortedTriplets(TripletSum.tripletSumWithoutSorting(new int[]{-1, 0, 1, 2, -1, -4}, 3)));
        check("no sort [-4,-1,-1,0,1,2] t=-5", new int[][]{{-4, -1, 0}},
                sortedTriplets(TripletSum.tripletSumWithoutSorting(new int[]{-4, -1, -1, 0, 1, 2}, -5)));
        check("no sort [1,1,1,1] t=3", new int[][]{{1, 1, 1}},
                sortedTriplets(TripletSum.tripletSumWithoutSorting(new int[]{1, 1, 1, 1}, 3)));
        check("no sort [1,-1,1,-1,0,0] t=0 (duplicates give no extra triplets)", new int[][]{{-1, 0, 1}},
                sortedTriplets(TripletSum.tripletSumWithoutSorting(new int[]{1, -1, 1, -1, 0, 0}, 0)));
        check("no sort [-1,-1,-1,2,2,2,0,0,0] t=0", new int[][]{{-1, -1, 2}, {0, 0, 0}},
                sortedTriplets(TripletSum.tripletSumWithoutSorting(new int[]{-1, -1, -1, 2, 2, 2, 0, 0, 0}, 0)));
        check("no sort [-5,-4,-3,-2,-1] t=-12", new int[][]{{-5, -4, -3}},
                sortedTriplets(TripletSum.tripletSumWithoutSorting(new int[]{-5, -4, -3, -2, -1}, -12)));
        check("no sort [3,3,-6] t=0", new int[][]{{-6, 3, 3}},
                sortedTriplets(TripletSum.tripletSumWithoutSorting(new int[]{3, 3, -6}, 0)));
        check("no sort [1,1,1] t=3", new int[][]{{1, 1, 1}},
                sortedTriplets(TripletSum.tripletSumWithoutSorting(new int[]{1, 1, 1}, 3)));
        check("no sort [-4,-1,0,1,2,-1] t=-5 (shuffled)", new int[][]{{-4, -1, 0}},
                sortedTriplets(TripletSum.tripletSumWithoutSorting(new int[]{-4, -1, 0, 1, 2, -1}, -5)));

        // каждая тройка по возрастанию + входной массив не изменён
        var shuffledInput = new int[]{-1, 0, 1, 2, -1, -4};
        var shuffledCopy = shuffledInput.clone();
        var shuffledResult = TripletSum.tripletSumWithoutSorting(shuffledInput, 0);
        check("no sort -> every triplet ascending", true, allAscending(shuffledResult));
        check("no sort -> input array not modified", true, Arrays.equals(shuffledCopy, shuffledInput));

        // перекрёстная проверка со сорт-версией: результаты должны совпадать, порядок игнорируется
        var random = new Random(20261222L);
        var crossOk = true;
        var crossCase = "";
        for (int k = 0; k < 20_000; k++) {
            var arr = new int[random.nextInt(9)];
            for (int i = 0; i < arr.length; i++) arr[i] = random.nextInt(11) - 5;
            var t = random.nextInt(13) - 6;
            var expected = sortedTriplets(TripletSum.tripletSum(arr, t));
            var actual = sortedTriplets(TripletSum.tripletSumWithoutSorting(arr, t));
            if (!Arrays.deepEquals(expected, actual)) {
                crossOk = false;
                crossCase = Arrays.toString(arr) + " t=" + t + ": expected " + Arrays.deepToString(expected)
                        + " but was " + Arrays.deepToString(actual);
                break;
            }
        }
        if (!crossOk) System.out.println("     first mismatch in 20000 random arrays: " + crossCase);
        check("no sort matches tripletSum on 20000 random arrays", true, crossOk);

        System.out.println("== Sudoku (fixed) ==");
        String[] valid = {
                "5 3 0 0 7 0 0 0 0",
                "6 0 0 1 9 5 0 0 0",
                "0 9 8 0 0 0 0 6 0",
                "8 0 0 0 6 0 0 0 3",
                "4 0 0 8 0 3 0 0 1",
                "7 0 0 0 2 0 0 0 6",
                "0 6 0 0 0 0 2 8 0",
                "0 0 0 4 1 9 0 0 5",
                "0 0 0 0 8 0 0 7 9"};
        check("valid board", true, Sudoku.isSudokuValid(board(valid)));
        var outOfRange = board(valid);
        outOfRange[0][0] = 15;
        check("value 15 -> invalid", false, Sudoku.isSudokuValid(outOfRange));
        var negative = board(valid);
        negative[0][0] = -5;
        check("value -5 -> invalid", false, Sudoku.isSudokuValid(negative));
        var rowDup = board(valid);
        rowDup[0][2] = 5;
        check("row duplicate -> invalid", false, Sudoku.isSudokuValid(rowDup));
        var boxDup = board(valid);
        boxDup[2][2] = 5;
        check("box duplicate -> invalid", false, Sudoku.isSudokuValid(boxDup));
        check("4x4 valid", true, Sudoku.isSudokuValid(board("1 2 0 4", "0 0 1 0", "0 1 0 0", "4 0 2 0")));

        System.out.println("== Sudoku.solveSudoku ==");
        var solved = board(
                "5 3 4 6 7 8 9 1 2",
                "6 7 2 1 9 5 3 4 8",
                "1 9 8 3 4 2 5 6 7",
                "8 5 9 7 6 1 4 2 3",
                "4 2 6 8 5 3 7 9 1",
                "7 1 3 9 2 4 8 5 6",
                "9 6 1 5 3 7 2 8 4",
                "2 8 7 4 1 9 6 3 5",
                "3 4 5 2 8 6 1 7 9");
        check("already solved board -> same board", solved, Sudoku.solveSudoku(solved));
        check("easy board -> known solution", solved, Sudoku.solveSudoku(board(valid)));

        var inkala = board(
                "8 0 0 0 0 0 0 0 0",
                "0 0 3 6 0 0 0 0 0",
                "0 7 0 0 9 0 2 0 0",
                "0 5 0 0 0 7 0 0 0",
                "0 0 0 0 4 5 7 0 0",
                "0 0 0 1 0 0 0 3 0",
                "0 0 1 0 0 0 0 6 8",
                "0 0 8 5 0 0 0 1 0",
                "0 9 0 0 0 0 4 0 0");
        var inkalaStart = System.nanoTime();
        var inkalaSolution = Sudoku.solveSudoku(inkala);
        var inkalaMillis = (System.nanoTime() - inkalaStart) / 1_000_000;
        check("hardest board (Inkala) -> solved", true, inkalaSolution.length == 9);
        check("hardest board (Inkala) -> valid solution", true,
                inkalaSolution.length == 9 && Sudoku.isSudokuValid(inkalaSolution));
        check("hardest board (Inkala) -> clues kept", true, cluesKept(inkala, inkalaSolution));
        check("hardest board (Inkala) solved in < 2s", true, inkalaMillis < 2000);

        check("4x4 board -> solution",
                board("1 2 3 4", "3 4 1 2", "2 1 4 3", "4 3 2 1"),
                Sudoku.solveSudoku(board("1 2 0 4", "0 0 1 0", "0 1 0 0", "4 0 2 0")));

        var emptySolution = Sudoku.solveSudoku(new int[9][9]);
        check("empty 9x9 board -> some valid board", true,
                emptySolution.length == 9 && Sudoku.isSudokuValid(emptySolution));

        var conflicting = board(valid);
        conflicting[0][2] = 5;
        check("conflicting clues -> no solution", new int[0][0], Sudoku.solveSudoku(conflicting));

        var unsolvable = board(
                "1 2 3 4 5 6 7 8 9",
                "4 5 6 7 8 9 1 2 0",
                "0 0 0 0 0 0 0 0 3",
                "0 0 0 0 0 0 0 0 0",
                "0 0 0 0 0 0 0 0 0",
                "0 0 0 0 0 0 0 0 0",
                "0 0 0 0 0 0 0 0 0",
                "0 0 0 0 0 0 0 0 0",
                "0 0 0 0 0 0 0 0 0");
        check("unsolvable board -> valid shape", true, Sudoku.isSudokuValid(unsolvable));
        check("unsolvable board -> no solution", new int[0][0], Sudoku.solveSudoku(unsolvable));

        var untouched = board(valid);
        var untouchedCopy = Arrays.stream(untouched).map(int[]::clone).toArray(int[][]::new);
        Sudoku.solveSudoku(untouched);
        check("input board not modified", true, Arrays.deepEquals(untouchedCopy, untouched));

        checkThrows("null board", IllegalArgumentException.class, () -> Sudoku.solveSudoku(null));
        checkThrows("3x3 board (size is not a perfect square)", IllegalArgumentException.class,
                () -> Sudoku.solveSudoku(new int[3][3]));
        checkThrows("ragged board", IllegalArgumentException.class,
                () -> Sudoku.solveSudoku(new int[][]{{1, 2, 3, 4}, {1, 2, 3}}));

        System.out.println("== LinkedList removeNthFromEnd ==");
        // поля ListNode закрыты для этого пакета, поэтому списки сравниваются по строковому виду
        check("1,2,3,4,5 n=2 (middle node)", s(list(1, 2, 3, 5)), s(LinkedListTasks.removeNthFromEnd(list(1, 2, 3, 4, 5), 2)));
        check("1,2,3,4,5 n=1 (last node)", s(list(1, 2, 3, 4)), s(LinkedListTasks.removeNthFromEnd(list(1, 2, 3, 4, 5), 1)));
        check("1,2,3,4,5 n=5 (head)", s(list(2, 3, 4, 5)), s(LinkedListTasks.removeNthFromEnd(list(1, 2, 3, 4, 5), 5)));
        check("1,2 n=1", s(list(1)), s(LinkedListTasks.removeNthFromEnd(list(1, 2), 1)));
        check("1,2 n=2", s(list(2)), s(LinkedListTasks.removeNthFromEnd(list(1, 2), 2)));
        check("1 n=1 (list becomes empty)", s(list()), s(LinkedListTasks.removeNthFromEnd(list(1), 1)));
        check("7,7,8,7 n=2 (by position, not by value)", s(list(7, 7, 7)), s(LinkedListTasks.removeNthFromEnd(list(7, 7, 8, 7), 2)));
        checkThrows("n=0", IllegalArgumentException.class, () -> LinkedListTasks.removeNthFromEnd(list(1, 2), 0));
        checkThrows("n=-1", IllegalArgumentException.class, () -> LinkedListTasks.removeNthFromEnd(list(1, 2), -1));
        checkThrows("n > length", IllegalArgumentException.class, () -> LinkedListTasks.removeNthFromEnd(list(1, 2), 3));
        checkThrows("empty list n=1", IllegalArgumentException.class, () -> LinkedListTasks.removeNthFromEnd(null, 1));

        System.out.println("== LinkedList mergeSorted ==");

        check("1,2,4 + 1,3,4", s(list(1, 1, 2, 3, 4, 4)), s(LinkedListTasks.mergeSorted(list(1, 2, 4), list(1, 3, 4))));
        check("both empty", s(list()), s(LinkedListTasks.mergeSorted(list(), list())));
        check("first empty", s(list(1, 2)), s(LinkedListTasks.mergeSorted(list(), list(1, 2))));
        check("second empty", s(list(1, 2)), s(LinkedListTasks.mergeSorted(list(1, 2), list())));
        check("different lengths", s(list(1, 2, 3, 4)), s(LinkedListTasks.mergeSorted(list(2), list(1, 3, 4))));
        check("1,2 + 3,4", s(list(1, 2, 3, 4)), s(LinkedListTasks.mergeSorted(list(1, 2), list(3, 4))));
        check("3,4 + 1,2", s(list(1, 2, 3, 4)), s(LinkedListTasks.mergeSorted(list(3, 4), list(1, 2))));
        check("negative values and int limits", s(list(Integer.MIN_VALUE, -3, -1, Integer.MAX_VALUE)),
                s(LinkedListTasks.mergeSorted(list(Integer.MIN_VALUE, -1), list(-3, Integer.MAX_VALUE))));
        check("duplicates in one list", s(list(1, 2, 2, 3)), s(LinkedListTasks.mergeSorted(list(2, 2), list(1, 3))));

        var first = list(1);
        var second = list(1);
        var merged = LinkedListTasks.mergeSorted(first, second);
        check("equal values keep the first node at the head", true, merged == first);
        check("second node reused", true, LinkedListTasks.findMiddle(merged) == second);

        System.out.println("== Regression of untouched algorithms ==");
        check("TwoSum [2,7,11,15] t=9", new int[]{1, 0}, TwoSum.twoSum(new int[]{2, 7, 11, 15}, 9));
        check("TwoSum [3,3] t=6", new int[]{1, 0}, TwoSum.twoSum(new int[]{3, 3}, 6));
        check("TwoSum no answer", new int[]{}, TwoSum.twoSum(new int[]{1, 2}, 10));
        check("LinkedList isPalindrome 1,2,1", true, LinkedListTasks.isPalindrome(list(1, 2, 1)));
        check("LinkedList isPalindrome 1,2,2,1", true, LinkedListTasks.isPalindrome(list(1, 2, 2, 1)));
        check("LinkedList isPalindrome 1,2,3,2,1", true, LinkedListTasks.isPalindrome(list(1, 2, 3, 2, 1)));
        check("LinkedList isPalindrome 1,2", false, LinkedListTasks.isPalindrome(list(1, 2)));
        check("LinkedList isPalindrome 1,2,3,1", false, LinkedListTasks.isPalindrome(list(1, 2, 3, 1)));
        check("LinkedList isPalindrome empty", true, LinkedListTasks.isPalindrome(null));
        check("LargestContainer [1,8,6,2,5,4,8,3,7]", 49, LargestContainer.getLargestContainer(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}));
        check("Palindrom 'A man, a plan, a canal: Panama'", true, Palindrom.isPalindrom("A man, a plan, a canal: Panama"));
        check("Palindrom 'race a car'", false, Palindrom.isPalindrom("race a car"));
        check("Palindrom '.'", true, Palindrom.isPalindrom("."));

        System.out.println(failures == 0 ? "ALL PASSED" : failures + " FAILED");
        if (failures > 0) System.exit(1);
    }
}
