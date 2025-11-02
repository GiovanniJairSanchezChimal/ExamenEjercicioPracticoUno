
public class MainEjePractUno {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String resultado = EjePractUno.generarCadenaAleatoria(250);
		System.out.println("Cadena generada:");
        System.out.println(resultado);
        System.out.println("\nLongitud: " + resultado.length());
        
        int contador = EjePractUno.contarLetras(resultado);
        System.out.print(contador);
        
        String cadenaInv= EjePractUno.invertirCadena(resultado);
        System.out.println(cadenaInv);
		
	}

	
}
