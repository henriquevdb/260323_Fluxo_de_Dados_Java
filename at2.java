package entradados1;
import java.util.Scanner;

public class at2 {

	public static void main(String[] args) {
		float n1, n2;
		Scanner teclado = new Scanner (System.in);
		System.out.print("Escreva o primeiro número: ");
		n1 = teclado.nextFloat();
		System.out.print("Escreva o segundo número: ");
		n2 = teclado.nextFloat();
		
		System.out.print("A soma dos números é: " + (n1+n2) + "\n");
		System.out.print("A subtração dos números é: " + (n1-n2) + "\n");
		System.out.print("A multiplicação dos números é: " + (n1*n2) + "\n");
		System.out.print("A divisão dos números é: " + (n1/n2) + "\n");
	}
}
