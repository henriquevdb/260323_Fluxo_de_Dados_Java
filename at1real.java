package entradados1;
import java.util.Scanner;

public class at1real {

	public static void main(String[] args) {
		int n1, n2, n3, soma;
		Scanner teclado = new Scanner (System.in);
		System.out.print("Escreva o primeiro número: ");
		n1 = teclado.nextInt();
		System.out.print("Escreva o segundo número: ");
		n2 = teclado.nextInt();
		System.out.print("Escreva o terceiro número: ");
		n3 = teclado.nextInt();
		soma = n1+n2+n3;
		System.out.print("A soma dos números é: " + soma);
	}
}
