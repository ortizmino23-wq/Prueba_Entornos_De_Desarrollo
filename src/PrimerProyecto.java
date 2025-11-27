
import java.util.Scanner;

public class PrimerProyecto {

	public static void main (String[] args) {
		
		
		Scanner entrada = new Scanner(System.in);
		
		int[] valores = new int[5];
		
		for (int i = 0; i < 5; i++) {
			
			System.out.println("Introduce tu nota: ");
			int numero_Leido = entrada.nextInt();
			
			valores[i] = numero_Leido;
		}
		
		for (int i = 0; i < 5; i++) {
			
			System.out.println("el elemento v[" + i + "] = " + valores[i]);
		}
	}
}
