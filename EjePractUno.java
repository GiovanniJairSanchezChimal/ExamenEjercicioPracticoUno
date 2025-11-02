import java.util.Random;
public class EjePractUno {
	
	public static String generarCadenaAleatoria(int longitud) {
		String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
		StringBuilder cadena = new StringBuilder();
		Random random = new Random();
		
		for(int i = 0; i<longitud; i++) {
			int indice = random.nextInt(caracteres.length());
			cadena.append(caracteres.charAt(indice));
		}
		return cadena.toString();
	}
	
	public static int contarLetras(String cadena) {
		int contador = 0;
		
		for(int i=0; i<cadena.length(); i++) {
			char c = cadena.charAt(i);
			if(c == 'A'|| c== 'a') {
				contador ++;
			}
		}
		return contador;
	}
	
	public static String invertirCadena(String cadena) {
	    int longitud = Math.min(98, cadena.length()); // Asegura que no exceda la longitud
	    StringBuilder subcadena = new StringBuilder(cadena.substring(0, longitud));
	    return subcadena.reverse().toString();
	}
	

}
