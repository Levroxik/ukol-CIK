public class Matrix implements IMatrix {
    private final double[][] data;
    private final int rows;
    private final int columns;

    public Matrix(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
        this.data = new double[rows][columns];
    }

    public Matrix(double[][] data) {
        this.data = data;
        this.rows = data.length;
        this.columns = data[0].length;
    }

    public void set(int row, int col, double value) {
        data[row][col] = value;
    }

    public IMatrix times(IMatrix matrix) {
        Matrix result = new Matrix(rows, matrix.getColumns());
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < matrix.getColumns(); j++) {
                for (int k = 0; k < columns; k++) {
                    result.data[i][j] += data[i][k] * matrix.get(k, j);
                }
            }
        }
        return result;
    }

    public IMatrix times(int scalar) {
        Matrix result = new Matrix(rows, columns);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                result.data[i][j] = data[i][j] * scalar;
            }
        }
        return result;
    }

    public IMatrix add(IMatrix matrix) {
        Matrix result = new Matrix(rows, columns);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                result.data[i][j] = data[i][j] + matrix.get(i, j);
            }
        }
        return result;
    }

    public IMatrix transpose() {
        Matrix result = new Matrix(columns, rows);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                result.data[j][i] = data[i][j];
            }
        }
        return result;
    }

    public boolean isSquare() {
        return rows == columns;
    }

    public Number getTrace() {
        double trace = 0;
        for (int i = 0; i < rows; i++) {
            trace += data[i][i];
        }
        return trace;
    }

    public int getRows() {
        return rows;
    }

    public int getColumns() {
        return columns;
    }

    public double get(int n, int m) {
        return data[n][m];
    }

    public static void printMatrix(Matrix m) {
        for (int i = 0; i < m.getRows(); i++) {
            for (int j = 0; j < m.getColumns(); j++) {
                System.out.print(m.get(i, j) + " ");
            }
            System.out.println();
        }
    }
}