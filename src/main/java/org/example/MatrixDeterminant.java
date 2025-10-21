package org.example;

public class MatrixDeterminant {
    public static void main(String[] args) {
        double[][] matrix = {
                {1, 2, 3},
                {0, 4, 5},
                {1, 0, 6}
        };
        double determinant = determinant(matrix);
        System.out.println("Determinant is " + determinant);
    }

    private static double determinant(double[][] matrix) {
        int n = matrix.length;
        if (n == 1) {
            return matrix[0][0];
        }

        if (n == 2) {
            return matrix[0][0] * matrix[1][1] - matrix[0][1] * matrix[1][0];
        }

        double det = 0;
        for (int i = 0; i < n; i++) {
            det += Math.pow(-1, i) * matrix[0][i] * determinant(minor(matrix, i));
        }
        return det;
    }

    private static double[][] minor(double[][] matrix, int col) {
        int n = matrix.length;
        double[][] minor = new double[n - 1][n - 1];

        int r = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0) continue;

            int c = 0;
            for (int j = 0; j < n; j++) {
                if (j == col) continue;

                minor[r][c] = matrix[i][j];
                c++;
            }
            r++;
        }

        return minor;
    }
}
