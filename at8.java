package entradados1;
import java.util.Scanner;

public class at8 {
	
	public static void main(String[] args) {
		int a1, r, n=5, an;
		Scanner teclado = new Scanner(System.in);
		System.out.print("Primeiro Termo: ");
		a1 = teclado.nextInt();
		System.out.print("razão: ");
		r = teclado.nextInt();
		
		an = a1 + (n-1)*r;
		System.out.println("O quinto termo da sequência é: " + an);	
		
	}

}
