package es.iescamas.programacion.ej2;

public class AyudaCaracteres {

	public static char[] mezcla(char[] palabraA, char[] palabraB) {
		if(palabraA == null && palabraB == null)
			throw new IllegalArgumentException("No puede ser null");
		
		
		int tamTotal = palabraA.length + palabraB.length;
		char[] palabraC = new char[tamTotal];
		
		int indiceA =0;
		int indiceB =0;
		int indiceC=0;
		//El carácter \0, conocido como carácter nulo o null terminator
		while(indiceC < tamTotal) {
			if (indiceA < palabraA.length && palabraA[indiceA] != '\0') {
			    palabraC[indiceC] = palabraA[indiceA];
			    indiceA++;
			    indiceC++;
			}
			if (indiceB < palabraB.length && palabraB[indiceB] != '\0') {
			    palabraC[indiceC] = palabraB[indiceB];
			    indiceB++;
			    indiceC++;
			}
		}
		//Todas en minusculas
		palabraC = String.valueOf(palabraC).toLowerCase().toCharArray();
		
		
		return palabraC;
	}
}
