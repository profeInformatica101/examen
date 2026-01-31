package es.iescamas.programacion.ej1;

public class CalculoMatriz {

    private int[][] matrizA;
    private int[][] matrizB;

    public CalculoMatriz(int[][] matrizA, int[][] matrizB) {
        if (!esValidaMatriz(matrizA) || !esValidaMatriz(matrizB))
            throw new IllegalArgumentException("Matrices inválidas");

        if (matrizA.length != matrizB.length)
            throw new IllegalArgumentException("Matrices de distinto tamaño");

        this.matrizA = matrizA;
        this.matrizB = matrizB;
    }

    public int[][] sumar() {
        int n = tamMatriz();
        int[][] matrizC = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrizC[i][j] = matrizA[i][j] + matrizB[i][j];
            }
        }
        return matrizC;
    }

    public int[][] getMatrizA() { return matrizA; }

    public void setMatrizA(int[][] matrizA) {
        if (!esValidaMatriz(matrizA))
            throw new IllegalArgumentException("No es válida");

        if (this.matrizB != null && matrizA.length != this.matrizB.length)
            throw new IllegalArgumentException("Distinto tamaño que matrizB");

        this.matrizA = matrizA;
    }

    public int[][] getMatrizB() { return matrizB; }

    public void setMatrizB(int[][] matrizB) {
        if (!esValidaMatriz(matrizB))
            throw new IllegalArgumentException("No es válida");

        if (this.matrizA != null && matrizB.length != this.matrizA.length)
            throw new IllegalArgumentException("Distinto tamaño que matrizA");

        this.matrizB = matrizB;
    }

    public int tamMatriz() {
        return matrizA.length;
    }

    public static boolean esValidaMatriz(int[][] matriz) {
        if (matriz == null) return false;
        if (matriz.length == 0) return false;

        int n = matriz.length;
        for (int i = 0; i < n; i++) {
            if (matriz[i] == null) return false;
            if (matriz[i].length != n) return false;
        }
        return true;
    }
}
