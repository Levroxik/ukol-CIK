public class Main {
    public static void main(String[] args) {
        // Vytvoření dvou matic 2x2 pomocí konstruktoru s polem
        double[][] dataA = {
                {1, 2},
                {3, 4}
        };
        double[][] dataB = {
                {5, 6},
                {7, 8}
        };

        Matrix A = new Matrix(dataA);
        Matrix B = new Matrix(dataB);

        System.out.println("Matrix A:");
        Matrix.printMatrix(A);

        System.out.println("Matrix B:");
        Matrix.printMatrix(B);

        // Součet
        Matrix sum = (Matrix) A.add(B);
        System.out.println("\nA + B:");
        Matrix.printMatrix(sum);

        // Skalární násobení
        Matrix scaled = (Matrix) A.times(3);
        System.out.println("\nA * 3:");
        Matrix.printMatrix(scaled);

        // Maticové násobení
        Matrix product = (Matrix) A.times(B);
        System.out.println("\nA * B:");
        Matrix.printMatrix(product);

        // Transpozice
        Matrix trans = (Matrix) A.transpose();
        System.out.println("\nTranspose of A:");
        Matrix.printMatrix(trans);

        // Trace
        System.out.println("\nTrace of A: " + A.getTrace());
    }
}

