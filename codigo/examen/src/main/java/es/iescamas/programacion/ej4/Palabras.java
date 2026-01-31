package es.iescamas.programacion.ej4;

import java.util.Arrays;

public class Palabras {

	private String[] palabras; 
	
	public Palabras(String[] palabras) {
		setPalabras(palabras);
	}
	
	public void ordenadar() {
		Arrays.sort(this.palabras);
	}
	
	boolean esValido(String[] palabras) {
		if(palabras == null)
			throw new IllegalArgumentException("No puede ser null");
		if(palabras.length<2)
			throw new IllegalArgumentException("Al menos 2 palabras");
		
		return true;
	}

	public String[] getPalabras() {
		return palabras;
	}

	public void setPalabras(String[] palabras) {
		if(esValido(palabras)) {
			this.palabras = palabras;
		}
	}

	@Override
	public String toString() {
		return Arrays.toString(palabras);
	}
	
	
	
	
	
}
