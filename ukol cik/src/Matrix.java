public class Matrix implements IMatrix {
    private final double[][] data;
    private final int rows;
    private final int columns;

    public Matrix(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
        this.data = new double[rows][columns];
    }

    public void set(int row, int col, double value) {
        data[row][col] = value;
    }

    @Override
    public IMatrix times(IMatrix matrix) {
        Matrix result = new Matrix(this.rows, matrix.getColumns());
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < matrix.getColumns(); j++) {
                double sum = 0;
                for (int k = 0; k < this.columns; k++) {
                    sum += this.data[i][k] * matrix.get(k, j);
                }
                result.set(i, j, sum);
            }
        }
        return result;
    }

    @Override
    public IMatrix times(int scalar) {
        Matrix result = new Matrix(this.rows, this.columns);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                result.set(i, j, this.data[i][j] * scalar);
            }
        }
        return result;
    }

    @Override
    public IMatrix add(IMatrix matrix) {
        Matrix result = new Matrix(this.rows, this.columns);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                result.set(i, j, this.data[i][j] + matrix.get(i, j));
            }
        }
        return result;
    }

    @Override
    public IMatrix transpose() {
        Matrix result = new Matrix(this.columns, this.rows);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                result.set(j, i, this.data[i][j]);
            }
        }
        return result;
    }


    @Override
    public boolean isSquare() {
        return rows == columns;
    }


    @Override
    public Number getTrace() {
        double trace = 0;
        for (int i = 0; i < rows; i++) {
            trace += data[i][i];
        }
        return trace;
    }

    @Override
    public int getRows() {
        return rows;
    }

    @Override
    public int getColumns() {
        return columns;
    }

    @Override
    public double get(int n, int m) {
        return data[n][m];
    }

    public IMatrix subtract(IMatrix matrix) {
        Matrix result = new Matrix(this.rows, this.columns);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                result.set(i, j, this.data[i][j] - matrix.get(i, j));
            }
        }
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Matrix ").append(rows).append("x").append(columns).append(":\n");
        for (int i = 0; i < rows; i++) {
            sb.append("[");
            for (int j = 0; j < columns; j++) {
                sb.append(String.format("%8.3f", data[i][j]));
                if (j < columns - 1) sb.append(", ");
            }
            sb.append("]\n");
        }
        return sb.toString();
    }

    public static Matrix identity(int size) {
        Matrix identity = new Matrix(size, size);
        for (int i = 0; i < size; i++) {
            identity.set(i, i, 1.0);
        }
        return identity;
    }

    public static Matrix zeros(int rows, int columns) {
        return new Matrix(rows, columns);
    }

    public static Matrix ones(int rows, int columns) {
        Matrix ones = new Matrix(rows, columns);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                ones.set(i, j, 1.0);
            }
        }
        return ones;
    }
}