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
}
