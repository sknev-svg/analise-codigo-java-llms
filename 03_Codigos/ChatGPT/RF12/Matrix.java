import java.util.Arrays;

public class Matrix {
    private final int[][] matrix;

    public Matrix(String text) {
        String[] rows = text.strip().split("\\R");

        matrix = new int[rows.length][];

        for (int i = 0; i < rows.length; i++) {
            matrix[i] = Arrays.stream(
                            rows[i].strip().split("\\s+"))
                    .mapToInt(Integer::parseInt)
                    .toArray();

            if (matrix[i].length != matrix[0].length) {
                throw new IllegalArgumentException(
                        "Matrix must be rectangular");
            }
        }
    }

    public int[] getRow(int index) {
        return matrix[index - 1].clone();
    }

    public int[] getColumn(int index) {
        int[] column = new int[matrix.length];

        for (int i = 0; i < matrix.length; i++) {
            column[i] = matrix[i][index - 1];
        }

        return column;
    }
}
