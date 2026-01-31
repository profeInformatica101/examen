package es.iescamas.programacion;

import java.util.Arrays;

import es.iescamas.programacion.ej1.CalculoMatriz;
import es.iescamas.programacion.ej2.AyudaCaracteres;
import es.iescamas.programacion.ej3.DiagonalMatriz;
import es.iescamas.programacion.ej4.Palabras;
import es.iescamas.programacion.ej5.GestorUsuario;
import es.iescamas.programacion.ej5.Usuario;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Inicio");
        
        //pruebaEjercicio1();
        //pruebaEjercicio2();
      //  pruebaEjercicio3();
        //pruebaEjercicio4();
        pruebaEjercicio5();
        System.out.println("Fin");
    }
    
    private static void pruebaEjercicio5() {
    	Usuario[] usuarios = {
    			  new Usuario("Ana", 20, "ana@gmail.com", "Sevilla"),
    			  null,
    			  new Usuario("Luis", 18, "luis@outlook.com", "Camas")
    			};

    			System.out.println(generarInforme(usuarios));
		
	}

	private static String generarInforme(Usuario[] usuarios) {
		
		return GestorUsuario.generarInforme(usuarios);
	}

	public static void pruebaEjercicio4() {
    	String[] miArray = {"pera", "manzana", "uva", "naranja", "kiwi"};
    	Palabras palabras = new Palabras(miArray);
    	palabras.ordenadar();
    	System.out.println(palabras.toString());
    
    }
    
    public static void pruebaEjercicio2() {
    	
    	char[] palabra1 = {'H','o','l','a'};
    	char[] palabra2 = {'A','d','i','o','s'};
    		
    	char[] palabra3 =AyudaCaracteres.mezcla(palabra1, palabra2);
    	
    	System.out.println(Arrays.toString(palabra3));
    }
    
    public static void pruebaEjercicio3() {
    	int matriz[][] = {{0,0,1}, {0,1,0}, {1,0,0}};
    	
    	int total = DiagonalMatriz.calculaSecundaria(matriz);
    	System.out.println("Total: "  + total);
     }
    
    public static void pruebaEjercicio1() {
    	/**
    	 * TEST
    	 */
    	final int[][] MATRIZ_NULA = null;
    	// Distintos números de elementos
    	final int[][] MATRIZ_NO_CUADRADA = {{1,2},{1}};
    	// 1 x 1 
    	final int[][] MATRIZ_CUADRADA = new int[1][1];
    	MATRIZ_CUADRADA[0][0] = 5;
    	/**
    	 * Matriz A y Matriz B
    	 */
    	final int[][] matrizA = {{3,3,3},{3,3,3},{3,3,3}};
    	final int[][] matrizB = {{6,6,6},{6,6,6},{6,6,6}};
    	
    	
    	CalculoMatriz ayudamatriz = new CalculoMatriz(matrizA, matrizB);
    	
    	
    		if(!ayudamatriz.esValidaMatriz(MATRIZ_NO_CUADRADA)) {
    			System.out.println("ok");
    		}
    		if(!ayudamatriz.esValidaMatriz(MATRIZ_NULA)) {
    			System.out.println("ok");
    		}
    		if(ayudamatriz.esValidaMatriz(MATRIZ_CUADRADA)) {
    			System.out.println("ok");
    		}
		
    		int[][] matrizC =ayudamatriz.sumar();
    		System.out.println(Arrays.deepToString(matrizC));

    }
}
