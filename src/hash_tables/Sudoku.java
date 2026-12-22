package hash_tables;

import java.util.Arrays;
import java.util.HashSet;

public class Sudoku {

    public static boolean isSudokuValid(int[][] sudoku) {

        int n = sudoku.length;
        int boxSize = (int) Math.sqrt(sudoku.length);

        HashSet<Integer>[] rows = new HashSet[n];
        HashSet<Integer>[] columns = new HashSet[n];
        HashSet<Integer>[] boxes = new HashSet[n];

        Arrays.setAll(rows, i -> rows[i] = new HashSet<>());
        Arrays.setAll(columns, i -> columns[i] = new HashSet<>());
        Arrays.setAll(boxes, i -> boxes[i] = new HashSet<>());

        for (int i = 0; i < rows.length; i++) {
            for (int j = 0; j < columns.length; j++) {

                var value = sudoku[i][j];

                if (value == 0) continue;

                // в судоку допустимы только цифры от 1 до n (0 - пустая клетка)
                if (value < 1 || value > n) return false;

                var boxIndex = (i / boxSize) * boxSize + (j / boxSize);

                if (!rows[i].add(value) || !columns[j].add(value) || !boxes[boxIndex].add(value))
                    return false;
            }
        }

        return true;
    }

    /**
     * Solves the puzzle: returns a completed board that keeps every given digit,
     * or an empty array if the puzzle has no solution. The input board is not modified.
     * 0 = empty cell.
     *
     * @throws IllegalArgumentException if the board is null or not n x n with n a perfect square (4x4, 9x9, ...)
     */
    public static int[][] solveSudoku(int[][] sudoku) {

        var n = checkShape(sudoku);

        // подсказки конфликтуют или выходят за диапазон 1..n - решения заведомо нет,
        // поэтому достаточно одной проверки до поиска, внутри рекурсии она не нужна
        if (!isSudokuValid(sudoku)) return new int[0][0];

        var boxSize = (int) Math.sqrt(n);

        // поиск идёт по копии: доска пользователя остаётся нетронутой
        var work = new int[n][n];

        // множества занятых цифр по строкам, столбцам и блокам: проверка кандидата и
        // добавление/удаление цифры стоят O(1)
        HashSet<Integer>[] rows = new HashSet[n];
        HashSet<Integer>[] columns = new HashSet[n];
        HashSet<Integer>[] boxes = new HashSet[n];

        Arrays.setAll(rows, i -> rows[i] = new HashSet<>());
        Arrays.setAll(columns, i -> columns[i] = new HashSet<>());
        Arrays.setAll(boxes, i -> boxes[i] = new HashSet<>());

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                var value = sudoku[i][j];

                if (value == 0) continue;

                var boxIndex = (i / boxSize) * boxSize + (j / boxSize);

                work[i][j] = value;
                rows[i].add(value);
                columns[j].add(value);
                boxes[boxIndex].add(value);
            }
        }

        return backtrack(work, rows, columns, boxes, n, boxSize, 0) ? work : new int[0][0];
    }

    /**
     * Depth-first search over the empty cells in row-major order. Cell position is encoded as
     * a single number {@code pos} from 0 to n² - 1: {@code i = pos / n}, {@code j = pos % n}.
     */
    private static boolean backtrack(int[][] work, HashSet<Integer>[] rows, HashSet<Integer>[] columns,
                                     HashSet<Integer>[] boxes, int n, int boxSize, int pos) {

        // все клетки пройдены - доска заполнена
        if (pos == n * n) return true;

        var i = pos / n;
        var j = pos % n;

        // в клетке стоит подсказка - её не перебираем
        if (work[i][j] != 0) return backtrack(work, rows, columns, boxes, n, boxSize, pos + 1);

        var boxIndex = (i / boxSize) * boxSize + (j / boxSize);

        for (int value = 1; value <= n; value++) {

            // цифра уже занята в строке, столбце или блоке
            if (rows[i].contains(value) || columns[j].contains(value) || boxes[boxIndex].contains(value)) continue;

            work[i][j] = value;
            rows[i].add(value);
            columns[j].add(value);
            boxes[boxIndex].add(value);

            if (backtrack(work, rows, columns, boxes, n, boxSize, pos + 1)) return true;

            // откат ветки: доска и все три множества возвращаются ровно в прежнее состояние,
            // иначе следующие кандидаты будут "видеть" призрачные цифры
            work[i][j] = 0;
            rows[i].remove(value);
            columns[j].remove(value);
            boxes[boxIndex].remove(value);
        }

        // ни одна цифра не подошла - ветка тупиковая
        return false;
    }

    /**
     * Validates the board shape and returns its size n.
     *
     * @throws IllegalArgumentException if the board is null, has ragged rows,
     *                                  or is not n x n with n a perfect square
     */
    private static int checkShape(int[][] sudoku) {

        if (sudoku == null) throw new IllegalArgumentException("sudoku board must not be null");

        var n = sudoku.length;

        for (var i = 0; i < n; i++) {
            if (sudoku[i] == null)
                throw new IllegalArgumentException("sudoku board row " + i + " must not be null");
            if (sudoku[i].length != n)
                throw new IllegalArgumentException("sudoku board must be square but was " + n + " rows and "
                        + sudoku[i].length + " columns in row " + i);
        }

        var boxSize = (int) Math.sqrt(n);

        // размер блока должен быть целым: 4x4, 9x9, 16x16, ...
        if (boxSize == 0 || boxSize * boxSize != n)
            throw new IllegalArgumentException("sudoku board size must be a perfect square (4, 9, 16, ...) but was " + n);

        return n;
    }
}
