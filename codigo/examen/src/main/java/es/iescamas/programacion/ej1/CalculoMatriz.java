package es.iescamas.programacion.ej1;

public class CalculoMatriz {
	
	private int[][] matrizA;
	private int[][] matrizB;
	
	
	public CalculoMatriz(int[][] matrizA, int[][] matrizB) {
		if(esValidaMatriz(matrizA) &&
				esValidaMatriz(matrizB) &&
				matrizA.length == matrizB.length) {
			this.matrizA = matrizA;
			this.matrizB = matrizB;
			
		}else
			throw new IllegalArgumentException("Distinto tamaño");
		
	}
	
	public int[][] sumar(){
		
		int[][] matrizC = new int[tamMatriz()][tamMatriz()];
		
		for(int i=0; i<tamMatriz(); i++) {
			for(int j=0; j<tamMatriz(); j++) {
				matrizC[i][j] = matrizA[i][j] +  matrizB[i][j];
			}
		}
		return matrizC;
		
	}

	public int[][] getMatrizA() {
		return matrizA;
	}


	public void setMatrizA(int[][] matrizA) {
		if(!esValidaMatriz(matrizA))
			throw new IllegalArgumentException("No es valida");
		this.matrizA = matrizA;
	}


	public int[][] getMatrizB() {
		return matrizB;
	}


	public void setMatrizB(int[][] matrizB) {
		if(!esValidaMatriz(matrizB))
			throw new IllegalArgumentException("No es valida");
		this.matrizB = matrizB;
	}

	public int tamMatriz() {
		return matrizA.length;
	}

	public static boolean esValidaMatriz(int[][] matriz) {
		if(matriz == null)
			return false;
	
		if (matriz.length == 0)
		    return false;

		/* tamaño de matriz :: tiene que ser 'n x n' */
		int n = matriz.length;
        for (int i = 0; i < n; i++) {
            if (matriz[i] == null) return false;      // fila no nula
            if (matriz[i].length != n) return false;  // cuadrada
        }
		return true;
	}

}
