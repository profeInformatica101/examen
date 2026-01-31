package es.iescamas.programacion.ej3;

import es.iescamas.programacion.ej1.CalculoMatriz;

public class DiagonalMatriz {

	public  static int calculaSecundaria(int[][] matriz) {
		int resultado = 0;
	
		/* verificar si es válida la matriz */
		if(CalculoMatriz.esValidaMatriz(matriz)) {
			/* indice_fila empieza por el final */
			 int indice_fila = matriz.length - 1;
			
			for(int indice_columna=0; indice_columna<matriz.length; indice_columna++) {
				resultado +=  matriz[indice_fila][indice_columna];
				indice_fila--;
			}
		}
		
		
		return resultado;
	}
}
