package entradados1;
import java.util.Scanner;

public class at5 {
	
	public static void main(String[] args) {
		double raio, area;
		
		Scanner teclado = new Scanner(System.in);
		System.out.print("Raio da areá: ");
		raio = teclado.nextInt();
			
		area = Math.PI*(raio*raio);
		System.out.println("Área do círculo é = "+ area);	
		
	}

}

